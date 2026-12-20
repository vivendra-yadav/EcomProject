# E-Commerce Backend (Core Demo)

A clean Java project demonstrating core e-commerce backend workflows: product cataloging, Redis-style caching, payment handling, and Kafka-style event-driven order notifications.

## Key Features
- **Product Catalog:** Simple product model and lookup via `EcommerceService`
- **Caching Layer:** `ProductCache` simulates Redis cache hits and misses to reduce database lookups
- **Order Flow:** Simulates Stripe payment processing and Kafka-style `OrderPlaced` email notifications

## Project Structure
- `Product.java` – Product model (id, name, price)
- `ProductCache.java` – In-memory cache simulation (Redis-style)
- `OrderEventService.java` – Event-driven notification simulation (Kafka-style)
- `EcommerceService.java` – Core service for catalog lookup, caching, and order placement
- `Main.java` – Console runner demonstrating cache miss, cache hit, and order flow

## How to Run
```bash
javac Product.java ProductCache.java OrderEventService.java EcommerceService.java Main.java && java Main
