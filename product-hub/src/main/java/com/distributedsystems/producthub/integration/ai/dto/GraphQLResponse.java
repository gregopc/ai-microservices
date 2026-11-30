package com.distributedsystems.producthub.integration.ai.dto;

import java.util.List;

public record GraphQLResponse(
        GraphQLData data,
        List<GraphQLError> errors
) {
}