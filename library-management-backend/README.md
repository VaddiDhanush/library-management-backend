# Library Management System (Java Spring Boot)

A clean, production-ready Spring Boot REST API for a **Library Management System**, using:
- Spring Boot 3
- Spring Web (REST)
- Spring Data JPA (Hibernate)
- Bean Validation (Jakarta)
- PostgreSQL
- Lombok

## Requirements
- Java 17+
- Maven 3.9+
- PostgreSQL 13+

## Quick Start

1. Create a PostgreSQL database and user:
   ```sql
   CREATE DATABASE library_db;
   CREATE USER library_user WITH ENCRYPTED PASSWORD 'library_pass';
   GRANT ALL PRIVILEGES ON DATABASE library_db TO library_user;
   ```

2. Set environment variables (recommended) or edit `application.yml`:
   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/library_db
   export DB_USERNAME=library_user
   export DB_PASSWORD=library_pass
   ```

3. Run the app:
   ```bash
   mvn spring-boot:run
   ```

4. API base path: `http://localhost:8080/api`
   - Swagger/OpenAPI: `http://localhost:8080/swagger-ui/index.html`

## Entities & Endpoints

- **Book**
  - `POST /api/books`
  - `GET /api/books` (supports pagination, sorting, keyword search by title/author/isbn)
  - `GET /api/books/{id}`
  - `PUT /api/books/{id}`
  - `DELETE /api/books/{id}`

- **Member**
  - `POST /api/members`
  - `GET /api/members` (pagination & sorting)
  - `GET /api/members/{id}`
  - `PUT /api/members/{id}`
  - `DELETE /api/members/{id}`

- **Loan**
  - `POST /api/loans/issue?memberId=...&bookId=...&days=14`
  - `POST /api/loans/{loanId}/return`
  - `GET /api/loans` (pagination & sorting)

## Sample Data
On first run (or when empty), `data.sql` seeds a few books and members.

## Build
```bash
mvn clean package
java -jar target/library-0.0.1-SNAPSHOT.jar
```

## Notes
- By default, Hibernate will update the schema automatically (`ddl-auto: update`). For production, use migrations (Flyway/Liquibase).
- Update `application.yml` to match your environment.