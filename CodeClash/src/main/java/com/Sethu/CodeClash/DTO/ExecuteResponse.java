package com.Sethu.CodeClash.DTO;

public record ExecuteResponse(
        String stdout,
        String stderr,
        int exitCode,
        boolean timedOut,
        boolean compileFailed,
        long executionTime
) {}