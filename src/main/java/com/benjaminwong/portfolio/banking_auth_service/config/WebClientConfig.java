package com.benjaminwong.portfolio.banking_auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder webClientBuilder) {
        // This builder is automatically injected from common-web
        // with ObservationRegistry already configured.
        return webClientBuilder.build();
    }
}