# Calculator Backend

A simple REST API built with Spring Boot that performs basic arithmetic operations, with centralized exception handling.

## Tech Stack
- Java 
- Spring Boot 
- Maven

## Features
- Add, subtract, multiply and divide two numbers via GET endpoints
- Layered structure: Controller -> Service
- Global exception handling with `@RestControllerAdvice` (division by zero returns `400 Bad Request`)

## API Endpoints

| Endpoint | Params | Example |
|----------|--------|---------|
| `GET /add` | `a`, `b` | `/add?a=5&b=3` -> `5.0 + 3.0 = 8.0` |
| `GET /subtract` | `a`, `b` | `/subtract?a=5&b=3` |
| `GET /multiply` | `a`, `b` | `/multiply?a=5&b=3` |
| `GET /division` | `a`, `b` | `/division?a=10&b=2` |

### Error case
`GET /division?a=5&b=0` returns status `400` with body:
```
Division by zero is not possible
```

## Project Structure
```
src/main/java/com/example/Calculator
├── Controller/         # REST endpoints
├── Service/            # Business logic
├── ExceptionHandler/   # Global exception handling
└── CalculatorApplication.java
```

## How to Run
```bash
git clone https://github.com/AkshatSri23/CalculatorBackend.git
cd CalculatorBackend
./mvnw spring-boot:run
```
App runs on `http://localhost:8080`.

## What I Learned
- Building REST endpoints with `@RestController` and `@GetMapping`
- Using `@RequestParam` for query parameters
- Handling exceptions globally with `@ExceptionHandler`
