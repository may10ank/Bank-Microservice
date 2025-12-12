# Bank Microservices — Spring Boot Banking Application

Bank Microservices is a complete Spring Boot–based application for an Bank System.  
It is made using the microservices architecture which consists of five core services accounts,loans,cards,payment and notification.

---

## About
Developed a complete Banking Application using Microservices Architecture, consisting of five independent services: Account, Loan, Card, Payment, and Notification, each exposing RESTful APIs for core banking operations.

Designed separate PostgreSQL databases for each microservice to ensure loose coupling and data isolation.

Implemented centralized configuration management using Spring Cloud Config, enabling profile-based configurations for different environments.

Utilized Eureka Server for service discovery and Feign Client for seamless inter-service communication.

Built an API Gateway using Spring Cloud Gateway as the single entry point, implementing Circuit Breaker, Rate Limiter, and Retry patterns for high availability and fault tolerance.

Integrated Keycloak for authentication and authorization, securing both user-facing and inter-service communication using OAuth2 and OpenID Connect.

Implemented Event-Driven Architecture using Kafka + Spring Cloud Stream, enabling asynchronous communication across services.

Developed a Notification Service that consumes Kafka events and sends dynamic email notifications based on event types.

Containerized all microservices using Docker, enabling portable and isolated deployments.Generate Docker images using google jib.

---

## Features

-  **Authentication & Authorization** (JWT-based) Using Keycloak.
-  Customer Management APIs
-  Loans Management APIs
-  Card Management APIs
-  Payment Services APIs
-  Notification Services
-  Global Exception Handling

---
## Tech Stacks
### Development
- **Java 21**
- **Spring Boot 3**
- **Spring Web (REST APIs)**
- **Keycloak**
- **Spring Data JPA**
- **PostgreSQL**
- **Spring Cloud Gateway**
- **Spring Cloud Config**
- **Spring Cloud Stream**
- **OpenFeign**
- **Eureka**
- **Kafka**
- **Docker & Docker Compose**
- **Maven**

### Testing
- **Postman**

## API Postman Test Images

###  Create Account
![Login API](screenshots/Create_account.png)

###  Create Account With Authentication
![Register User](screenshots/account_create_with_auth.png)

### Get All Details For Customer
![Add Product](screenshots/Get_All_Customer_Details.png)

### Bank Transfer
![Get cart For User](screenshots/Bank_transfer.png)

### Card Statement Generation
![User Order](screenshots/Card_statement_generation.png)

### Fetch Loan Details
![Order Payment](screenshots/Fetch_loan_details.png)

### Payment Using Card
![Place Order](screenshots/Payment_using_card.png)



