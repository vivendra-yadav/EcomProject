# E-Commerce Backend (Spring Boot & MySQL)

A Spring Boot RESTful backend for e-commerce product management, powered by Spring Data JPA and MySQL.

## Tech Stack
- **Java 17**
- **Spring Boot 3.2.5** (Spring Web, Spring Data JPA)
- **MySQL 8.x**
- **Maven**

## Key Features
- **RESTful Product APIs:** Add new products, fetch all products, and retrieve a product by ID.
- **Database Integration:** Connected to MySQL (`ecom_db`) using Spring Data JPA and Hibernate ORM (`ddl-auto=update`).
- **Modular Architecture:** Includes product model, JPA repository, and REST controller layers.

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/ecom/products` | Save a new product to MySQL |
| `GET` | `/api/ecom/products` | Fetch all products |
| `GET` | `/api/ecom/products/{id}` | Fetch a product by its ID |

### Sample Request (`POST /api/ecom/products`)
```json
{
  "id": "P102",
  "name": "Wireless Mouse",
  "price": 1299.0
}
