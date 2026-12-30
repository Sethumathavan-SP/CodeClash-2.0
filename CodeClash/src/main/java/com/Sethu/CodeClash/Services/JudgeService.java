
package com.Sethu.CodeClash.Services;

import java.net.http.HttpClient;
import java.time.Duration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import com.Sethu.CodeClash.DTO.ExecuteRequest;
import com.Sethu.CodeClash.DTO.ExecuteResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class JudgeService {

    private final RestClient restClient;

    public JudgeService(
            @Value("${judge.service.url:http://judge:8081}") String judgeUrl
    ) {
        HttpClient httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofSeconds(3))
                .build();

        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(httpClient);
        factory.setReadTimeout(Duration.ofSeconds(30));

        this.restClient = RestClient.builder()
                .baseUrl(judgeUrl)
                .requestFactory(factory)
                .build();
    }

    public RunResult execute(
            String code,
            String language,
            String input
    ) {

        ExecuteRequest request = new ExecuteRequest(
                language,
                code,
                input,
                2000,
                256
        );

        try {
            System.out.println("started");
            ExecuteResponse response = restClient.post()
                    .uri("/execute")
                    .body(request)
                    .retrieve()
                    .body(ExecuteResponse.class);

            System.out.println(response);
            if (response == null) {
                return new RunResult(
                        "",
                        "Empty response from Judge service",
                        1,
                        false,
                        false
                );
            }

            return new RunResult(
                    response.stdout(),
                    response.stderr(),
                    response.exitCode(),
                    response.timedOut(),
                    response.compileFailed()
            );

        } catch (Exception e) {
            return new RunResult(
                    "",
                    "Judge service error: " + e.getMessage(),
                    1,
                    false,
                    false
            );
        }
    }
}
