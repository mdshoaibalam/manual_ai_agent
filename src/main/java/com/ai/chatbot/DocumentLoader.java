package com.ai.chatbot;

import com.ai.chatbot.model.DocumentChunk;
import com.ai.chatbot.service.EmbeddingService;
import com.ai.chatbot.service.InMemoryVectorStore;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DocumentLoader {

    private final EmbeddingService embeddingService;
    private final InMemoryVectorStore vectorStore;

    @PostConstruct
    public void load() throws Exception {

        String document =
                new String(
                        getClass()
                                .getResourceAsStream(
                                        "/company-policy.txt")
                                .readAllBytes()
                );

        String[] chunks =
                document.split("\\.");

        int index = 1;

        for(String chunk : chunks) {

            if(chunk.isBlank()) {
                continue;
            }

            List<Double> embedding =
                    embeddingService.generateEmbedding(
                            chunk
                    );

            vectorStore.add(
                    new DocumentChunk(
                            String.valueOf(index++),
                            "test",
                            chunk.trim(),
                            embedding
                    )
            );
        }
        List<Double> embedding1 =
                embeddingService.generateEmbedding(
                        "hello world"
                );

        System.out.println(
                "Embedding Size = "
                        + embedding1.size()
        );

        System.out.println(
                "Loaded chunks: "
                        + vectorStore.getChunks().size()
        );
    }
}