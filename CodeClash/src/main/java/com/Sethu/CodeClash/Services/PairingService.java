package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.DTO.MatchFoundResponse;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.MatchRequestDAO;
import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.Match;
import com.Sethu.CodeClash.models.MatchRequest;
import com.Sethu.CodeClash.models.Questions;
import com.Sethu.CodeClash.models.TestCase;
import com.Sethu.CodeClash.models.User;
import com.Sethu.CodeClash.Services.QuestionService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PairingService {

    private final MatchRequestDAO matchRequestDAO;
    private final MatchDAO matchDAO;
    private final UserDAO userDAO;
    private final SimpMessagingTemplate messagingTemplate;
    private final RedisService redisService;
    private final QuestionService questionService;

    // ponytail: single JVM-wide lock makes poll+enqueue atomic so two simultaneous
    // pair requests can't both LPOP-empty then RPUSH themselves (deadlocked in queue).
    // Upgrade path: Redis Lua / distributed lock if you ever run multiple backend instances.
    private static final Object MATCH_LOCK = new Object();

    public PairingService(MatchRequestDAO matchRequestDAO, MatchDAO matchDAO, UserDAO userDAO, SimpMessagingTemplate messagingTemplate, RedisService redisService, QuestionService questionService) {
        this.matchRequestDAO = matchRequestDAO;
        this.matchDAO = matchDAO;
        this.userDAO = userDAO;
        this.messagingTemplate = messagingTemplate;
        this.redisService = redisService;
        this.questionService = questionService;
    }

    public void pair(String username) {
        System.out.println("[PAIR REQUEST] Username: " + username + " | Principal: " + username);

        // Find user by username
        User user = userDAO.findByUserName(username);
        if (user == null) {
            System.out.println("[PAIRING ERROR] User not found in database: " + username);
            return;
        }

        System.out.println("[DEBUG] User found: " + user.getUsername());

        // Create match request
        MatchRequest matchRequest = new MatchRequest();
        matchRequest.setUser(user);
        matchRequest.setStatus("WAITING");
        matchRequest.setCreatedAt(System.currentTimeMillis());
        matchRequestDAO.save(matchRequest);

        System.out.println("[DEBUG] Match request saved for user: " + username);

        synchronized (MATCH_LOCK) {
            // Pop waiting users until we find one with a live socket. Stale/ghost
            // entries (a user who left the queue without a clean disconnect) are
            // discarded so the next player never gets paired with an absent opponent.
            String waitingUsername = redisService.pollWaiting();
            while (waitingUsername != null) {
                if (!waitingUsername.equals(username)
                        && redisService.getSession(waitingUsername) != null) {
                    User waitingUser = userDAO.findByUserName(waitingUsername);
                    if (waitingUser != null) {

                        // Create match
                        Match match = new Match();
                        match.setUser1(waitingUser);
                        match.setUser2(user);
                        match.setStatus("ACTIVE");
                        match.setCreatedAt(System.currentTimeMillis());

                        // Assign a question so the duel can actually be played.
                        Questions question = questionService.getRandomQuestion();
                        if (question == null) {
                            System.out.println("[PAIRING ERROR] No questions available to assign");
                            // Re-enqueue both so a popped user isn't silently dropped from the queue.
                            redisService.enqueueWaiting(waitingUser.getUsername());
                            redisService.enqueueWaiting(username);
                            return;
                        }
                        match.setQuestion(question);
                        matchDAO.save(match);

                        System.out.println("[DEBUG] Match created between " + waitingUser.getUsername() + " and " + user.getUsername());

                        matchRequest.setStatus("MATCHED");
                        matchRequestDAO.update(matchRequest);

                        System.out.println("[MATCH SUCCESS] Paired " + user.getUsername() + " with " + waitingUser.getUsername());

                        // Send response to both users
                        sendMatchResponse(waitingUsername, waitingUser, user, match);
                        sendMatchResponse(username, user, waitingUser, match);
                        return;
                    }
                }
                // Ghost / unknown / self entry: discard it and keep scanning the queue.
                waitingUsername = redisService.pollWaiting();
            }
            // Queue empty (or only ghosts/self): wait for the next player.
            System.out.println("[NO MATCH] User " + username + " is waiting in queue");
            redisService.enqueueWaiting(username);
        }
    }

    private void sendMatchResponse(String username, User self, User opponent, Match match) {
        System.out.println("[SENDING MESSAGE] To user: " + username + " | Destination: /queue/pair");

        Questions q = match.getQuestion();

        // Include the first couple of test cases as visible samples (the rest stay hidden for judging).
        List<MatchFoundResponse.SampleIO> samples = new ArrayList<>();
        List<TestCase> tcs = questionService.getTestCasesForQuestion(String.valueOf(q.getId()));
        if (tcs != null) {
            tcs.stream().limit(2).forEach(tc ->
                    samples.add(new MatchFoundResponse.SampleIO(tc.getInput(), tc.getExpectedOutput())));
        }

        MatchFoundResponse payload = new MatchFoundResponse(
                String.valueOf(match.getId()),
                opponent.getUsername(),
                String.valueOf(q.getId()),
                q.getTitle(),
                q.getDescription(),
                q.getDifficulty().name(),
                q.getTimeLimitMinutes(),
                samples,
                match.getCreatedAt()
        );

        try {
            messagingTemplate.convertAndSendToUser(username, "/queue/pair", payload);
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to send message to " + username + ": " + e.getMessage());
        }
    }

    public void removePendingRequest(String username) {
        redisService.removeWaiting(username);
    }
}

