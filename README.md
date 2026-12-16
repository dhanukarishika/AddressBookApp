# AddressBookApp - Spring Boot REST API

**Developer:** Rishika Dhanuka  
**Organization:** BridgeLabz  
**Project:** Spring Boot Address Book Application

## Project Overview

AddressBookApp is a Spring Boot REST API developed to manage
contact information using a layered architecture.

The application supports creating, retrieving, updating and
deleting contacts through REST endpoints. Contact information
is stored in an in-memory ArrayList.

The project follows an incremental use-case-based development
approach with dedicated Git feature branches.

## Technologies Used

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Maven
- REST API
- Jakarta Bean Validation
- JUnit 5
- Mockito
- MockMvc
- CURL
- Git and GitHub
- IntelliJ IDEA

## Features

- RESTful CRUD operations
- DTO and Model separation
- Service interface and implementation
- Constructor-based dependency injection
- In-memory contact storage using ArrayList
- Request body validation
- Global exception handling
- Structured JSON responses using ResponseEntity
- Unit and integration tests

## Use Case Implementation

| UC | Description | Feature Branch |
|---|---|---|
| UC1 | Spring Boot project setup and REST controller | feature/UC1-RESTController |
| UC2 | HTTP methods and JSON responses | feature/UC2-HTTPMethods |
| UC3 | DTO and data model | feature/UC3-DTOModel |
| UC4 | Service layer and dependency injection | feature/UC4-ServiceLayer |
| UC5 | In-memory CRUD, validation and exception handling | feature/UC5-InMemoryStorage |

## Project Structure

The complete application is available on the develop branch.

```text
AddressBookApp/
├── pom.xml
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/bridgelabz/addressbookapp/
    │   │   ├── AddressBookAppApplication.java
    │   │   ├── controller/
    │   │   │   └── AddressBookController.java
    │   │   ├── dto/
    │   │   │   ├── AddressBookDTO.java
    │   │   │   └── ResponseDTO.java
    │   │   ├── model/
    │   │   │   └── AddressBookData.java
    │   │   ├── service/
    │   │   │   ├── IAddressBookService.java
    │   │   │   └── AddressBookService.java
    │   │   └── exceptions/
    │   │       ├── AddressBookNotFoundException.java
    │   │       └── GlobalExceptionHandler.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/bridgelabz/addressbookapp/
            ├── AddressBookAppApplicationTests.java
            ├── controller/
            ├── dto/
            ├── model/
            └── service/
```

## Layered Architecture

```text
Client / CURL / Postman
          |
          v
   REST Controller
          |
          v
     Service Layer
          |
          v
   Model / ArrayList
```

- Controller: Handles HTTP requests and responses.
- DTO: Transfers and validates incoming request data.
- Model: Represents contact information.
- Service: Implements business logic and CRUD operations.
- Exception Handler: Handles validation and missing contacts.

## REST API Endpoints

Base URL: http://localhost:8081/addressbookservice

| Method | Endpoint | Description | Status |
|---|---|---|---|
| GET | / | Retrieve all contacts | 200 |
| GET | /get/{id} | Retrieve contact by ID | 200 |
| POST | /create | Create a contact | 201 |
| PUT | /update/{id} | Update a contact | 200 |
| DELETE | /delete/{id} | Delete a contact | 200 |

### Error Responses

| Status | Description |
|---|---|
| 400 Bad Request | Invalid contact information |
| 404 Not Found | Contact ID does not exist |

## Prerequisites

- Java Development Kit 17
- Apache Maven
- Git
- IntelliJ IDEA or another Java IDE

## Installation and Execution

Clone the repository:

```bash
git clone https://github.com/dhanukarishika/AddressBookApp.git
cd AddressBookApp
git switch develop
```

Build and test the application:

```bash
mvn clean test
```

Start the application:

```bash
mvn spring-boot:run
```

The application runs on port 8081.

## Sample JSON Request

```json
{
  "name": "Rishika",
  "city": "Ranchi",
  "phone": "9876543210"
}
```

## CURL Commands

### Get All Contacts

```bash
curl -i http://localhost:8081/addressbookservice/
```

### Create Contact

```bash
curl -i -X POST \
http://localhost:8081/addressbookservice/create \
-H "Content-Type: application/json" \
-d '{"name":"Rishika","city":"Ranchi","phone":"9876543210"}'
```

### Get Contact by ID

```bash
curl -i http://localhost:8081/addressbookservice/get/1
```

### Update Contact

```bash
curl -i -X PUT \
http://localhost:8081/addressbookservice/update/1 \
-H "Content-Type: application/json" \
-d '{"name":"Rishika","city":"Bangalore","phone":"9876543210"}'
```

### Delete Contact

```bash
curl -i -X DELETE \
http://localhost:8081/addressbookservice/delete/1
```

Replace the example ID with the ID returned when creating a contact.

## Validation and Exception Handling

The application includes Jakarta Bean Validation and centralized
exception handling using RestControllerAdvice.

Invalid request data returns HTTP 400, while requests for
nonexistent contacts return HTTP 404.

## Testing

The project includes:

- Spring Boot application context tests
- Controller tests
- DTO validation tests
- Model tests
- Service layer tests
- Mockito-based unit tests
- MockMvc CRUD integration tests

Run the complete test suite:

```bash
mvn clean test
```

## Git Branching Strategy

| Branch | Purpose |
|---|---|
| main | Project documentation |
| develop | Complete integrated application |
| feature/UC1-RESTController | Project setup and REST connectivity |
| feature/UC2-HTTPMethods | HTTP methods |
| feature/UC3-DTOModel | DTO and Model |
| feature/UC4-ServiceLayer | Service layer |
| feature/UC5-InMemoryStorage | Complete in-memory CRUD |

Each use case is implemented in a dedicated feature branch
and merged sequentially into develop.

The main branch is maintained separately for documentation.

## Commit Message Convention

All implementation and merge commits follow this convention:

```text
[Rishika Dhanuka]: Description of implementation
```

## Database Configuration

MySQL configuration placeholders are included for future
database integration. No active database connection is
required for the current implementation.

Contact data is stored in memory and is reset whenever
the application restarts.

## Author

**Rishika Dhanuka**

GitHub: [dhanukarishika](https://github.com/dhanukarishika)

Developed as part of the BridgeLabz Spring Boot learning program.
