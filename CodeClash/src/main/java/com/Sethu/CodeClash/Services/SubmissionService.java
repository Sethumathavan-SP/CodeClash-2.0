package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.DTO.MatchResultResponse;
import com.Sethu.CodeClash.DTO.SubmissionInput;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.PenaltyDAO;
import com.Sethu.CodeClash.db.TestCaseDAO;
import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubmissionService {

    private final PistonClient pistonClient;
    private final LocalCodeExecutor localCodeExecutor;
    private final UserDAO userDAO;
    private final MatchDAO matchDAO;
    private final TestCaseDAO testCaseDAO;
    private final LeaderboardService leaderboardService;
    private final SimpMessagingTemplate messagingTemplate;
    private final PenaltyDAO penaltyDAO;

    public SubmissionService(PistonClient pistonClient, LocalCodeExecutor localCodeExecutor, UserDAO userDAO, MatchDAO matchDAO, TestCaseDAO testCaseDAO, LeaderboardService leaderboardService, SimpMessagingTemplate messagingTemplate, PenaltyDAO penaltyDAO) {
        this.pistonClient = pistonClient;
        this.localCodeExecutor = localCodeExecutor;
        this.userDAO = userDAO;
        this.matchDAO = matchDAO;
        this.testCaseDAO = testCaseDAO;
        this.leaderboardService = leaderboardService;
        this.messagingTemplate = messagingTemplate;
        this.penaltyDAO = penaltyDAO;
    }

    /**
     * Real evaluation: runs the submitted code against every test case using an actual
     * language runtime (Piston when reachable, otherwise the local executor) and compares
     * the real stdout to the expected output. No hardcoded results.
     */
    public SubmissionResponse evaluate(SubmissionInput submissionInput) {

        Match match = matchDAO.findById(submissionInput.getMatchId());
        User sender = userDAO.findById(submissionInput.getSenderId());
        Penalty penalty = penaltyDAO.getPenalty(sender.getId());
        if (penalty == null) {
            penalty = new Penalty();
            penalty.setUser(sender);
            penalty.setPenalty(0);
            penaltyDAO.save(penalty);
        } else if (penalty.getPenalty() == null) {
            penalty.setPenalty(0);
            penaltyDAO.update(penalty);
        }

        if (match == null || match.getQuestion() == null) {
            SubmissionResponse error = new SubmissionResponse();
            error.setStatus(SubmissionResponse.Status.RUNTIME_ERROR);
            error.setMessage("Match or its question not found");
            error.setFailedTests(new ArrayList<>());
            return error;
        }

        // Check time limit based on question difficulty
        long timeLimitMs = match.getQuestion().getTimeLimitMinutes() * 60L * 1000L;
        long elapsedTime = System.currentTimeMillis() - match.getCreatedAt();
        if (elapsedTime > timeLimitMs) {
            // Time limit exceeded - auto-forfeit or mark as time limit exceeded
            SubmissionResponse error = new SubmissionResponse();
            error.setStatus(SubmissionResponse.Status.TIME_LIMIT_EXCEEDED);
            error.setMessage("Time limit exceeded (" + match.getQuestion().getTimeLimitMinutes() + " minutes)");
            error.setFailedTests(new ArrayList<>());
            return error;
        }

        // Guard: if already completed, don't re-award the leaderboard / flip the winner.
        if ("COMPLETED".equals(match.getStatus())) {
            SubmissionResponse done = new SubmissionResponse();
            done.setStatus(SubmissionResponse.Status.WRONG_ANSWER);
            done.setMessage("Match already completed");
            done.setFailedTests(new ArrayList<>());
            return done;
        }

        List<TestCase> testCases = testCaseDAO.findByQuestionId(String.valueOf(match.getQuestion().getId()));
        if (testCases == null) {
            testCases = new ArrayList<>();
        }


        SubmissionResponse response = new SubmissionResponse();
        List<SubmissionResponse.FailedTest> failedTests = new ArrayList<>();

        if (testCases.isEmpty()) {
            response.setStatus(SubmissionResponse.Status.RUNTIME_ERROR);
            response.setMessage("No test cases provided");
            response.setFailedTests(failedTests);
            return response;
        }

        Long startExecutionTime = System.currentTimeMillis();

        for (TestCase tc : testCases) {
            RunResult result = runOnce(submissionInput.getCode(), submissionInput.getLanguage(), tc.getInput());

            String expected = tc.getExpectedOutput() == null ? "" : tc.getExpectedOutput().trim();
            String actual = result.stdout.trim();

            if (result.compileFailed) {
                response.setStatus(SubmissionResponse.Status.COMPILATION_ERROR);
                response.setMessage("Compilation failed: " + truncate(result.stderr));
                response.setFailedTests(failedTests);
                addPenalty(penalty);
                return response;
            }

            if (result.timedOut) {
                response.setStatus(SubmissionResponse.Status.RUNTIME_ERROR);
                response.setMessage("Time limit exceeded");
                response.setFailedTests(failedTests);
                addPenalty(penalty);
                return response;
            }

            if (result.exitCode != 0) {
                response.setStatus(SubmissionResponse.Status.RUNTIME_ERROR);
                response.setMessage("Runtime error: " + truncate(result.stderr));
                response.setFailedTests(failedTests);
                addPenalty(penalty);
                return response;
            }

            if (!actual.equals(expected)) {
                failedTests.add(new SubmissionResponse.FailedTest(
                        tc.getInput(), tc.getExpectedOutput(), result.stdout));
            }
        }

        Long executionTime = System.currentTimeMillis() - startExecutionTime;

        if (failedTests.isEmpty()) {
            response.setStatus(SubmissionResponse.Status.ACCEPTED);
            response.setMessage("All test cases passed");

            User opponent = match.getUser1().getId().equals(sender.getId())
                    ? match.getUser2() : match.getUser1();

            // Set current winner BEFORE persisting so it is actually written.

            Double scoredPoints = calculatedTime(submissionInput.getSubmissionTime(), penalty.getPenalty(), executionTime);
            if (match.getCurrentWinningPoints() == null || match.getCurrentWinningPoints() < scoredPoints) {
                match.setCurrentWinner(sender);
                match.setCurrentWinningPoints(scoredPoints);
                matchDAO.update(match);
            }

//            if (opponent != null) {
//                leaderboardService.recordResult(sender, opponent);
//            }

            // Notify both players over WebSocket that the match is over.
//            notifyMatchResult(match, sender.getUsername(),
//                    opponent == null ? null : opponent.getUsername(),
//                    "COMPLETED", sender.getUsername() + " won the match");
        } else {
            response.setStatus(SubmissionResponse.Status.WRONG_ANSWER);
            response.setMessage(failedTests.size() + " test case(s) failed");
            addPenalty(penalty);
        }

        response.setFailedTests(failedTests);
        return response;
    }

    /** Increment the sender's failure penalty and persist it. */
    private void addPenalty(Penalty penalty) {
        int current = penalty.getPenalty() == null ? 0 : penalty.getPenalty();
        penalty.setPenalty(current + 1);
        penaltyDAO.update(penalty);
    }

    private double calculatedTime(Integer submissionTime, Integer userPenalty, Long executionTime) {
        return submissionTime + (userPenalty * 15) + (executionTime / 100.0);
    }

    /**
     * Ends the disconnected user's ACTIVE match as a forfeit: the opponent wins,
     * the leaderboard is updated, and the opponent is notified. No-op if the user
     * has no active match.
     */
    public void forfeitActiveMatch(String username) {
        User leaver = userDAO.findByUserName(username);
        if (leaver == null) return;

        Match match = matchDAO.findActiveByUser(leaver.getId());
        if (match == null) return;

        User opponent = match.getUser1().getId().equals(leaver.getId())
                ? match.getUser2() : match.getUser1();

        match.setCurrentWinner(opponent);
        match.setStatus("ABANDONED");
        match.setCompletedAt(System.currentTimeMillis());
        matchDAO.update(match);

        // Match is over: drop both players' failure penalties so the next match starts clean.
        clearPenalty(leaver);
        if (opponent != null) {
            clearPenalty(opponent);
            leaderboardService.recordResult(opponent, leaver);
            notifyMatchResult(match, opponent.getUsername(), leaver.getUsername(),
                    "ABANDONED", leaver.getUsername() + " left the match — you win");
        }
    }

    /** Remove a user's penalty row (no-op if none exists). */
    private void clearPenalty(User user) {
        Penalty penalty = penaltyDAO.getPenalty(user.getId());
        if (penalty != null) {
            penaltyDAO.delete(penalty);
        }
    }

    /** Push a "match over" event to both players so their clients can leave the duel screen. */
    private void notifyMatchResult(Match match, String winnerUsername, String loserUsername,
                                   String status, String message) {
        MatchResultResponse payload = new MatchResultResponse(
                String.valueOf(match.getId()), winnerUsername, status, message);
        try {
            messagingTemplate.convertAndSendToUser(winnerUsername, "/queue/result", payload);
            if (loserUsername != null) {
                messagingTemplate.convertAndSendToUser(loserUsername, "/queue/result", payload);
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to send match result: " + e.getMessage());
        }
    }

    private RunResult runOnce(String code, String language, String input) {
        RunResult piston = pistonClient.execute(code, language, input);
        if (piston != null) {
            return piston;
        }
        return localCodeExecutor.execute(code, language, input);
    }

    private String truncate(String s) {
        if (s == null) return "";
        return s.length() > 500 ? s.substring(0, 500) : s;
    }
}
