# Evenly Backend

Spring Boot + MySQL backend for Evenly.

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8+ (database `evenly`)

## Configure
Create a database and set environment variables (or edit `src/main/resources/application.properties`):

- `DB_URL` (default `jdbc:mysql://localhost:3306/evenly`)
- `DB_USERNAME` (default `root`)
- `DB_PASSWORD` (default `password`)
- `ALLOWED_ORIGIN` (default `http://localhost:5173`)

## Run
```bash
mvn spring-boot:run
```

## API
- POST `/api/auth/signup` { name, email, password }
- POST `/api/auth/login` { email, password }
- POST `/api/expenses` { description, amount, userId }
- GET `/api/expenses/by-user/{userId}`

CORS is enabled for the frontend origin.
