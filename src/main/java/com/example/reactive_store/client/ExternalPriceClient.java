package com.example.reactive_store.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ExternalPriceClient {

    private final WebClient webClient;

    public ExternalPriceClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://api.exemplo.com").build();
    }

    public Mono<String> getPriceCheck(String productId) {
        return webClient.get()
                .uri("/prices/{id}", productId)
                .retrieve()
                .bodyToMono(String.class)
                .onErrorReturn("Indisponível");
    }
}