
# Online Shopping Application Using Java Spring Boot Microservices

## 1. Project Overview

This project is an Online Shopping Application developed using Java Spring Boot Microservices architecture.

The application is divided into independent microservices for Product, User, Order, and Payment management. API Gateway handles client requests, while Eureka Server provides service discovery.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Data JPA
- MySQL 8
- Maven
- Docker and Docker Compose
- Postman
- Resilience4j
- VS Code

## 3. Microservices

| Service | Port | Database |
|---|---:|---|
| API Gateway | 8080 | - |
| Eureka Server | 8761 | - |
| Product Service | 8081 | productdb |
| User Service | 8082 | userdb |
| Order Service | 8083 | orderdb |
| Payment Service | 8084 | paymentdb |

## 4. Architecture

The application uses microservices architecture.

- API Gateway routes client requests.
- Eureka Server registers and discovers services.
- Product Service manages products.
- User Service manages user information.
- Order Service manages orders and communicates with Product and User services.
- Payment Service manages payments and communicates with Order Service.
- Resilience4j provides circuit breaker functionality.
- Each business service uses a separate MySQL database.
- Docker Compose runs the application containers.

See `docs/architecture.md` for the architecture diagram.

## 5. API Endpoints

Base URL: http://localhost:8080

### Product Service
- GET /product-service/api/products
- POST /product-service/api/products
- PUT /product-service/api/products/{id}
- DELETE /product-service/api/products/{id}

### User Service
- GET /user-service/api/users
- POST /user-service/api/users
- PUT /user-service/api/users/{id}
- DELETE /user-service/api/users/{id}

### Order Service
- GET /order-service/api/orders
- POST /order-service/api/orders
- PUT /order-service/api/orders/{id}
- DELETE /order-service/api/orders/{id}

### Payment Service
- GET /payment-service/api/payments
- POST /payment-service/api/payments
- PUT /payment-service/api/payments/{id}
- DELETE /payment-service/api/payments/{id}

## 6. Database

Four MySQL databases are used:

- productdb
- userdb
- orderdb
- paymentdb

SQL schema script: `database/schema.sql`

## 7. Running the Application Using Docker

Make sure Docker Desktop is running.

From the project root, execute:

```bash
docker compose up -d --build
```

Check running containers:

```bash
docker compose ps
```

Stop the application:

```bash
docker compose down
```

## 8. Service Discovery

Eureka Dashboard:

http://localhost:8761

The dashboard displays registered microservices and their availability.

## 9. Inter-Service Communication

- Order Service communicates with Product Service to retrieve product details.
- Order Service communicates with User Service to verify users.
- Payment Service communicates with Order Service to verify orders.

## 10. Resilience

Resilience4j Circuit Breaker is configured for inter-service calls to handle service failures and improve application reliability.

## 11. Security

The User Service hides password fields from JSON API responses using Jackson's WRITE_ONLY property access.

## 12. Project Structure

```text
javatask1/
├── api-gateway/
├── eureka-server/
├── product-service/
├── user-service/
├── order-service/
├── payment-service/
├── database/
│   └── schema.sql
├── docs/
│   └── architecture.md
├── docker-compose.yml
├── .env
└── README.md
```

## 13. Conclusion

The Online Shopping Application demonstrates microservices architecture using Spring Boot, REST APIs, Eureka service discovery, API Gateway, MySQL, Resilience4j, and Docker Compose.
