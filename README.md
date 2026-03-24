# E-Commerce Microservices Platform

## Overview

This project is an implementation of a **microservices-based e-commerce platform** developed for academic purposes. It aims to demonstrate how modern backend systems can be designed using **scalable architectures**, **clean design principles**, and **distributed system practices**.

The platform focuses on the core domain of an online clothing store, supporting product management and order processing while emphasizing architectural quality over feature completeness.

---

## Architectural Approach

The system is designed following the **Microservices Architecture** paradigm, where the application is decomposed into a set of independent services, each responsible for a clearly defined business capability.

This approach enables:

* Independent development and deployment of services
* Improved system scalability
* Fault isolation and resilience
* Better maintainability through separation of concerns

### Services Included

This repository contains the services I contributed to:

* **Product Service** – responsible for managing products and their associated data
* **Order Service** – responsible for handling order lifecycle and validation
* **API Gateway** – acts as the single entry point and request router

---

## Product Service: Hexagonal Architecture

The **Product Service** is implemented using **Hexagonal Architecture (Ports and Adapters)**, which is a deliberate design choice to enforce a strict separation between business logic and external concerns.

### Design Principles

* The **domain layer** contains pure business logic and is independent of frameworks
* **Ports** define contracts for interacting with the application
* **Adapters** provide concrete implementations (e.g., database access, gRPC endpoints)

### Rationale

This architecture ensures that:

* Business logic remains isolated and testable
* Infrastructure changes (database, transport layer) do not affect core logic
* The system remains flexible and easier to evolve over time

---

## Communication Model

The system adopts a **hybrid communication strategy** to balance usability and performance.

* **External communication (Client → API Gateway):** REST over HTTP using JSON
* **Internal communication (Gateway → Services):** gRPC for efficient service-to-service interaction

This combination allows the system to maintain compatibility with standard clients while optimizing internal communication performance.

---

## Data Management

Each service follows the **Database per Service** pattern using **PostgreSQL**.

This ensures:

* Clear data ownership
* Reduced coupling between services
* Independent schema evolution

---

## Security and Authentication

Authentication and authorization are handled **Keycloak**, providing:

* Centralized identity management
* JWT-based authentication
* Secure access control enforced at the API Gateway level

---

## Infrastructure and Deployment

The system is containerized using **Docker** and orchestrated with **Docker Compose**.

This setup provides:

* Reproducible environments
* Simplified local development
* Straightforward deployment process

---

## Technology Stack

### Backend

* Spring Boot
* gRPC
* JPA / Hibernate

### Database

* PostgreSQL

### Authentication

* Keycloak

### Infrastructure

* Docker, Docker Compose

---

## Documentation

This repository represents a subset of a larger system.

For a complete view of the project (including system analysis, diagrams, and additional services), refer to the accompanying [**project report (PDF)**](./full_project_report.pdf).

---

## Educational Objectives

The primary goal of this project is to explore and apply:

* Microservices architecture design
* API Gateway patterns
* Service-to-service communication (gRPC vs REST)
* Hexagonal Architecture (Ports and Adapters)
* Distributed system fundamentals
* Containerization and environment management

---

## Conclusion

This project serves as a practical example of how to design and structure a **modern backend system** using industry-relevant architectural patterns.

The focus on modularity, separation of concerns, and communication efficiency reflects real-world backend engineering practices, making this project a solid educational foundation for building scalable systems.

