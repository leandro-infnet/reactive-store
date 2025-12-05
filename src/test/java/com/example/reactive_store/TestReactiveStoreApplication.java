package com.example.reactive_store;

import org.springframework.boot.SpringApplication;

public class TestReactiveStoreApplication {

	public static void main(String[] args) {
		SpringApplication.from(ReactiveStoreApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
