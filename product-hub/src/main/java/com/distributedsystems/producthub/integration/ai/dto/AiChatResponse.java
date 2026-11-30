package com.distributedsystems.producthub.integration.ai.dto;

public record AiChatResponse(
        String message,
        String conversationId
) {
}