package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.DTO.LeaderboardEntry;
import com.Sethu.CodeClash.db.LeaderboardDAO;
import com.Sethu.CodeClash.models.Leaderboard;
import com.Sethu.CodeClash.models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class LeaderboardService {

    private static final double START_RATING = 1000.0;
    private static final double K_FACTOR = 32.0; // Elo K-factor

    private final LeaderboardDAO leaderboardDAO;

    public LeaderboardService(LeaderboardDAO leaderboardDAO) {
        this.leaderboardDAO = leaderboardDAO;
    }

    /** Returns the user's leaderboard row, creating one with a starting rating if absent. */
    public Leaderboard getOrCreate(User user) {
        Leaderboard existing = leaderboardDAO.findByUserId(user.getId());
        if (existing != null) {
            return existing;
        }
        Leaderboard fresh = new Leaderboard();
        fresh.setUser(user);
        fresh.setWins(0);
        fresh.setTotalMatches(0);
        fresh.setRating(START_RATING);
        fresh.setUpdatedAt(System.currentTimeMillis());
        leaderboardDAO.save(fresh);
        return fresh;
    }

    /** Records one finished match using an Elo update: each player's rating moves toward
     *  the actual result by K_FACTOR, scaled by how unexpected the result was. */
    public void recordResult(User winner, User loser) {
        Leaderboard w = getOrCreate(winner);
        Leaderboard l = getOrCreate(loser);

        w.setWins(w.getWins() + 1);
        w.setTotalMatches(w.getTotalMatches() + 1);
        l.setTotalMatches(l.getTotalMatches() + 1);

        w.setRating(round(w.getRating() + K_FACTOR * (1 - expectedScore(w.getRating(), l.getRating()))));
        l.setRating(round(Math.max(0, l.getRating() + K_FACTOR * (0 - expectedScore(l.getRating(), w.getRating())))));

        w.setUpdatedAt(System.currentTimeMillis());
        l.setUpdatedAt(System.currentTimeMillis());

        leaderboardDAO.update(w);
        leaderboardDAO.update(l);
    }

    /** Probability that ratingA beats ratingB (standard Elo expectation). */
    private double expectedScore(double ratingA, double ratingB) {
        return 1.0 / (1.0 + Math.pow(10, (ratingB - ratingA) / 400.0));
    }

    private double round(double rating) {
        return Math.round(rating);
    }

    public List<LeaderboardEntry> getTopPlayers(int limit) {
        List<Leaderboard> rows = leaderboardDAO.findAll();
        if (rows == null) rows = new ArrayList<>();

        // A user may have legacy duplicate rows; collapse to one entry per user by
        // SUMMING their wins and matches (the true record) and taking the highest rating.
        // Picking a single "best" row previously made every player look 100% (the
        // highest-rated duplicate was always a 1/1 winner row).
        Map<String, Leaderboard> byUser = new LinkedHashMap<>();
        for (Leaderboard row : rows) {
            if (row.getUser() == null) continue;
            String uid = row.getUser().getId();
            byUser.merge(uid, row, (a, b) -> {
                Leaderboard merged = new Leaderboard();
                merged.setUser(a.getUser());
                merged.setWins((a.getWins() == null ? 0 : a.getWins())
                             + (b.getWins() == null ? 0 : b.getWins()));
                merged.setTotalMatches((a.getTotalMatches() == null ? 0 : a.getTotalMatches())
                                     + (b.getTotalMatches() == null ? 0 : b.getTotalMatches()));
                merged.setRating(Math.max(a.getRating() == null ? 0 : a.getRating(),
                                          b.getRating() == null ? 0 : b.getRating()));
                merged.setUpdatedAt(Math.max(a.getUpdatedAt() == null ? 0 : a.getUpdatedAt(),
                                             b.getUpdatedAt() == null ? 0 : b.getUpdatedAt()));
                return merged;
            });
        }

        List<Leaderboard> unique = new ArrayList<>(byUser.values());
        unique.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));

        List<LeaderboardEntry> result = new ArrayList<>();
        int rank = 1;
        for (Leaderboard row : unique.stream().limit(limit).toList()) {
            result.add(new LeaderboardEntry(
                    rank++, row.getUser().getUsername(), row.getWins(),
                    row.getTotalMatches(), row.getRating()));
        }
        return result;
    }

    public LeaderboardEntry getUserRank(String userId) {
        Leaderboard row = leaderboardDAO.findByUserId(userId);
        if (row == null) return null;
        long higher = leaderboardDAO.countHigherRated(row.getRating());
        return new LeaderboardEntry(
                (int) higher + 1, row.getUser().getUsername(),
                row.getWins(), row.getTotalMatches(), row.getRating());
    }
}
