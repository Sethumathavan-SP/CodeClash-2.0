package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.DTO.LeaderboardEntry;
import com.Sethu.CodeClash.Services.LeaderboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaderboard")
@CrossOrigin(origins = "*")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping("/top")
    public List<LeaderboardEntry> getTopPlayers(@RequestParam(defaultValue = "10") int limit) {
        return leaderboardService.getTopPlayers(limit);
    }

    @GetMapping("/user/{userId}")
    public LeaderboardEntry getUserRank(@PathVariable String userId) {
        return leaderboardService.getUserRank(userId);
    }
}
