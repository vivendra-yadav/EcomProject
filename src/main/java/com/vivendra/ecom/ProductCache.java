package com.vivendra.ecom;
import java.util.HashMap;
import java.util.Map;

// Simulates a Redis caching layer for faster product lookups
public class ProductCache {
    private final Map<String, Product> cache = new HashMap<>();

    public Product get(String productId) {
        return cache.get(productId);
    }

    public void put(Product product) {
        cache.put(product.getId(), product);
    }
}