package com.distributedsystems.producthub.integration.ai.client;

import com.distributedsystems.producthub.integration.ai.dto.GraphQLRequest;
import com.distributedsystems.producthub.integration.ai.dto.GraphQLResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange
public interface AiServiceClient {

    @PostExchange("/graphql")
    GraphQLResponse execute(@RequestBody GraphQLRequest request);
}