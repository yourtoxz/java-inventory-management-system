# Java Inventory Management System

A Java-based inventory management system featuring product registration, search, stock updates, removal, and input validation.

Developed as a learning and portfolio project, focusing on object-oriented programming, clean code, exception handling, software architecture, and automated testing.

**Status:** In Development

## Technologies

- Java 11
- Maven
- JUnit 5
- Mockito 5

## Features

- Product registration
- Product listing
- Product search by code
- Stock quantity updates
- Product removal
- Inventory reports
- Input validation and exception handling
- Duplicate product code prevention
- Separation of business logic and data access
- Repository pattern implementation
- Dependency injection through constructors

## Project Architecture

The application follows a layered architecture, separating business logic from data access responsibilities.

- **Model:** Represents the application's domain entities.
- **Repository:** Defines the data access contract and its implementations.
- **Service:** Handles business logic and inventory operations.
- **Exception:** Contains custom application exceptions.
- **AppConfig:** Configures application dependencies.

### Project Structure

```text
java-inventory-management-system/
│
├── pom.xml
│
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── inventory/
    │               │
    │               ├── Main.java
    │               ├── AppConfig.java
    │               │
    │               ├── model/
    │               │   └── Product.java
    │               │
    │               ├── repository/
    │               │   ├── InventoryRepository.java
    │               │   └── ArrayListInventoryRepository.java
    │               │
    │               ├── service/
    │               │   └── InventoryService.java
    │               │
    │               └── exception/
    │                   └── DuplicateProductCodeException.java
    │
    └── test/
        └── java/
            └── com/
                └── inventory/
                    │
                    ├── InventoryServiceTest.java
                    │
                    ├── model/
                    │   └── ProductTest.java
                    │
                    └── service/
                        └── InventoryTest.java
                    
```

## Testing

The project uses JUnit 5 and Mockito to validate application behavior and component interactions.

### Testing strategies

- **Unit Testing:** Validates individual components and business rules.
- **Mockito Testing:** Isolates dependencies and verifies interactions between components.
- **Integration Testing:** Validates the interaction between the service layer and the in-memory repository.

### Latest Test Results

| Metric | Result |
|---|---:|
| Total tests | 77 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

Run the complete test suite:

```bash
mvn clean test
```

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven

### Clone the repository

```bash
git clone https://github.com/yourtoxz/java-inventory-management-system.git
```

### Navigate to the project directory

```bash
cd java-inventory-management-system
```

### Compile the project

```bash
mvn clean compile
```

### Run tests

```bash
mvn clean test
```

## Future Improvements

- [x] Implement object-oriented inventory management
- [x] Separate business logic and data access layers
- [x] Implement repository abstraction
- [x] Implement automated tests with JUnit 5
- [x] Implement Mockito-based service tests
- [ ] Implement persistent data storage
- [ ] Integrate PostgreSQL
- [ ] Develop a REST API using Spring Boot
- [ ] Implement authentication and authorization
- [ ] Develop a React frontend

## Author

Developed by [yourtoxz](https://github.com/yourtoxz).

As part of my Java learning journey and software development portfolio.
