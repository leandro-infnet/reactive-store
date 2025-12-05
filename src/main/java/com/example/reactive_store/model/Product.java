package com.example.reactive_store.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table("PRODUCTS")
public class Product {
    @Id
    private Long id;
    private String name;
    private Double price;
}