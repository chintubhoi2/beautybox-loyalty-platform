# BeautyBox Loyalty Migration Platform

An enterprise-style Spring Boot backend that models a beauty-subscription company migrating from an in-house loyalty system to a third-party loyalty provider.

## Goals

- Maintain an auditable, immutable points ledger
- Process loyalty activity through Kafka events
- Prevent duplicate point awards through idempotent consumers
- Use Redis for caching, distributed locks, and rate limiting
- Support safe migration, reconciliation, retries, and cutover workflows
- Provide operational metrics, structured logs, and health monitoring

## Technology Stack

- Java 21
- Spring Boot 4
- PostgreSQL
- Redis
- Apache Kafka in KRaft mode
- Flyway
- Prometheus
- Docker Compose
- JUnit and AssertJ

## Local Infrastructure

| Service | Local port |
|---|---:|
| Spring Boot API | 8080 |
| PostgreSQL | 5432 |
| Redis | 6379 |
| Kafka | 9092 |
| Kafka UI | 8081 |
| Prometheus | 9090 |

## Run Locally

Start local infrastructure:

```bash
docker compose up -d