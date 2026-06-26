package com.chacaroja.oauthsimpleflow.client.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {

    @Value("${library.service.url}")
    private String baseUrl;

    @Bean
    public RestClient libraryRestClient() {
        return RestClient.builder()
            .baseUrl(baseUrl)
            .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                String body = new String(response.getBody().readAllBytes());
                throw new RuntimeException(
                    "Service error: " + response.getStatusCode() + " — " + body
                );
            })
            .build();
    }
}
