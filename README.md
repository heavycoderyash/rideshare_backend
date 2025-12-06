# 🚕 RideShare Backend (Spring Boot + MongoDB)

This project is a simple Ride Sharing backend application built using **Spring Boot**, **MongoDB**, and **JWT Authentication** as part of an in-class mini project.

---

## 🔧 Tech Stack

- **Java** - Programming language
- **Spring Boot** - Application framework
- **Spring Security** - Authentication & Authorization
- **MongoDB** - NoSQL database
- **JWT** - Token-based authentication
- **Maven** - Build & dependency management

---

## 📁 Project Structure

```
src/main/java/com/yash/uber
├── config           → Security & JWT configuration
├── controller       → REST Controllers
├── dto              → Request/Response DTOs
├── exception        → Global exception handling
├── model            → MongoDB entities
├── repository       → Mongo repositories
├── service          → Business logic
└── util             → Utility classes (JWT)
```

---

## 👥 User Roles

- **ROLE_USER** → Passenger (creates rides)
- **ROLE_DRIVER** → Driver (accepts rides)

---

## 🔐 Authentication

JWT based authentication is used.

- Login returns a **JWT token**
- Every protected request must include:

```
Authorization: Bearer <jwt_token>
```

---

## 📌 API Endpoints

### ✅ Public APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register user or driver |
| POST | `/api/auth/login` | Login and receive JWT |

### 👤 User APIs (ROLE_USER)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/rides` | Create a ride |
| GET | `/api/v1/user/rides` | View own rides |
| POST | `/api/v1/rides/{id}/complete` | Complete a ride |

### 🚗 Driver APIs (ROLE_DRIVER)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/driver/rides/requests` | View pending rides |
| POST | `/api/v1/driver/rides/{id}/accept` | Accept ride |
| POST | `/api/v1/rides/{id}/complete` | Complete ride |

---

## ⚙️ Application Configuration

Configured in `application.yaml`:

- **Server Port:** `8081`
- **MongoDB Database:** `uber_db`
- **JWT Secret & Expiration:** Configured in environment/properties

### Sample `application.yaml`

```yaml
server:
  port: 8081

spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/uber_db

jwt:
  secret: your-secret-key-here
  expiration: 86400000  
```

---

## ✅ Features Implemented

- ✔️ User & Driver registration
- ✔️ JWT based login
- ✔️ Role based authorization (USER/DRIVER)
- ✔️ Ride creation & acceptance flow
- ✔️ Global exception handling
- ✔️ Input validation
- ✔️ RESTful API design
- ✔️ MongoDB integration

---

## 🔄 Ride Flow

1. **User** creates a ride (PENDING status)
2. **Driver** views pending rides
3. **Driver** accepts a ride (status → ACCEPTED)
4. **Driver/User** completes the ride (status → COMPLETED)

---

## 🛡️ Security

- Passwords are encrypted using BCrypt
- JWT tokens expire after 24 hours (configurable)
- Role-based access control (RBAC) using Spring Security
- Protected endpoints require valid JWT token

---

## 👨‍💻 Author

**Yash**
