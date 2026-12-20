package com.vivendra.ecom;
// Simulates Kafka-based event-driven email notifications
public class OrderEventService {
    public void publishOrderPlacedEvent(String userEmail, Product product) {
        System.out.println("[Kafka Event] OrderPlaced -> Sending confirmation email to "
                + userEmail + " for " + product.getName() + " (Rs. " + product.getPrice() + ")");
    }
}