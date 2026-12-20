package com.vivendra.ecom;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ecom")
public class EcommerceController {

    private final ProductRepository productRepository;

    // Constructor Injection (Recommended in Spring Boot)
    public EcommerceController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Naya product MySQL mein SAVE karne ke liye
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // 2. Saare products MySQL se FETCH karne ke liye
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. Ek specific product ID se FETCH karne ke liye
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}