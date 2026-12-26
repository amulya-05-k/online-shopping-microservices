
# Online Shopping Application - Architecture

```mermaid
flowchart TB
    Client["Client / Postman"]
    Gateway["API Gateway :8080"]
    Eureka["Eureka Discovery Server :8761"]

    Product["Product Service :8081"]
    User["User Service :8082"]
    Order["Order Service :8083"]
    Payment["Payment Service :8084"]

    ProductDB[("Product DB - MySQL")]
    UserDB[("User DB - MySQL")]
    OrderDB[("Order DB - MySQL")]
    PaymentDB[("Payment DB - MySQL")]

    Client --> Gateway

    Gateway --> Product
    Gateway --> User
    Gateway --> Order
    Gateway --> Payment

    Product --> ProductDB
    User --> UserDB
    Order --> OrderDB
    Payment --> PaymentDB

    Order -->|"Get product details"| Product
    Order -->|"Verify user"| User
    Payment -->|"Verify order"| Order

    Product -.-> Eureka
    User -.-> Eureka
    Order -.-> Eureka
    Payment -.-> Eureka
    Gateway -.-> Eureka

    Order -.-> Resilience["Resilience4j"]
    Payment -.-> Resilience

    Docker["Docker Compose"]
    Docker -.-> Gateway
    Docker -.-> Eureka
    Docker -.-> Product
    Docker -.-> User
    Docker -.-> Order
    Docker -.-> Payment
```
