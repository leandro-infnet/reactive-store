package com.example.reactive_store;

import com.example.reactive_store.model.Product;
import com.example.reactive_store.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class ReactiveStoreApplicationTests {

    @Autowired
    ProductRepository repository;

    @Test
    void contextLoads() {
        // Verificar se o Spring subiu sem erros
    }

    @Test
    void deveSalvarEBuscarProduto() {
        Product produto = new Product();
        produto.setName("Mouse Gamer");
        produto.setPrice(150.00);

        repository.save(produto);

        var produtoSalvo = repository.findAll().iterator().next();

        assert produtoSalvo.getName().equals("Mouse Gamer");
    }
}