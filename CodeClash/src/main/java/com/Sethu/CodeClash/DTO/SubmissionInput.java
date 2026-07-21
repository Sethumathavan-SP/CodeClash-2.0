package com.Sethu.CodeClash.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionInput {
    private String code;
    private String language;
    private String matchId;
    private String senderId;
    private Integer SubmissionTime;
}