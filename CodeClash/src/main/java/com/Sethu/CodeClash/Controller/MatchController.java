package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.DTO.MatchResultResponse;
import com.Sethu.CodeClash.DTO.SubmissionInput;
import com.Sethu.CodeClash.Services.SubmissionService;
import com.Sethu.CodeClash.db.MatchDAO;
import com.Sethu.CodeClash.db.PenaltyDAO;
import com.Sethu.CodeClash.models.Match;
import com.Sethu.CodeClash.models.Penalty;
import com.Sethu.CodeClash.models.SubmissionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/match")
@CrossOrigin(origins = "*")
public class MatchController {

    private final SubmissionService submissionService;
    private final MatchDAO matchDAO;


    public MatchController(SubmissionService submissionService, MatchDAO matchDAO) {
        this.submissionService = submissionService;
        this.matchDAO = matchDAO;
    }

    @PostMapping("/submit")
    public ResponseEntity<SubmissionResponse> submitCode(@RequestBody SubmissionInput input) {
        SubmissionResponse result = submissionService.evaluate(input);
        return ResponseEntity.ok(result);
    }

    // Read-only: the arena timer resolves the match by fetching the final winner
    // (currentWinner, scored by points in SubmissionService) when time runs out.
    @GetMapping("/{id}")
    public ResponseEntity<MatchResultResponse> getMatchResult(@PathVariable String id) {
        Match match = matchDAO.findById(id);
        if (match == null) {
            return ResponseEntity.notFound().build();
        }
        String winnerUsername = match.getCurrentWinner() != null
                ? match.getCurrentWinner().getUsername() : null;

        MatchResultResponse response = new MatchResultResponse(
                String.valueOf(match.getId()),
                winnerUsername,
                match.getStatus(),
                winnerUsername != null
                        ? winnerUsername + " won the match"
                        : "No winner — match ended with no correct solution"
        );
        return ResponseEntity.ok(response);
    }
}
