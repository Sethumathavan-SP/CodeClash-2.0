package com.Sethu.CodeClash.Services;


public class RunResult {

    public final String stdout;
    public final String stderr;
    public final int exitCode;
    public final boolean timedOut;
    public final boolean compileFailed;

    public RunResult(String stdout, String stderr, int exitCode, boolean timedOut, boolean compileFailed) {
        this.stdout = stdout == null ? "" : stdout;
        this.stderr = stderr == null ? "" : stderr;
        this.exitCode = exitCode;
        this.timedOut = timedOut;
        this.compileFailed = compileFailed;
    }

    @Override
    public String toString() {
        return "RunResult{" +
                "stdout='" + stdout + '\'' +
                ", stderr='" + stderr + '\'' +
                ", exitCode=" + exitCode +
                ", timedOut=" + timedOut +
                ", compileFailed=" + compileFailed +
                '}';
    }
}
