# Research: Java CRUD Application with Docker and CI/CD

## Decision: Spring Boot 3.4.x & Java 21
Rationale: Java 21 is the latest LTS version, and Spring Boot 3.4.x provides first-class support for it, along with simplified dependency management and robust integration with Docker.
Alternatives considered: Quarkus (rejected due to steeper learning curve for standard CRUD), Jakarta EE (rejected as Spring Boot is more common in modern microservices).

## Decision: PostgreSQL 16 with Spring Data JPA
Rationale: Relational database is required for User-Group relationships. PostgreSQL 16 (Alpine-based Docker image) is chosen for its robustness and small footprint. Spring Data JPA simplifies repository implementation with the PostgreSQL dialect.
Alternatives considered: H2 (only for testing, not local persistence), MySQL (PostgreSQL preferred for advanced features and standard practice).

## Decision: Many-to-Many with Join Table
Rationale: Standard relational modeling for "Users belong to multiple Groups, Groups have multiple Users".
Alternatives considered: JSONB in Postgres (rejected as it complicates standard JPA relationship management for this scope).

## Decision: Docker Compose with Spring Boot 'Profiles'
Rationale: Allows separating local development configuration from CI/CD. Use a `docker-compose.yml` that starts PostgreSQL and the application.
Alternatives considered: Manual `docker run` commands (rejected as it's not "one-command" setup).

## Decision: GitHub Actions for CI
Rationale: Native integration with GitHub. Workflow will include Java setup, Maven caching, and `mvn verify`.
Alternatives considered: Jenkins (external setup required), CircleCI (GitHub Actions is more seamless for this project).

## Best Practices
- **Validation**: Use `jakarta.validation` (Hibernate Validator) for entity and request validation.
- **API Documentation**: Use SpringDoc OpenAPI (Swagger UI) for API exploration (especially since no Auth is present).
- **Database Migrations**: Use Flyway to manage schema changes versioned in `src/main/resources/db/migration`.
- **Testing**: Use `@DataJpaTest` for repositories and `@SpringBootTest` with `Testcontainers` (if environment allows) or profiles for integration tests.
