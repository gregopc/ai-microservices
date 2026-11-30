package com.distributedsystems.producthub.integration.ai.config;

import com.distributedsystems.producthub.integration.ai.client.AiServiceClient;

import io.micrometer.observation.ObservationRegistry;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class AiServiceClientConfig {

    @Bean
    @Primary
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    @LoadBalanced
    public RestClient.Builder loadBalancedRestClientBuilder(
            ObservationRegistry observationRegistry) {

        return RestClient.builder()
                .observationRegistry(observationRegistry);
    }

    @Bean
    public AiServiceClient aiServiceClient(
            @LoadBalanced RestClient.Builder restClientBuilder) {

        RestClient restClient = restClientBuilder
                .baseUrl("http://AI-SERVICE")
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(restClient);

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory.builderFor(adapter).build();

        return factory.createClient(AiServiceClient.class);
    }
}