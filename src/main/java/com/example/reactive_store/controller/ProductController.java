package com.example.reactive_store.controller;

import com.example.reactive_store.model.Product;
import com.example.reactive_store.service.ProductService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Product> create(@RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping
    public Flux<Product> listAll() {
        return service.findAll();
    }
}