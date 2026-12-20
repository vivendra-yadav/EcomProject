package com.vivendra.ecom;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ecom")
public class EcommerceController {

    private final EcommerceService service = new EcommerceService();

    public EcommerceController() {
        service.addProduct(new Product("P101", "Mechanical Keyboard", 3499.0));
        service.addProduct(new Product("P102", "Wireless Mouse", 1299.0));
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable String id) {
        return service.getProductById(id);
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestParam String email, @RequestParam String productId) {
        service.placeOrder(email, productId);
        return "Order processed for product " + productId + " (notification sent to " + email + ")";
    }
}