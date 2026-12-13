# Travel Booking

Hotel booking service built with Spring Boot.

## Tech stack

- Java 21
- Spring Boot 4 (Spring Web MVC)
- Maven

## Getting started

Requirements: JDK 21+.

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

## API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/hotels` | List all hotels. Optional filters: `?city=`, `?minStars=` |
| GET | `/api/hotels/{id}` | Get a hotel by id |
| POST | `/api/hotels` | Create a hotel |


## Roadmap

- [x] Project setup
- [x] Hotel catalog REST API
- [ ] PostgreSQL, Spring Data JPA, Flyway
- [ ] Validation, error handling, OpenAPI
- [ ] Tests (JUnit 5, Mockito, Testcontainers) and CI
- [ ] Bookings with concurrency control
- [ ] Security (Spring Security, Keycloak)
- [ ] Caching with Redis
- [ ] Microservices with Kafka (Saga pattern)
- [ ] Observability (Prometheus, Grafana)
