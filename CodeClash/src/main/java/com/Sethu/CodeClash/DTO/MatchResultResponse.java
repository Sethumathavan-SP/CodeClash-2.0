package com.Sethu.CodeClash.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchResultResponse {
    private String matchId;
    private String winnerUsername;
    private String status;   // e.g. COMPLETED, ABANDONED
    private String message;
}
