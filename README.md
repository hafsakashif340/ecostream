# EcoStream - Green-Energy Logistics Platform 🌱⚡

A production-grade microservices system for EV charging station management, built with Java 21, Spring Boot 3.2, and cloud-native patterns.

## 🎯 Project Overview

EcoStream demonstrates senior-level Java development skills through:

- **Virtual Threads (Project Loom)** - Handle 10,000+ concurrent charging sessions
- **Transactional Outbox Pattern** - Ensure data consistency across services
- **Event-Driven Architecture** - Kafka-based async communication
- **Resilience Patterns** - Circuit breakers, retries, and fallbacks

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        EcoStream Platform                        │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│   ┌──────────────┐    ┌──────────────┐    ┌──────────────┐     │
│   │   Charging   │───▶│   Billing    │───▶│ Notification │     │
│   │   Service    │    │   Service    │    │   Service    │     │
│   └──────────────┘    └──────────────┘    └──────────────┘     │
│          │                   │                   │              │
│          ▼                   ▼                   ▼              │
│   ┌──────────────────────────────────────────────────────┐     │
│   │                    Apache Kafka                       │     │
│   └──────────────────────────────────────────────────────┘     │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

## 📦 Services

| Service | Description | Status |
|---------|-------------|--------|
| **charging-service** | EV charging session management | 🚧 Week 1 |
| **billing-service** | User wallets and invoicing | 📅 Week 4 |
| **notification-service** | Email/Push notifications | 📅 Week 4 |

## 🛠️ Tech Stack

- **Language**: Java 21 (Virtual Threads)
- **Framework**: Spring Boot 3.2.2
- **Database**: PostgreSQL 16
- **Migrations**: Flyway
- **Messaging**: Apache Kafka (Week 3)
- **Resilience**: Resilience4j (Week 2)
- **Testing**: JUnit 5, Testcontainers
- **Containerization**: Docker, Docker Compose

## 🚀 Quick Start

### Prerequisites

- Java 21+
- Docker & Docker Compose
- Maven 3.9+

### Run Locally

```bash
# Start infrastructure
docker-compose up -d

# Run the charging service
cd charging-service
./mvnw spring-boot:run

# The API is available at http://localhost:8080
```

### Run Tests

```bash
cd charging-service
./mvnw test
```

## 📚 API Documentation

### Charging Service

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/sessions/start` | Start a charging session |
| POST | `/api/v1/sessions/{id}/stop` | Stop a charging session |
| GET | `/api/v1/sessions/{id}` | Get session details |
| GET | `/api/v1/sessions/active` | Get user's active session |

## 📅 Development Roadmap

- [x] **Week 1**: Core Foundation (Charging Service)
- [ ] **Week 2**: Virtual Threads & Resilience4j
- [ ] **Week 3**: Kafka & Outbox Pattern
- [ ] **Week 4**: Billing & Notification Services
- [ ] **Week 5**: Observability & Monitoring
- [ ] **Week 6**: Documentation & Polish

## 🧪 Testing Strategy

- **Unit Tests**: Domain logic and services
- **Integration Tests**: Testcontainers for PostgreSQL/Kafka
- **Contract Tests**: API contracts between services

## 📝 License

MIT License - see [LICENSE](LICENSE) for details.

---

Built with ☕ and 💚 for a sustainable future.
