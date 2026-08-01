# 🚀Distributed API Rate Limiter(Redis)

FlowGuard is a distributed API Rate Limiting system built using Spring Boot and Redis. It supports multiple rate-limiting algorithms, centralized request tracking, API key management, and load balancing across multiple application instances using Nginx.

---

# Features

- Fixed Window Rate Limiting
- Sliding Window Rate Limiting
- Token Bucket Algorithm
- Leaky Bucket Algorithm
- API Key Generation & Management
- User Dashboard
- Multiple User Plans (Free & Premium)
- Redis-based Centralized Request Tracking
- PostgreSQL Persistent Storage
- Dockerized Deployment
- Nginx Load Balancing
- Real-time Request Monitoring

---

# Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Redis
- PostgreSQL
- Docker
- Docker Compose
- Nginx
- Maven

---

# Architecture

Client

↓

Nginx Load Balancer

↓

Spring Boot Instance 1

Spring Boot Instance 2

Spring Boot Instance 3

↓

Redis

↓

PostgreSQL

---

# Rate Limiting Algorithms

| Algorithm | Description |
|------------|-------------|
| Fixed Window | Fixed time interval request counting |
| Sliding Window | Smooth request limiting using timestamps |
| Token Bucket | Tokens are consumed for every request |
| Leaky Bucket | Requests are processed at a constant rate |

---

# Dashboard

![Dashboard](screenshots/dashboard.png)

---

# Create User

![Create User](screenshots/create-user.png)

---

# Test Rate Limiter

![Rate Limiter](screenshots/rate-limiter-test.png)

---

# Successful Requests

![Success](screenshots/success-requests.png)

---

# Rate Limit Exceeded

![Exceeded](screenshots/rate-limit-exceeded.png)

---

# Recent Requests

![Recent Requests](screenshots/recent-requests.png)

---

# Docker Deployment

![Docker](screenshots/docker-containers.png)

---

# Running the Project

## Clone Repository

```bash
git clone <your-github-link>
```

## Open Project

```bash
cd FlowGuard
```

## Start using Docker

```bash
docker compose up --build
```

Open

```
http://localhost/dashboard
```

---

# Project Structure

```
FlowGuard
│
├── src
├── screenshots
├── Dockerfile
├── docker-compose.yml
├── nginx.conf
├── pom.xml
└── README.md
```

---

# Future Improvements

- JWT Authentication
- Role-Based Access Control
- API Analytics Dashboard
- Request History Export
- Prometheus & Grafana Monitoring
- Kubernetes Deployment

---

# Author

**Hitha M**

Information Science & Engineering

RV Institute of Technology and Management