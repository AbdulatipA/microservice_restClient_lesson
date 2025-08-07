package org.example.client_service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl("http://localhost:8080")
                .defaultRequest(requestHeadersSpec -> {
                    requestHeadersSpec.headers(headers -> headers.set("x-api-key", "standardKey"));
                })
                .build();
    }
}
