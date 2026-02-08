# Budget Buddy API

Spring Boot backend for Budget Buddy application with PostgreSQL and Liquibase.

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL 13+

## Setup

### 1. Create Database

```bash
psql -U postgres
CREATE DATABASE budget_buddy;
\q
```

### 2. Configure Database Connection

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/budget_buddy
    username: postgres
    password: your_password
```

### 3. Build Project

```bash
mvn clean install
```

### 4. Run Application

```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080/api`

## API Endpoints

### Transactions

- `GET /api/transactions` - Get all transactions
- `GET /api/transactions/{id}` - Get transaction by ID
- `GET /api/transactions/by-date-range?startDate=2026-02-01&endDate=2026-02-28` - Get by date range
- `GET /api/transactions/by-type/{type}` - Get by type (income/expense)
- `GET /api/transactions/by-category/{category}` - Get by category
- `POST /api/transactions` - Create transaction
- `PUT /api/transactions/{id}` - Update transaction
- `DELETE /api/transactions/{id}` - Delete transaction

### Amex Debts

- `GET /api/amex-debts` - Get all debts
- `GET /api/amex-debts/{id}` - Get debt by ID
- `GET /api/amex-debts/unpaid` - Get unpaid debts
- `GET /api/amex-debts/paid` - Get paid debts
- `GET /api/amex-debts/by-due-date?startDate=2026-02-01&endDate=2026-02-28` - Get by date range
- `POST /api/amex-debts` - Create debt
- `PUT /api/amex-debts/{id}` - Update debt
- `DELETE /api/amex-debts/{id}` - Delete debt

## Database Migrations

Liquibase automatically runs migrations on startup. Migration files are located in:
`src/main/resources/db/changelog/`

## Technologies

- Spring Boot 3.2.2
- Spring Data JPA
- Liquibase
- PostgreSQL
- Lombok
- Maven
