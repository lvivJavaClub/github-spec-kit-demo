# Tasks: Java CRUD Application with Docker and CI/CD

**Input**: Design documents from `/specs/003-java-crud-app/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [X] T001 Create Maven project structure (src/main/java, src/main/resources, src/test/java)
- [X] T002 [P] Configure `pom.xml` with Spring Boot 3.4, Java 21, and dependencies (JPA, Web, Postgres, Validation)
- [X] T003 [P] Setup `application.yml` with PostgreSQL configuration and JPA settings

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure and database setup

- [X] T004 Setup Docker Compose for local PostgreSQL 16 development
- [X] T005 Create database schema for User and Group entities with many-to-many join table (`user_groups`)
- [X] T006 Configure global error handling and REST response formatting

---

## Phase 3: User Story 1 - Core User and Group CRUD (Priority: P1) 🎯 MVP

**Goal**: Implement RESTful CRUD operations for User and Group entities

**Independent Test**: Use Swagger UI or Postman to perform CRUD operations on `/api/users` and `/api/groups`

### Implementation for User Story 1

- [X] T007 [P] [US1] Create `User` and `Group` entities in `com.javaclub.crud.models` with Many-to-Many relationship
- [X] T008 [P] [US1] Create `UserRepository` and `GroupRepository` interfaces using Spring Data JPA
- [X] T009 [US1] Implement `UserService` and `GroupService` for business logic and entity mapping
- [X] T010 [US1] Implement `UserController` and `GroupController` with REST endpoints per contracts
- [X] T011 [US1] Add data validation using Hibernate Validator for User and Group attributes
- [X] T012 [US1] Implement many-to-many relationship management (assign user to group)

---

## Phase 4: User Story 2 - Local Deployment with Docker Compose (Priority: P2)

**Goal**: Containerize the application for local execution

**Independent Test**: Run `docker-compose up` and access the application API

### Implementation for User Story 2

- [X] T013 Create `Dockerfile` for the Spring Boot application (Multi-stage build)
- [X] T014 Update `docker-compose.yml` to include the `app` service and link it to the `db` service
- [X] T015 Verify health check configuration for the application container

---

## Phase 5: User Story 3 - Automated CI/CD with GitHub Actions (Priority: P3)

**Goal**: Setup automated build and test pipeline

**Independent Test**: Push a change to a branch and verify the GitHub Actions workflow passes

### Implementation for User Story 3

- [X] T016 Create GitHub Actions workflow file `.github/workflows/ci.yml`
- [X] T017 Configure workflow to run Maven build and tests on Pull Requests to `main`, `develop`, and `master`
- [X] T018 Configure workflow to run on direct merges to the specified branches

---

## Phase N: Polish & Cross-Cutting Concerns

- [X] T019 Update `README.md` with project setup and execution instructions
- [X] T020 Run `quickstart.md` validation and final sanity checks
