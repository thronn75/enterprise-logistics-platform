# Enterprise Logistics & Fulfillment Platform

Enterprise-grade event-driven logistics platform built with Spring Boot microservices, Kafka, PostgreSQL and Docker Compose.

![Java 21](https://img.shields.io/badge/Java-21-blue)
![Spring Boot 3](https://img.shields.io/badge/Spring%20Boot-3-6DB33F)
![Kafka](https://img.shields.io/badge/Kafka-Event--Driven-black)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791)
![Microservices](https://img.shields.io/badge/Architecture-Microservices-orange)
![CI](https://github.com/YOUR_USERNAME/enterprise-logistics-platform/actions/workflows/ci.yml/badge.svg)

## Why this project?

This project was built to demonstrate production-grade backend engineering concepts used in modern enterprise systems:

- Event-driven microservice communication
- API Gateway routing
- Asynchronous processing with Kafka
- Containerized infrastructure with Docker Compose
- PostgreSQL persistence
- Distributed service architecture
- OpenAPI documentation
- Clean layered architecture

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Cloud Gateway
- PostgreSQL
- Kafka
- Docker Compose
- OpenAPI/Swagger

## Demo Assets

- Screenshots: `docs/screenshots/`
- Recommended GIF flow:
  - `POST /api/shipments`
  - `PATCH /api/shipments/{id}/status`
  - `GET /api/tracking/{shipmentId}`

## Architecture

- Client -> API Gateway -> `shipment-service`
- `shipment-service` -> Kafka -> `tracking-service`
- `tracking-service` -> PostgreSQL

```mermaid
flowchart LR
    Client[Client / Postman / Browser] --> Gateway[API Gateway :8080]
    Gateway --> Shipment[shipment-service :8081]
    Gateway --> Tracking[tracking-service :8082]
    Shipment --> Postgres[(PostgreSQL)]
    Tracking --> Postgres
    Shipment --> Kafka[(Kafka)]
    Kafka --> Tracking
```

## Run

```bash
./mvnw clean package -DskipTests
docker compose up --build
```

## API Docs

- Shipment Service: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
- Tracking Service: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)

## Through Gateway

- `http://localhost:8080/api/shipments`
- `http://localhost:8080/api/tracking/{shipmentId}`

## Future Improvements

- JWT Authentication
- Redis caching
- Kubernetes deployment
- CI/CD pipelines
- Observability with Prometheus and Grafana
- Resilience4j circuit breakers
- Distributed tracing
