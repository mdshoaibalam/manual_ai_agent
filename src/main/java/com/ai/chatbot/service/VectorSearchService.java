package com.ai.chatbot.service;

import com.ai.chatbot.dto.SearchResult;
import com.ai.chatbot.model.DocumentChunk;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VectorSearchService {
    private final EmbeddingService embeddingService;
    private final SimilarityService similarityService;
    private final InMemoryVectorStore vectorStore;

    public List<SearchResult> search(
            String question
    ) {

        List<Double> queryEmbedding =
                embeddingService
                        .generateEmbedding(question);

        return vectorStore
                .getChunks()
                .stream()
                .map(chunk -> {
                    double score = similarityService.cosineSimilarity(
                            queryEmbedding,
                            chunk.embedding()
                    );
                    System.out.println(
                            chunk.content()
                            + "-> " + score
                    );

                    return  new SearchResult(
                            chunk.documentName(),
                            chunk.content(),
                            score
                    );
                })
                .filter(result -> result.score() > 0.50)
                .sorted((a, b) ->
                     Double.compare(
                            b.score(),
                            a.score()
                    )
                )
                .limit(3)
                .toList();
    }
}
