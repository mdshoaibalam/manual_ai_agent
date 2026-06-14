package com.ai.chatbot.dto;

public record ChatRequest(
        String sessionId, String message) {
}
