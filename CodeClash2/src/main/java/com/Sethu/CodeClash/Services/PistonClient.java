package com.Sethu.CodeClash.Services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Calls the Piston code-execution API (https://emkc.org/api/v2/piston/execute) as
 * specified in missing.txt. Used as the primary judge when reachable; returns null
 * on any failure/timeout so the caller can fall back to the local executor.
 *
 * Note: Piston was unreachable from the validation environment, so in practice the
 * local executor is what runs the code here. The Piston path remains for production
 * environments where emkc.org is reachable.
 */
@Component
public class PistonClient {

    private static final String PISTON_URL = "https://emkc.org/api/v2/piston/execute";
    private static final long CONNECT_TIMEOUT_MS = 4_000;
    private static final long READ_TIMEOUT_MS = 15_000;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public PistonClient() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout((int) CONNECT_TIMEOUT_MS);
        factory.setReadTimeout((int) READ_TIMEOUT_MS);
        this.restTemplate = new RestTemplate(factory);
    }

    /**
     * @return a RunResult, or null if Piston is unreachable / returns an error.
     */
    public RunResult execute(String code, String language, String input) {
        try {
            Map<String, Object> body = Map.of(
                    "language", language,
                    "version", "*",
                    "files", List.of(Map.of("name", fileName(language, code), "content", code == null ? "" : code)),
                    "stdin", input == null ? "" : input
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            String responseBody = restTemplate.postForObject(PISTON_URL, request, String.class);
            if (responseBody == null) return null;

            JsonNode root = objectMapper.readTree(responseBody);

            JsonNode compile = root.get("compile");
            boolean compileFailed = compile != null && !compile.isNull()
                    && compile.has("code") && compile.get("code").asInt() != 0;

            JsonNode run = root.get("run");
            if (run == null) return null;

            String stdout = run.has("stdout") ? run.get("stdout").asText() : "";
            String stderr = run.has("stderr") ? run.get("stderr").asText() : "";
            int exitCode = run.has("code") ? run.get("code").asInt() : 1;
            boolean signaled = run.has("signal") && !run.get("signal").isNull();

            return new RunResult(stdout, stderr, exitCode, signaled, compileFailed);
        } catch (Exception e) {
            return null; // trigger fallback to local executor
        }
    }

    private String fileName(String language, String code) {

        return switch (language) {
            case "cpp" -> "Main.cpp";
            case "python" -> "main.py";
            case "javascript" -> "main.js";
            case "java" -> "Main.java";
            default -> "main.txt";
        };
    }
}
