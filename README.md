# Employee Management CRUD REST API

A simple RESTful Employee Management backend application built with Java, Spring Boot, Spring Web MVC, Spring Data JPA, Hibernate, and PostgreSQL.

The project demonstrates the implementation of complete CRUD operations using a clean layered architecture and DTO-based request and response handling.

---

## Overview

This application provides REST APIs for managing employee records.

The application supports:

* Creating a new employee
* Retrieving all employees
* Retrieving an employee by ID
* Updating employee details
* Deleting an employee
* Persisting employee data in PostgreSQL
* Separating API models from persistence entities using DTOs
* Organizing business logic using Service and Service Implementation layers

---

## Tech Stack

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 17         | Programming language            |
| Spring Boot     | Application framework           |
| Spring Web MVC  | REST API development            |
| Spring Data JPA | Database access                 |
| Hibernate       | ORM and persistence             |
| PostgreSQL      | Relational database             |
| Lombok          | Reducing boilerplate code       |
| Maven           | Dependency and build management |

---

## Architecture

The application follows a layered backend architecture:

```text
Client / Postman
        |
        v
EmployeeController
        |
        v
EmployeeService
        |
        v
EmployeeServiceImpl
        |
        v
EmployeeRepository
        |
        v
PostgreSQL Database
```

### Layer Responsibilities

**Controller Layer**

Handles incoming HTTP requests, extracts request data, and delegates business operations to the service layer.

**DTO Layer**

Defines the data transferred between the client and the application.

The project uses:

* `EmployeeRequestDTO`
* `EmployeeResponseDTO`

**Entity Layer**

Represents the database table using JPA annotations.

**Service Layer**

Defines the business operations available for employee management.

**Service Implementation Layer**

Contains the actual business logic, entity creation, updates, repository interaction, and entity-to-response DTO mapping.

**Repository Layer**

Uses Spring Data JPA to communicate with the PostgreSQL database.

---

## Project Structure

