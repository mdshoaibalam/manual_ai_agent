package com.ai.chatbot.service;

import com.pgvector.PGvector;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PgVectorStoreService {

    private final JdbcTemplate jdbcTemplate;

    public void saveChunk(
            String documentName,
            String content,
            List<Double> embedding
    ) {

        jdbcTemplate.update(
                """
                INSERT INTO document_chunks
                (
                    id,
                    document_name,
                    content,
                    embedding
                )
                VALUES (?, ?, ?, ?)
                """,
                UUID.randomUUID(),
                documentName,
                content,
                new PGvector(
                        toFloatArray(
                                embedding
                        )
                )
        );
    }
    private float[] toFloatArray(
            List<Double> embedding
    ) {

        float[] result =
                new float[embedding.size()];

        for(int i = 0; i < embedding.size(); i++) {

            result[i] =
                    embedding.get(i)
                            .floatValue();
        }

        return result;
    }
}
