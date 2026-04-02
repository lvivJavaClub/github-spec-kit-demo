# github-spec-kit-demo

Java 21 CRUD Application with Spring Boot 3.4, PostgreSQL 16, Docker Compose, and GitHub Actions.

## Features

- RESTful CRUD for **Users** and **Groups**.
- Many-to-Many relationship between Users and Groups.
- Automatic database schema management via JPA.
- Containerized development environment with Docker Compose.
- Automated CI/CD via GitHub Actions.
- Interactive API documentation with Swagger UI.

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- Docker and Docker Compose

### Local Development (Native)

1. Start the PostgreSQL database:
   ```bash
   docker-compose up -d postgres
   ```
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

### Local Development (Docker)

1. Build and start the entire stack:
   ```bash
   docker-compose up --build
   ```

### API Documentation

Once the application is running, access the Swagger UI at:
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### Testing

Run the tests using Maven:
```bash
mvn test
```
