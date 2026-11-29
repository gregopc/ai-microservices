package com.distributedsystems.mcp_server.producthub;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ProductHubClient {

    private final RestClient restClient;

    public ProductHubClient(
            RestClient.Builder restClientBuilder,
            @Value("${product-hub.base-url}") String baseUrl
    ) {
        this.restClient = restClientBuilder
                .baseUrl(baseUrl)
                .build();
    }

    public List<ProductSummary> searchProducts(String query) {

        ProductSearchResponse response = restClient.get()
                .uri("/products/search?query={query}&page=0&size=12", query)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (response == null || response.content() == null) {
            return List.of();
        }

        return response.content();
    }

    public record ProductSearchResponse(
            List<ProductSummary> content
    ) {}

    public record ProductSummary(
            String name,
            String description,
            String category,
            BigDecimal price,
            Integer stock
    ) {}
}