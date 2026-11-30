package com.distributedsystems.producthub.chat.service;

import com.distributedsystems.producthub.chat.dto.ChatRequest;
import com.distributedsystems.producthub.chat.dto.ChatResponse;
import com.distributedsystems.producthub.integration.ai.client.AiServiceClient;
import com.distributedsystems.producthub.integration.ai.dto.GraphQLRequest;
import com.distributedsystems.producthub.integration.ai.dto.GraphQLResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private static final String CHAT_MUTATION = """
            mutation Chat($input: ChatInput!) {
                chat(input: $input) {
                    message
                    conversationId
                }
            }
            """;

    private final AiServiceClient aiServiceClient;

    @Override
    public ChatResponse chat(ChatRequest request) {
        Map<String, Object> input = Map.of(
                "message", request.message(),
                "conversationId", request.conversationId() == null
                        ? ""
                        : request.conversationId()
        );

        GraphQLRequest graphQLRequest = new GraphQLRequest(
                CHAT_MUTATION,
                Map.of("input", input)
        );

        GraphQLResponse graphQLResponse = aiServiceClient.execute(graphQLRequest);

        if (graphQLResponse.errors() != null && !graphQLResponse.errors().isEmpty()) {
            throw new IllegalStateException(
                    "AI Service returned an error: "
                            + graphQLResponse.errors().getFirst().message()
            );
        }

        if (graphQLResponse.data() == null || graphQLResponse.data().chat() == null) {
            throw new IllegalStateException("AI Service returned an empty response.");
        }

        return new ChatResponse(
                graphQLResponse.data().chat().message(),
                graphQLResponse.data().chat().conversationId()
        );
    }
}