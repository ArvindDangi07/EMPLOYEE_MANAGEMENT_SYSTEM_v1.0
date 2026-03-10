# Employee Management System (EMS) – Microservices Architecture

An enterprise-style **Employee Management System** built using a **Spring Boot microservices architecture**.  
This project demonstrates modern backend design patterns such as **API Gateway routing, Service Discovery, JWT-based authentication, Distributed Tracing, and Circuit Breaker fault tolerance** used in real-world distributed systems.

---

## Overview

The system is designed using independently deployable microservices communicating through a centralized **API Gateway**.  
All services register with a **Service Discovery server**, allowing dynamic routing and scalability.

The architecture emphasizes **security, observability, and resilience**, making it similar to production-grade backend systems.

---

## Architecture


Client Applications
│
▼
API Gateway
│
▼
Service Discovery (Eureka)
│
▼
Microservices
├── Auth Service
├── Employee Service
├── Department Service
├── Organization Service
├── Attendance Service
└── Payroll Service
│
▼
Database Layer


Observability and fault tolerance components:

- Distributed tracing using :contentReference[oaicite:1]{index=1}
- Circuit breaker implementation using :contentReference[oaicite:2]{index=2}

---

## Tech Stack

### Backend Framework
- :contentReference[oaicite:3]{index=3}

### Microservices Infrastructure
- :contentReference[oaicite:4]{index=4}
- :contentReference[oaicite:5]{index=5}

### Security
- :contentReference[oaicite:6]{index=6}
- JWT Authentication

### Observability
- :contentReference[oaicite:7]{index=7}

### Fault Tolerance
- :contentReference[oaicite:8]{index=8}

### Database
- MySQL

### Build Tool
- Maven

---

## Microservices

### Auth Service
Responsible for authentication and authorization.

Features
- User registration
- Secure login
- JWT token generation
- Role-based authorization

---

### Employee Service
Manages employee-related operations.

Features
- Create employee
- Update employee details
- Delete employee
- Retrieve employee information

---

### Department Service
Handles department management.

Features
- Create department
- Update department
- Delete department
- List departments

---

### Organization Service
Manages organization-level information.

Features
- Organization creation
- Organization management

---

### Attendance Service
Handles attendance and leave management.

Features
- Attendance tracking
- Leave management
- Holiday management
- Leave type management

---

### Payroll Service
Responsible for payroll processing.

Features
- Salary management
- Payroll generation
- Payslip generation

---

### API Gateway
Acts as the **single entry point** for all client requests.

Features
- Request routing to microservices
- Security filter chain
- Circuit breaker integration
- Load-balanced service calls

---

### Eureka Server
Service discovery server where all microservices register themselves and discover other services dynamically.

---

## Observability

Distributed tracing implemented using Zipkin to track request flow across services.

Example request flow:


API Gateway → Attendance Service → Database


This helps in debugging latency issues and monitoring microservice communication.

---

## Fault Tolerance

The system implements the **Circuit Breaker pattern** using Resilience4j to prevent cascading failures when a service becomes unavailable.

Fallback mechanisms ensure system stability even when certain services are down.

---

## Project Structure


employee-management-system

api-gateway
auth-service
attendance-service
department-service
employee-service
organization-service
payroll-service
eureka-server


---

## How to Run the Project

Start the services in the following order:

1. Eureka Server
2. API Gateway
3. Auth Service
4. Other Microservices

Access APIs through the API Gateway.

Example:


http://localhost:9090/employee/
**


---

## Version

**EMS v1.0**

---

## Future Enhancements

- OAuth2 Google Login
- Centralized Configuration
- Monitoring dashboards
- Docker containerization
- Kubernetes deployment

---

## Author
<img width="1920" height="1080" alt="Screenshot (251)" src="https://github.com/user-attachments/assets/dc85f1ab-717d-40fe-a71f-fef8faab5979" />
<img width="1920" height="1080" alt="Screenshot (255)" src="https://github.com/user-attachments/assets/cb6bba80-db29-4d5f-8be6-06580acbaeb6" />
<img width="1920" height="1080" alt="Screenshot (256)" src="https://github.com/user-attachments/assets/fea60f0a-5a2a-43a7-ba33-e8d29564a3e7" />
<img width="1920" height="1080" alt="Screenshot (260)" src="https://github.com/user-attachments/assets/6ec988df-010e-4a44-9f5f-dab5c63d93dc" />
<img width="1920" height="1080" alt="Screenshot (262)" src="https://github.com/user-attachments/assets/ba850d88-7583-4872-9ccc-11477f1f3d0a" />
<img width="1920" height="1080" alt="Screenshot (263)" src="https://github.com/user-attachments/assets/fdc19ae3-5e9f-48f3-8269-0a2568bb08df" />

Developed by **[Arvind Kumar]**
