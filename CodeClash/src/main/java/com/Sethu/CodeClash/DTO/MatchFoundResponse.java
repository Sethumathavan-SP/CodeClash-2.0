package com.Sethu.CodeClash.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchFoundResponse {
    private String matchId;
    private String opponentUsername;
    private String questionId;
    private String questionTitle;
    private String questionDescription;
    private String questionDifficulty;
    private int timeLimitMinutes;
    private List<SampleIO> sampleTestCases;
    private Long matchStartTime; // server epoch ms when the match was created (for a synced timer)

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SampleIO {
        private String input;
        private String expectedOutput;
    }
}
