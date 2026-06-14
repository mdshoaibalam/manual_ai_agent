package com.ai.chatbot.dto;

import com.ai.chatbot.model.DocumentChunk;

public record SearchResult(
        String documentName,
        String content,
        double score
) {
}
