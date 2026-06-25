# University SMS

Final project for Spring Boot 3+, Spring Data JPA, PostgreSQL, and REST API.

## Features

- Student, Teacher, Course, Enrollment entities
- CRUD operations for all entities
- Enrollment management with grades and payment status
- Filtering by student status, year, teacher, credits
- Search students by name/email
- GPA reports by course and semester
- OpenAPI / Swagger documentation
- Global exception handling with `@ControllerAdvice`
- DTO-based API layer

## Setup

1. Install Java 21.
2. Install PostgreSQL and create database `universitydb`.
3. Configure `src/main/resources/application.properties` with your DB credentials.
4. Build and run:

```bash
mvn spring-boot:run
```

5. Open Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Tests

Run tests with:

```bash
mvn test
```
