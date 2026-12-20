package com.vivendra.ecom;
import java.util.HashMap;
import java.util.Map;

public class EcommerceService {
    private final Map<String, Product> database = new HashMap<>();
    private final ProductCache cache = new ProductCache();
    private final OrderEventService eventService = new OrderEventService();

    public void addProduct(Product product) {
        database.put(product.getId(), product);
    }

    public Product getProductById(String productId) {
        Product cachedProduct = cache.get(productId);
        if (cachedProduct != null) {
            System.out.println("[CACHE HIT] Loaded from Redis cache: " + cachedProduct);
            return cachedProduct;
        }

        System.out.println("[CACHE MISS] Fetching from database...");
        Product product = database.get(productId);
        if (product != null) {
            cache.put(product);
        }
        return product;
    }

    public void placeOrder(String userEmail, String productId) {
        Product product = getProductById(productId);
        if (product == null) {
            System.out.println("Order failed: Product not found (" + productId + ")");
            return;
        }

        System.out.println("[Stripe Payment] Payment successful for " + product.getName());
        eventService.publishOrderPlacedEvent(userEmail, product);
    }
}