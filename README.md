🏦 Digital Banking System

A scalable, microservices-based digital banking application built using Java, Spring Boot, Spring Cloud, Apache Kafka, Redis, MySQL, and Docker.

The application simulates real-world banking operations such as account management, fund transfers, payment processing, fraud detection, and transaction notifications using a distributed microservices architecture.

The system focuses on secure transaction processing, service communication, fault tolerance, and consistency across distributed services.

---

🚀 Key Features

- Account Management: Create and manage customer bank accounts.
- Fund Transfers: Transfer money between accounts with transaction validation.
- Microservices Architecture: Independent services for account, transaction, payment, fraud, and notification management.
- Distributed Transactions: Implements the Saga Pattern to coordinate transactions across multiple services.
- Event-Driven Communication: Uses Apache Kafka for asynchronous communication between microservices.
- Fraud Detection: Identifies suspicious transactions using configurable fraud detection rules.
- Rate Limiting: Uses Redis to control API request rates and prevent excessive requests.
- API Gateway: Centralized entry point for routing client requests to backend services.
- Payment Integration: Integrates Razorpay for payment processing.
- Notifications: Sends transaction-related notifications using event-driven communication.
- Service Health Monitoring: Uses Spring Boot Actuator to monitor application health.

---

🏗️ System Architecture

The application follows a microservices architecture in which each service handles a specific banking responsibility.

Architecture Overview

                  Client / Postman
                         |
                         v
                  API Gateway
                    :8080
                         |
        +----------------+----------------+
        |                |                |
        v                v                v
  Account Service  Transaction Service  Payment Service
      :8081             :8082              :8083
        |                |                  |
        v                v                  v
     MySQL            MySQL               Razorpay
        |                |
        |                v
        |           Apache Kafka
        |                |
        |        +-------+--------+
        |        |                |
        |        v                v
        |   Fraud Service   Notification Service
        |      :8084             :8085
        |
        +-------- Redis
              (Rate Limiting)

Microservices

Service| Port| Responsibility
API Gateway| 8080| Request routing and rate limiting
Account Service| 8081| Account management
Transaction Service| 8082| Fund transfers and transaction management
Payment Service| 8083| Payment processing
Fraud Service| 8084| Fraud detection
Notification Service| 8085| Event-driven notifications

---

🛠️ Technology Stack

Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Cloud Gateway
- Spring Cloud OpenFeign
- Spring Boot Actuator

Database

- MySQL
- Spring Data JPA / Hibernate

Messaging & Caching

- Apache Kafka
- Redis
- Zookeeper

Architecture & Design Patterns

- Microservices Architecture
- Saga Design Pattern
- Event-Driven Architecture
- API Gateway Pattern
- RESTful APIs

DevOps & Tools

- Docker
- Docker Compose
- Maven
- IntelliJ IDEA
- Postman
- Git & GitHub

---

🔄 Fund Transfer Workflow

The fund transfer process is designed to coordinate operations across distributed banking services.

1. The client sends a fund transfer request through the API Gateway.
2. The API Gateway routes the request to the Transaction Service.
3. The Transaction Service validates the transfer request.
4. The Saga workflow coordinates the account debit and credit operations.
5. Kafka publishes transaction-related events.
6. The Fraud Service evaluates suspicious transaction activity.
7. The Notification Service consumes relevant events and processes notifications.
8. The transaction status is updated based on the workflow outcome.

Saga Pattern

The Saga Pattern helps coordinate distributed transactions across multiple microservices.

Instead of relying on a single database transaction, each service performs its own operation. If a later operation fails, a compensating transaction can be executed to reverse an earlier operation.

This helps maintain consistency across distributed banking operations.

---

📂 Project Structure

banking-system/
│
├── api-gateway/
│
├── account-service/
│
├── transaction-service/
│
├── payment-service/
│
├── fraud-service/
│
├── notification-service/
│
├── docker-compose.yml
│
└── README.md

---

⚙️ Prerequisites

Make sure the following tools are installed:

- Java 17 or later
- Maven 3.6+
- MySQL 8+
- Docker Desktop
- Git
- Postman (for API testing)

---

🏃 Getting Started

1. Clone the Repository

git clone https://github.com/NagamallishwaraReddy/Banking-systems.git

cd Banking-systems

2. Start Infrastructure Services

Start Redis, Kafka, and Zookeeper using Docker Compose.

docker compose up -d

Check running containers:

docker ps

3. Configure MySQL

Create the required databases:

CREATE DATABASE account_db;
CREATE DATABASE transaction_db;
CREATE DATABASE payment_db;

Configure the database credentials in the respective service application configuration files.

4. Configure Application Properties

Update the "application.properties" or "application.yml" files with your local database credentials and infrastructure connection details.

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/account_db
spring.datasource.username=your_username
spring.datasource.password=your_password

Configure Kafka and Redis connection properties as required.

5. Run the Microservices

Start the services individually using IntelliJ IDEA or Maven.

mvn spring-boot:run

Start the infrastructure services first, followed by the backend microservices and API Gateway.

6. Verify Application Health

curl http://localhost:8080/actuator/health

Expected response:

{
  "status": "UP"
}

---

🔌 API Endpoints

The API Gateway acts as the single entry point for client requests.

Base URL:

http://localhost:8080

Account Service

/api/v1/accounts/**

Responsible for account creation, account management, and balance operations.

Transaction Service

Fund Transfer

POST /api/v1/transactions/transfer

Example request (adjust the JSON fields to match your DTO):

{
  "fromAccount": "1234567890",
  "toAccount": "0987654321",
  "amount": 1000
}

Payment Service

/api/v1/payments/**

Responsible for payment processing and Razorpay integration.

Refer to the individual service controllers for the complete request and response specifications.

---

🔐 Security and Reliability

The application incorporates backend engineering practices such as:

- Centralized API routing through Spring Cloud Gateway.
- Redis-based API rate limiting.
- Transaction coordination using the Saga Pattern.
- Asynchronous event processing using Kafka.
- Fraud detection through configurable business rules.
- Health monitoring through Spring Boot Actuator.

---

🎯 Learning Outcomes

Through this project, I explored and implemented:

- Designing and developing Spring Boot microservices.
- Building REST APIs using Java.
- Inter-service communication using OpenFeign.
- Implementing asynchronous communication with Apache Kafka.
- Understanding distributed transaction management using the Saga Pattern.
- Integrating Redis for API rate limiting.
- Containerizing infrastructure using Docker.
- Designing backend systems inspired by real-world digital banking applications.

---

👨‍💻 Author

Yerva Nagamallishwara Reddy

- GitHub: "NagamallishwaraReddy" (https://github.com/NagamallishwaraReddy)
- Project Repository: "Banking Systems" (https://github.com/NagamallishwaraReddy/Banking-systems)

---

⭐ If you find this project interesting, consider giving the repository a star!
