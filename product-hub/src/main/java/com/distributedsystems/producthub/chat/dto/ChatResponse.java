package com.distributedsystems.producthub.chat.dto;

public record ChatResponse(
        String message,
        String conversationId
) {
}