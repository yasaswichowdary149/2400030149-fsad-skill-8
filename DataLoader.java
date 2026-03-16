package com.example.productsearch.startup;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    private final ProductRepository repository;

    public DataLoader(ProductRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void loadSampleData() {
        repository.save(new Product("Coffee Mug", "Home", 12.99));
        repository.save(new Product("Standing Desk", "Office", 299.95));
        repository.save(new Product("Gaming Chair", "Office", 189.50));
        repository.save(new Product("Noise-cancelling Headphones", "Electronics", 249.99));
        repository.save(new Product("LED Desk Lamp", "Home", 35.00));
        repository.save(new Product("4K Monitor", "Electronics", 479.90));
    }
}
