package com.distributedsystems.producthub.data;

import com.distributedsystems.producthub.product.entity.Product;
import com.distributedsystems.producthub.product.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final ObjectMapper objectMapper;

    public DataLoader(
            ProductRepository productRepository,
            ObjectMapper objectMapper) {
        this.productRepository = productRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {

        if (productRepository.count() > 0) {
            System.out.println(
                    "Product catalog already contains data. Skipping initial data loading.");
            return;
        }

        try (InputStream inputStream =
                     getClass().getResourceAsStream("/products.json")) {

            if (inputStream == null) {
                throw new IllegalStateException("products.json not found");
            }

            List<Product> products = Arrays.asList(
                    objectMapper.readValue(inputStream, Product[].class));

            productRepository.saveAll(products);

            System.out.println(
                    "Initial product catalog loaded successfully. Products: "
                            + products.size());
        }
    }
}