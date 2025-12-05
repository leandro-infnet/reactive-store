package com.example.reactive_store.repository;

import com.example.reactive_store.model.Product;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

// Nota: CrudRepository é bloqueante
@Repository
public interface ProductRepository extends CrudRepository<Product, Long> { }