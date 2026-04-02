# Quickstart: Java CRUD Application

## Prerequisites
- Java 21
- Maven 3.9+
- Docker and Docker Compose

## Local Development (Native)
1. Clone the repository.
2. Ensure a PostgreSQL instance is running (or use Docker, see below).
3. Configure `src/main/resources/application.yml` with your database credentials.
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Local Development (Docker Compose)
To start the application and PostgreSQL together:
```bash
docker-compose up --build
```
The application will be available at `http://localhost:8080`.

## API Documentation
Once running, you can explore the API using Swagger UI at:
`http://localhost:8080/swagger-ui.html`

## Running Tests
To run all tests:
```bash
mvn test
```
To run only integration tests (may require Docker/Testcontainers):
```bash
mvn verify -Pintegration-test
```

## CI/CD
GitHub Actions are configured to build and test every PR.
Workflows are located in `.github/workflows/ci.yml`.
