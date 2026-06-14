package com.ai.chatbot.model;

import java.util.List;

public record DocumentChunk(String id,
                            String documentName,
                            String content,
                            List<Double> embedding) {
}
