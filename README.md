# Travel Booking

Hotel booking service built with Spring Boot.

## Tech stack

- Java 21
- Spring Boot 4 (Spring Web MVC, Actuator)
- PostgreSQL 18
- Docker Compose
- Maven
- Flyway (database migrations)
- Spring Data JPA (Hibernate)

## Getting started

Requirements: JDK 21+, Docker.

Start the database:

```bash
docker compose up -d
```

Run the application:

```bash
./mvnw spring-boot:run
```

To see SQL queries and debug logs, run with the `dev` profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

The application starts on `http://localhost:8080`.

- Health check: `http://localhost:8080/actuator/health`
- Database UI (Adminer): `http://localhost:8081` — server `postgres`, user/password `travel`

## API

| Method | Endpoint           | Description                                                                                                                                                              |
|--------|--------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| GET    | `/api/hotels`      | List hotels (paginated). Filters: `?city=`, `?country=US\|AU`, `?region=`, `?minStars=`. Paging: `?page=`, `?size=` (max 100), `?sort=name\|city\|country\|stars[,desc]` |
| GET    | `/api/hotels/{id}` | Get a hotel by id                                                                                                                                                        |
| POST   | `/api/hotels`      | Create a hotel                                                                                                                                                           |
| PUT    | `/api/hotels/{id}` | Replace a hotel (all fields required)                                                                                                                                    |
| PATCH  | `/api/hotels/{id}` | Update selected hotel fields                                                                                                                                             |
| DELETE | `/api/hotels/{id}` | Delete a hotel                                                                                                                                                           |

List endpoints return a page:

```json
{
    "content": [
        {
            "id": 1,
            "name": "Ocean Drive Suites",
            "country": "US",
            "region": "Florida",
            "city": "Miami",
            "stars": 5
        }
    ],
    "page": {
        "size": 20,
        "number": 0,
        "totalElements": 16,
        "totalPages": 1
    }
}
```

## Roadmap

- [x] Project setup
- [x] Hotel catalog REST API
- [x] PostgreSQL, Spring Data JPA, Flyway
- [ ] Validation, error handling, OpenAPI
- [ ] Tests (JUnit 5, Mockito, Testcontainers) and CI
- [ ] Bookings with concurrency control
- [ ] Security (Spring Security, Keycloak)
- [ ] Caching with Redis
- [ ] Microservices with Kafka (Saga pattern)
- [ ] Observability (Prometheus, Grafana)
- [ ] Docker images and CD (GitHub Container Registry)
- [ ] Kubernetes deployment (optional)
