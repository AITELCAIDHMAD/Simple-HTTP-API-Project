# Hello World HTTP API

A simple Java-based HTTP API built with Spring Boot that validates names based on alphabetical rules.

## Overview

This application provides a single REST endpoint that accepts a name parameter and returns a greeting or error based on specific validation rules.

### Endpoint

**GET** `/hello-world?name={name}`

### Business Rules

1. **Valid Input (A-M)**: If the first letter of the name parameter is in the first half of the English alphabet (A–M or a–m):
   - Returns HTTP `200 OK`
   - Response body: `{ "message": "Hello {Name}" }`
   - Name is capitalized (first letter uppercase, rest lowercase)

2. **Invalid Input (N-Z)**: If the first letter is in the second half (N–Z or n–z):
   - Returns HTTP `400 Bad Request`
   - Response body: `{ "error": "Invalid Input" }`

3. **Missing/Empty Name**: If the name parameter is missing, empty, or contains only whitespace:
   - Returns HTTP `400 Bad Request`
   - Response body: `{ "error": "Invalid Input" }`

### Edge Cases Handled

- Leading/trailing whitespace is trimmed
- Case-insensitive validation (alice, Alice, ALICE all work the same)
- Single character names (a, m, n, z)
- Names starting with non-letter characters (numbers, special characters) are rejected
- Mixed case names are normalized to capitalized format

## Requirements

- Java 17 or later
- Maven 3.6 or later

## How to Run the Application

### Using Maven Wrapper (Recommended)

The project includes Maven wrapper scripts, so you don't need to install Maven separately.

#### On macOS/Linux:
```bash
./mvnw spring-boot:run
```

#### On Windows:
```cmd
mvnw.cmd spring-boot:run
```

### Using Installed Maven

If you have Maven installed:
```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

## How to Run the Tests

### Run All Tests

#### Using Maven Wrapper:
```bash
./mvnw test
```

#### Using Installed Maven:
```bash
mvn test
```

### Run with Coverage Report

```bash
./mvnw clean test
```

### Test Structure

The test suite includes:

1. **Unit Tests** (`HelloServiceTest`):
   - Tests business logic in isolation
   - Covers all validation rules
   - Tests edge cases (empty, whitespace, special characters)
   - Parameterized tests for multiple input scenarios

2. **Integration Tests** (`HelloControllerTest`):
   - Tests the full HTTP request/response cycle
   - Validates JSON response format
   - Tests HTTP status codes
   - Uses Spring MockMvc for realistic endpoint testing

## Example API Requests

### Valid Requests (200 OK)

```bash
curl "http://localhost:8080/hello-world?name=alice"
# Response: {"message":"Hello Alice"}

curl "http://localhost:8080/hello-world?name=Bob"
# Response: {"message":"Hello Bob"}

curl "http://localhost:8080/hello-world?name=MARY"
# Response: {"message":"Hello Mary"}

curl "http://localhost:8080/hello-world?name=john"
# Response: {"message":"Hello John"}
```

### Invalid Requests (400 Bad Request)

```bash
curl "http://localhost:8080/hello-world?name=nancy"
# Response: {"error":"Invalid Input"}

curl "http://localhost:8080/hello-world?name=zoe"
# Response: {"error":"Invalid Input"}

curl "http://localhost:8080/hello-world"
# Response: {"error":"Invalid Input"}

curl "http://localhost:8080/hello-world?name="
# Response: {"error":"Invalid Input"}
```

## Project Structure

```
src/
├── main/
│   └── java/com/http/api/hello_api/
│       ├── HelloApiApplication.java    # Application entry point
│       ├── controller/
│       │   └── HelloController.java    # REST endpoint
│       ├── service/
│       │   └── HelloService.java       # Business logic
│       └── dto/
│           ├── HelloResponse.java      # Response interface
│           ├── SuccessResponse.java    # Success response record
│           └── ErrorResponse.java      # Error response record
└── test/
    └── java/com/http/api/hello_api/
        ├── service/
        │   └── HelloServiceTest.java   # Unit tests
        └── controller/
            └── HelloControllerTest.java # Integration tests
```

## Technology Stack

- **Java 17**: Modern Java with records and enhanced features
- **Spring Boot 3.2.2**: Web framework and dependency injection
- **Maven**: Build and dependency management
- **JUnit 5**: Testing framework with parameterized test support
- **MockMvc**: Spring testing for HTTP endpoints

## Design Decisions & Assumptions

1. **Name Formatting**: Names are automatically capitalized (first letter uppercase, rest lowercase) for consistent output.

2. **Whitespace Handling**: Leading and trailing whitespace is trimmed before validation, but names consisting only of whitespace are rejected.

3. **Character Validation**: Only names starting with letters (A-Z, a-z) are accepted. Names starting with numbers or special characters are rejected.

4. **Error Messages**: All validation failures return the same generic error message ("Invalid Input") as specified in requirements, regardless of the specific reason for failure.

5. **HTTP Methods**: Only GET requests are supported as per specification.

6. **Case Sensitivity**: Validation is case-insensitive (A-M and a-m are treated identically).

7. **Separation of Concerns**: Business logic is separated into a service layer for better testability and maintainability.

8. **Immutable DTOs**: Response objects use Java records for immutability and conciseness.

## Building for Production

### Create Executable JAR

```bash
./mvnw clean package
```

The JAR file will be created in the `target/` directory.

### Run the JAR

```bash
java -jar target/hello-api-0.0.1-SNAPSHOT.jar
```

## Configuration

The application uses default Spring Boot configuration. To customize:

Edit `src/main/resources/application.properties`:

```properties
# Change server port (default: 8080)
server.port=8080

# Application name
spring.application.name=hello-api
```

## License

This is an assessment project for demonstration purposes.
