package com.distributedsystems.producthub.chat.service;

import com.distributedsystems.producthub.chat.dto.ChatRequest;
import com.distributedsystems.producthub.chat.dto.ChatResponse;

public interface ChatService {

    ChatResponse chat(ChatRequest request);
}