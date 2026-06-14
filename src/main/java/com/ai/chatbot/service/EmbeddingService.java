package com.ai.chatbot.service;

import com.ai.chatbot.dto.EmbeddingResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class EmbeddingService {
    private final WebClient webClient =
            WebClient.builder()
                    .baseUrl("http://localhost:11434")
                    .build();

    public List<Double> generateEmbedding(
            String text
    ) {

        Map<String,Object> request =
                Map.of(
                        "model",
                        "nomic-embed-text",
                        "prompt",
                        text
                );

        EmbeddingResponse response =
                webClient.post()
                        .uri("/api/embeddings")
                        .bodyValue(request)
                        .retrieve()
                        .bodyToMono(
                                EmbeddingResponse.class
                        )
                        .block();

        return response.embedding();
    }


}
