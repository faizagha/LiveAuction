# Live Auction Marketplace Platform

![Java](https://img.shields.io/badge/Java-21-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen.svg)
![Go](https://img.shields.io/badge/Go-1.22-blue.svg)
![Docker](https://img.shields.io/badge/Docker-Compose-blue.svg)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-darkblue.svg)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-3.12-orange.svg)

A multi-sided, polyglot microservices platform designed to connect item owners with professional auctioneers, facilitating real-time, high-stakes auctions.

---

## ⚠️ Project Status: In Development ⚠️
This is a personal resume project currently under active development. The foundational architecture and core services are in place, but many business logic features are still being implemented.

### ✅ Completed Features
* **Core `IdentityServer`:** Full JWT-based authentication flow (Register, Login, Refresh Tokens).
* **Resource Servers:** `ItemServer` and `AuctionServer` with complete, secured CRUD endpoint skeletons.
* **Containerization:** Full Docker Compose setup for a multi-container local environment, including PostgreSQL and RabbitMQ dependencies.
* **Architecture:**
    * Established Database-per-Service pattern with isolated data for each service.
    * Stateless JWT validation filter implemented in resource servers.
    * Centralized HTTP client library (`service-clients`) for inter-service communication.
    * Global exception handling and custom exceptions for clean error responses.

### 🚧 To-Do / Next Steps
* Implement business logic for all `// TODO:` sections in the service layers.
* Implement RabbitMQ event producers (`ItemServer`, `AuctionServer`) and consumers (`IdentityServer`) to create `ResourceUserRelation` records.
* Implement Tier 1 (local ownership) and Tier 2 (JWT role-based) authorization checks using `@PreAuthorize`.
* Build the Go-based `BiddingEngine` with WebSocket support for real-time bidding.
* (Future) Build the Erlang/Elixir-based `ChatService` for real-time negotiations.

---

## Technical Architecture
This project is built using a polyglot microservices architecture, leveraging the best technology for each specific domain.

### Microservices
* **IdentityServer (Java/Spring Boot):** Manages users, roles, permissions, and JWT generation. The central authority for authentication and authorization.
* **ItemServer (Java/Spring Boot):** Manages the lifecycle of items (CRUD, marketplace discovery, claiming by auctioneers).
* **AuctionServer (Java/Spring Boot):** Manages the lifecycle of auctions (scheduling, starting, ending).
* **BiddingEngine (Go/Gin):** (To be built) A high-performance, high-concurrency service to handle real-time bidding via WebSockets.
* **FeedService (Java/Spring Boot):** (To be built) A service to create discovery feeds for users.
* **ChatService (Erlang/Elixir):** (To be built) A massively concurrent, fault-tolerant service for real-time chat.

### Key Technologies & Patterns
* **Backend:** Java 21, Spring Boot 3, Go
* **Database:** PostgreSQL
* **Messaging:** RabbitMQ for asynchronous, event-driven communication.
* **Containerization:** Docker & Docker Compose
* **Security:** JWT-based stateless authentication, resource-based authorization.
* **Architecture:** Microservices, Database per Service, Event-Driven Design, Shared Client Library.

---

## 🚀 Getting Started

### Prerequisites
* Java JDK 21
* Docker Desktop

### Running the Application
The entire distributed system (all Java services, PostgreSQL, and RabbitMQ) can be started with a single command from the project root directory.

1.  **Build and Run the Containers:**
    ```bash
    docker-compose up --build
    ```
    The services will be available at the following ports on your local machine:
    * **IdentityServer:** `http://localhost:8080`
    * **AuctionServer:** `http://localhost:8081`
    * **ItemServer:** `http://localhost:8082`

2.  **Stopping the Application:**
    ```bash
    docker-compose down
    ```
    To perform a "hard reset" and delete the database volumes, use `docker-compose down -v`.

---

## 💼 Resume Value
This project demonstrates a deep understanding of modern backend engineering principles and patterns required for building scalable, distributed systems.

* **System Design:** Clear separation of concerns into autonomous microservices, utilizing the Database per Service pattern to ensure loose coupling.
* **Polyglot Architecture:** Strategic selection of technologies (Java for robust business logic, Go for high-concurrency real-time systems) for the right problem domain.
* **Enterprise Patterns:**
    * Robust, centralized JWT-based authentication and authorization.
    * Event-driven communication via RabbitMQ for asynchronous processing.
    * A custom shared client library (`service-clients`) for clean, maintainable inter-service communication.
* **Production-Ready Practices:**
    * Full containerization with Docker and Docker Compose for consistent environments.
    * Structured logging and global exception handling.
    * Configuration management using Spring Profiles for different environments (local vs. docker).

This project goes beyond simple CRUD applications to showcase the design, implementation, and debugging of a complex, real-world distributed system.
