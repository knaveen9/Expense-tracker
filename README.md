# Expense Tracker API

Simple Java 17 + Spring Boot REST API to manage expenses.
Includes JPA, H2 in-memory DB, basic search APIs, and unit tests.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- JUnit 5, Mockito

## Getting Started

### Prerequisites

- JDK 17+
- Maven 3+

### Run Locally

```bash
mvn clean install
mvn spring-boot:run
```

The app will start on `http://localhost:8080`.

```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Starbucks coffee",
    "amount": 5.75,
    "category": "FOOD",
    "expenseDate": "2025-10-05"
  }'
```


