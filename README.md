# Student Management System

A Java and Spring Boot REST API for managing students, departments, courses, and enrollments. The API uses DTOs for request and response data, with related records referenced by ID.

## Features

- Create, retrieve, update, and delete students, departments, courses, and enrollments
- Validate request data before it reaches the services
- Persist data with Spring Data JPA and PostgreSQL
- Keep API payloads separate from JPA entities with request and response DTOs

## Technologies

- Java 17
- Spring Boot 4.1
- Spring Web MVC and Spring Data JPA
- Jakarta Bean Validation
- PostgreSQL
- Maven
-Postman

## API

All endpoints are served from `http://localhost:8080`.

| Resource | Collection endpoints | Item endpoints |
| --- | --- | --- |
| Students | `GET /students`, `POST /students` | `GET /students/{id}`, `PUT /students/{id}`, `DELETE /students/{id}` |
| Departments | `GET /departments`, `POST /departments` | `GET /departments/{id}`, `PUT /departments/{id}`, `DELETE /departments/{id}` |
| Courses | `GET /courses`, `POST /courses` | `GET /courses/{id}`, `PUT /courses/{id}`, `DELETE /courses/{id}` |
| Enrollments | `GET /enrollments`, `POST /enrollments` | `GET /enrollments/{id}`, `PUT /enrollments/{id}`, `DELETE /enrollments/{id}` |

`POST` and `PUT` accept these JSON request fields:

```json
{
  "firstName": "Ada",
  "lastName": "Sissoko",
  "email": "ada@example.com",
  "departmentId": 1
}
```

For departments, send `departmentName` and `faculty`. For courses, send `courseName`, `courseCode`, and positive `credits`. For enrollments, send `semester`, `studentId`, and `courseId`. Student `departmentId` is optional; enrollment student and course IDs are required and must refer to existing records.

Responses include the resource `id`; student and enrollment responses expose related records by ID rather than embedding JPA entities.

## Getting Started

### Prerequisites

- JDK 17 or newer
- PostgreSQL

The Maven wrapper is included, so a separate Maven installation is not required.

### Setup

1. Clone the repository:

   `git clone YOUR_REPOSITORY_URL`

2. Create the database configured by the application:

   ```sql
   CREATE DATABASE "student-management-db";
   ```

3. Set `DB_USERNAME` and `DB_PASSWORD` in the environment where you will run the app. For PowerShell:

   ```powershell
   $env:DB_USERNAME = "your_database_username"
   $env:DB_PASSWORD = "your_database_password"
   ```

   Keep real credentials out of source control.

4. Start the application:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   On macOS or Linux, use `./mvnw spring-boot:run`.

## Tests

Run the full test suite with `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS and Linux. Tests use an in-memory H2 database and do not require PostgreSQL credentials.

## Project Status

The project is under development. The current API supports the four resources listed above.

## Author

**Bachie I. Sissoko**

Aspiring Backend Developer
