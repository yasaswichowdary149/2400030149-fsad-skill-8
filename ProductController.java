package com.example.productsearch.controller;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        var products = repository.findByCategory(category);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        var products = repository.findByPriceBetween(min, max);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedByPrice() {
        var products = repository.findAllOrderByPriceAsc();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> getExpensive(@PathVariable double price) {
        var products = repository.findProductsAbovePrice(price);
        return ResponseEntity.ok(products);
    }
}
