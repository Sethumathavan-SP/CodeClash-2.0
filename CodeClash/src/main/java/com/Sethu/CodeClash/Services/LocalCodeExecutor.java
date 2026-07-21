package com.Sethu.CodeClash.Services;

import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Executes submitted source code using the real language runtimes installed on the
 * host (javac/java, python, g++, node). This is a genuine judge: it compiles/runs
 * the code and captures the actual stdout/stderr/exit code, so results are real
 * (no hardcoded "always accepted").
 *
 * Languages: java, python, cpp, javascript.
 */
@Component
public class LocalCodeExecutor {

    /** Hard limit per run (compile + execute). */
    private static final long RUN_TIMEOUT_MS = 10_000;
    private static final int MAX_OUTPUT_CHARS = 200_000;
    private static final Pattern JAVA_CLASS = Pattern.compile("(?:public\\s+)?class\\s+([A-Za-z_]\\w*)");

    public RunResult execute(String code, String language, String input) {
        Path workDir = null;
        try {
            workDir = Files.createTempDirectory("codeclash");
            String fileName = writeSource(code, language, workDir);

            if ("java".equals(language)) {
                String className = extractJavaClassName(code);
                ProcessResult compile = runProcess(List.of("javac", fileName), "", workDir, RUN_TIMEOUT_MS);
                if (compile.timedOut || compile.exitCode != 0) {
                    return new RunResult("", compile.stderr, compile.exitCode, compile.timedOut, true);
                }
                ProcessResult run = runProcess(List.of("java", className), input, workDir, RUN_TIMEOUT_MS);
                return new RunResult(run.stdout, run.stderr, run.exitCode, run.timedOut, false);
            }

            if ("cpp".equals(language)) {
                ProcessResult compile = runProcess(
                        List.of("g++", "-O2", "-o", "prog", fileName), "", workDir, RUN_TIMEOUT_MS);
                if (compile.timedOut || compile.exitCode != 0) {
                    return new RunResult("", compile.stderr, compile.exitCode, compile.timedOut, true);
                }
                List<String> runCmd = isWindows() ? List.of("prog.exe") : List.of("./prog");
                ProcessResult run = runProcess(runCmd, input, workDir, RUN_TIMEOUT_MS);
                return new RunResult(run.stdout, run.stderr, run.exitCode, run.timedOut, false);
            }

            if ("python".equals(language)) {
                ProcessResult run = runProcess(List.of("python", fileName), input, workDir, RUN_TIMEOUT_MS);
                return new RunResult(run.stdout, run.stderr, run.exitCode, run.timedOut, false);
            }

            if ("javascript".equals(language)) {
                ProcessResult run = runProcess(List.of("node", fileName), input, workDir, RUN_TIMEOUT_MS);
                return new RunResult(run.stdout, run.stderr, run.exitCode, run.timedOut, false);
            }

            return new RunResult("", "Unsupported language: " + language, 1, false, true);
        } catch (Exception e) {
            return new RunResult("", "Executor error: " + e.getMessage(), 1, false, false);
        } finally {
            if (workDir != null) {
                deleteRecursively(workDir);
            }
        }
    }

    private String writeSource(String code, String language, Path dir) throws IOException {
        String name;
        switch (language) {
            case "java" -> name = extractJavaClassName(code) + ".java";
            case "cpp" -> name = "main.cpp";
            case "python" -> name = "main.py";
            case "javascript" -> name = "main.js";
            default -> name = "main.txt";
        }
        Files.writeString(dir.resolve(name), code == null ? "" : code, StandardCharsets.UTF_8);
        return name;
    }

    private String extractJavaClassName(String code) {
        if (code == null) return "Main";
        Matcher m = JAVA_CLASS.matcher(code);
        return m.find() ? m.group(1) : "Main";
    }

    private boolean isWindows() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }

    private ProcessResult runProcess(List<String> command, String input, Path workDir, long timeoutMs) {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.directory(workDir.toFile());
            pb.redirectErrorStream(false);
            Process process = pb.start();

            String stdin = input == null ? "" : input;
            Thread stdinThread = new Thread(() -> {
                try (OutputStream os = process.getOutputStream()) {
                    os.write(stdin.getBytes(StandardCharsets.UTF_8));
                    os.flush();
                } catch (IOException ignored) {
                    // process may have closed stdin; ignore
                }
            });
            stdinThread.start();

            Future<String> outFuture = pool.submit(slurp(process.getInputStream()));
            Future<String> errFuture = pool.submit(slurp(process.getErrorStream()));

            boolean finished = process.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
            if (!finished) {
                process.destroyForcibly();
                process.waitFor();
                String stderr = errFuture.get(2, TimeUnit.SECONDS);
                return new ProcessResult(outFuture.get(2, TimeUnit.SECONDS),
                        stderr + "\n[Time limit exceeded]", 124, true);
            }

            stdinThread.join(1_000);
            return new ProcessResult(outFuture.get(2, TimeUnit.SECONDS),
                    errFuture.get(2, TimeUnit.SECONDS), process.exitValue(), false);
        } catch (Exception e) {
            return new ProcessResult("", "Failed to run: " + e.getMessage(), 1, false);
        } finally {
            pool.shutdownNow();
        }
    }

    private Callable<String> slurp(InputStream is) {
        return () -> {
            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                char[] buf = new char[4096];
                int n;
                while ((n = br.read(buf)) != -1) {
                    sb.append(buf, 0, n);
                    if (sb.length() > MAX_OUTPUT_CHARS) {
                        sb.append("\n[output truncated]");
                        break;
                    }
                }
            }
            return sb.toString();
        };
    }

    private void deleteRecursively(Path path) {
        try {
            if (Files.exists(path)) {
                Files.walk(path)
                        .sorted((a, b) -> b.compareTo(a))
                        .forEach(p -> {
                            try { Files.deleteIfExists(p); } catch (IOException ignored) { }
                        });
            }
        } catch (Exception ignored) {
            // best-effort cleanup
        }
    }

    private static class ProcessResult {
        final String stdout;
        final String stderr;
        final int exitCode;
        final boolean timedOut;

        ProcessResult(String stdout, String stderr, int exitCode, boolean timedOut) {
            this.stdout = stdout == null ? "" : stdout;
            this.stderr = stderr == null ? "" : stderr;
            this.exitCode = exitCode;
            this.timedOut = timedOut;
        }
    }
}
