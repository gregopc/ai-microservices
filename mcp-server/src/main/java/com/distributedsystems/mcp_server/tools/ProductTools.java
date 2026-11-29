package com.distributedsystems.mcp_server.tools;

import com.distributedsystems.mcp_server.producthub.ProductHubClient;
import com.distributedsystems.mcp_server.producthub.ProductHubClient.ProductSummary;

import java.util.List;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class ProductTools {

    private final ProductHubClient productHubClient;

    public ProductTools(ProductHubClient productHubClient) {
        this.productHubClient = productHubClient;
    }

    @McpTool(
            name = "searchProducts",
            description = "Searches for products in the Product Hub catalog. " +
                    "Returns product name, description, category, price and stock."
    )
    public List<ProductSummary> searchProducts(
            @McpToolParam(
                    description = "Term used to search for products",
                    required = true
            )
            String query
    ) {
        return productHubClient.searchProducts(query);
    }
}