```text
BasicCrudOperations/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/
│   │   │       └── bridgelabz/
│   │   │           └── crud/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── EmployeeController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── EmployeeRequestDTO.java
│   │   │               │   └── EmployeeResponseDTO.java
│   │   │               │
│   │   │               ├── entity/
│   │   │               │   └── Employee.java
│   │   │               │
│   │   │               ├── repository/
│   │   │               │   └── EmployeeRepository.java
│   │   │               │
│   │   │               ├── service/
│   │   │               │   ├── EmployeeService.java
│   │   │               │   └── EmployeeServiceImpl.java
│   │   │               │
│   │   │               └── CrudApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## Employee Data Model

The application manages employee records with the following structure:

| Field   | Type   | Description                |
| ------- | ------ | -------------------------- |
| `id`    | Long   | Auto-generated primary key |
| `name`  | String | Employee name              |
| `email` | String | Employee email address     |

Example employee representation:

```json
{
  "id": 1,
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

---

## DTO Design

The project uses separate request and response DTOs.

### EmployeeRequestDTO

Used when creating or updating an employee.

```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

The request DTO does not accept an ID because the database generates the employee ID.

### EmployeeResponseDTO

Returned by the API.

```json
{
  "id": 1,
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

Using DTOs prevents the API layer from being directly coupled to the persistence entity.

---

## API Base URL

```text
http://localhost:8080/employees
```

---

## API Endpoints

| Method | Endpoint          | Description                 |
| ------ | ----------------- | --------------------------- |
| POST   | `/employees`      | Create a new employee       |
| GET    | `/employees`      | Get all employees           |
| GET    | `/employees/{id}` | Get employee by ID          |
| PUT    | `/employees/{id}` | Update an existing employee |
| DELETE | `/employees/{id}` | Delete an employee          |

---

# API Usage

## 1. Create Employee

Creates and stores a new employee.

### Request

```http
POST /employees
Content-Type: application/json
```

### Request Body

```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

### Example Response

```json
{
  "id": 1,
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

### Internal Flow

```text
POST /employees
        |
        v
EmployeeController
        |
        v
createEmployee(requestDTO)
        |
        v
EmployeeServiceImpl
        |
        v
Convert RequestDTO to Employee Entity
        |
        v
employeeRepository.save(employee)
        |
        v
PostgreSQL
        |
        v
Convert saved Entity to ResponseDTO
        |
        v
Return Response
```

---

## 2. Get All Employees

Returns all employee records.

### Request

```http
GET /employees
```

### Example Response

```json
[
  {
    "id": 1,
    "name": "Arun Kumar",
    "email": "arun@example.com"
  },
  {
    "id": 2,
    "name": "Bala Murugan",
    "email": "bala@example.com"
  }
]
```

### Internal Flow

```text
GET /employees
        |
        v
EmployeeController
        |
        v
EmployeeService
        |
        v
EmployeeServiceImpl
        |
        v
employeeRepository.findAll()
        |
        v
List<Employee>
        |
        v
Stream Mapping
        |
        v
List<EmployeeResponseDTO>
        |
        v
JSON Response
```

---

## 3. Get Employee by ID

Retrieves a specific employee.

### Request

```http
GET /employees/1
```

### Example Response

```json
{
  "id": 1,
  "name": "Arun Kumar",
  "email": "arun@example.com"
}
```

If the employee does not exist, the current service implementation throws an `Employee Not Found` runtime exception.

---

## 4. Update Employee

Updates the name and email of an existing employee.

### Request

```http
PUT /employees/1
Content-Type: application/json
```

### Request Body

```json
{
  "name": "Arun Kumar Updated",
  "email": "arun.updated@example.com"
}
```

### Example Response

```json
{
  "id": 1,
  "name": "Arun Kumar Updated",
  "email": "arun.updated@example.com"
}
```

### Update Flow

```text
PUT /employees/{id}
          |
          v
Find Employee by ID
          |
          v
Employee Found?
     /          \
   Yes           No
    |             |
    v             v
Update Fields    Throw Exception
    |
    v
save(employee)
    |
    v
Map Entity to ResponseDTO
    |
    v
Return Updated Employee
```

---

## 5. Delete Employee

Deletes an employee using the employee ID.

### Request

```http
DELETE /employees/1
```

### Response

```text
Employee Deleted Successfully
```

---

## CRUD Operation Mapping

| CRUD Operation | HTTP Method | Service Operation   | Repository Method       |
| -------------- | ----------- | ------------------- | ----------------------- |
| Create         | POST        | `createEmployee()`  | `save()`                |
| Read All       | GET         | `getAllEmployees()` | `findAll()`             |
| Read One       | GET         | `getEmployeeById()` | `findById()`            |
| Update         | PUT         | `updateEmployee()`  | `findById()` + `save()` |
| Delete         | DELETE      | `deleteEmployee()`  | `deleteById()`          |

---

## Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE curd_db;
```

The current application configuration uses Hibernate schema validation, so the table must exist before the application starts.

Create the employee table:

```sql
CREATE TABLE employees (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255)
);
```

---

## Application Configuration

Configure PostgreSQL in:

```text
src/main/resources/application.properties
```

Recommended configuration:

```properties
spring.application.name=crud

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/curd_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

Do not commit real database passwords or other secrets to source control.

Set the required environment variable before starting the application:

```text
DB_PASSWORD=your_postgresql_password
```

---

## Prerequisites

Install the following before running the application:

* Java 17 or later
* PostgreSQL
* Maven, or use the included Maven Wrapper
* Postman or another REST API client
* IntelliJ IDEA, Eclipse, or VS Code

---

## Running the Application

Clone the repository:

```bash
git clone <repository-url>
```

Move into the project directory:

```bash
cd BasicCrudOperations
```

### Run with Maven Wrapper on Windows

```bash
mvnw.cmd spring-boot:run
```

### Run with Maven Wrapper on Linux or macOS

```bash
./mvnw spring-boot:run
```

After startup, the API is available at:

```text
http://localhost:8080/employees
```

---

## Testing Sequence

A useful testing sequence is:

1. Create multiple employees using `POST /employees`.
2. Retrieve all employees using `GET /employees`.
3. Retrieve one employee using `GET /employees/{id}`.
4. Update an employee using `PUT /employees/{id}`.
5. Retrieve the updated employee to verify the changes.
6. Delete an employee using `DELETE /employees/{id}`.
7. Retrieve all employees again to verify deletion.

---

## Key Concepts Demonstrated

This project demonstrates:

* REST API development with Spring Boot
* CRUD operations
* Layered backend architecture
* Controller-Service-Repository separation
* Dependency injection
* Constructor injection using Lombok
* Spring Data JPA repositories
* JPA entity mapping
* PostgreSQL integration
* Request and response DTOs
* Java records as DTOs
* Entity-to-DTO mapping
* Builder pattern using Lombok
* HTTP method mapping
* Path variables
* JSON request body handling

---

## Request Processing Flow

```text
HTTP Request
      |
      v
EmployeeController
      |
      v
EmployeeService Interface
      |
      v
EmployeeServiceImpl
      |
      v
EmployeeRepository
      |
      v
Hibernate / JPA
      |
      v
PostgreSQL
      |
      v
Employee Entity
      |
      v
EmployeeResponseDTO
      |
      v
JSON Response
```
