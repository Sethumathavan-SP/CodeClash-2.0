package com.Sethu.CodeClash.DTO;

public record ExecuteRequest(
        String language,
        String sourceCode,
        String stdin,
        int timeLimit,
        int memoryLimit
) {}