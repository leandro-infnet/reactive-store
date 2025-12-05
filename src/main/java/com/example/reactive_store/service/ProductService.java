package com.example.reactive_store.service;

import com.example.reactive_store.model.Product;
import com.example.reactive_store.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Transformar bloqueio em reativo
    public Mono<Product> save(Product product) {
        return Mono.fromCallable(() -> repository.save(product))
                .subscribeOn(Schedulers.boundedElastic()); // Isolar Thread
    }

    public Flux<Product> findAll() {
        return Mono.fromCallable(repository::findAll)
                .flatMapMany(Flux::fromIterable)
                .subscribeOn(Schedulers.boundedElastic());
    }
}