# Enventuate Ordering Microservices System

This project is a Java 21, Spring Boot 3.x, event-driven microservices system implementing Saga orchestration using Eventuate Tram and Kafka. Each service has its own PostgreSQL database. The system is structured as a multi-module Maven project.

## Modules
- **order-service**: Handles order placement and saga orchestration
- **inventory-service**: Manages product inventory and stock reservations
- **payment-service**: Processes customer payments
- **shipping-service**: Handles shipping of products
- **notification-service**: Notifies customers of order status
- **api-gateway**: Ingress point for order creation and status checks
- **common**: Shared DTOs, events, and saga definitions

## Architecture

```mermaid
flowchart TD
    A[API Gateway] -->|REST| B(Order Service)
    B -->|Reserve Items| C(Inventory Service)
    C -->|Inventory Reserved| D(Payment Service)
    D -->|Payment Success| E(Shipping Service)
    E -->|Shipped| F(Notification Service)
    F -->|Notify| G[Customer]
    C -.->|Inventory Failed| F
    D -.->|Payment Failed| F
    E -.->|Shipping Failed| F
    B -.->|Order Failed| F
```

## Saga Orchestration
- Order Service starts a saga for each order
- Inventory, Payment, and Shipping services participate in the saga
- Notification Service listens for key events to notify customers
- Compensation actions are triggered on failure at any step

## Tech Stack
- Java 21
- Spring Boot 3.x (WebFlux)
- Eventuate Tram Saga (Kafka transport)
- PostgreSQL (per service)
- Spring Cloud Gateway

---

See each module for more details. 