# Day 3 – Global Error Handlers

## Overview
A Spring Boot REST API demonstrating centralized exception handling using `@RestControllerAdvice`, custom exceptions, and SLF4J logging.

## Technologies Used
- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC
- Spring Boot Validation
- SLF4J / Logback
- JUnit 6
- MockMvc

## Features
- Global exception handling.
- Custom `ResourceNotFoundException`.
- Standardized error responses.
- HTTP 404 and 500 error handling.
- SLF4J error logging.
- Automated tests using JUnit and MockMvc.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/resources/1` | Successful response |
| GET | `/api/resources/10` | Custom 404 error |
| GET | `/api/resources/error` | Test 500 error |

## Automated Tests
Three test cases:
1. Not found error.
2. Internal server error.
3. Successful request.

## Run the Project
```bash
mvn spring-boot:run
```

## Run Tests
```bash
mvn test
```

## Author
Sujay Vignesh Ravi