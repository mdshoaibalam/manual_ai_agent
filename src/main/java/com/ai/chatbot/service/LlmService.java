package com.ai.chatbot.service;

import com.ai.chatbot.dto.OllamaRequest;
import com.ai.chatbot.dto.OllamaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class LlmService {

    @Value("${openai.api.key}")
    private String apiKey;
    private final WebClient webClient =
            WebClient.builder()
                    // .baseUrl("https://api.openai.com")
                    .baseUrl("http://localhost:11434")
                    .build();
    public String call(String prompt){
        OllamaRequest request = new OllamaRequest(
                "gemma3:1b",
                prompt,
                false
        );

        OllamaResponse response = webClient.post()
                .uri("/api/generate")
                .header("Authorization", "Bearer " + apiKey)
                .bodyValue(request)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        resp -> resp.bodyToMono(OllamaResponse.class)
                                .flatMap(error ->
                                        Mono.error(
                                                new RuntimeException(String.valueOf(error))
                                        )
                                )
                )
                .bodyToMono(OllamaResponse.class)
                .block();
        return response.response();
    }
}
