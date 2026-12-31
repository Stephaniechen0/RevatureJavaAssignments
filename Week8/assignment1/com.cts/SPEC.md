# Student Management API Specification

## 1. Objective

Develop a simple Spring Boot REST API to manage students.

## 2. Student Fields

| Field | Data type | Description |
| --- | --- | --- |
| `id` | `Long` | Automatically generated unique student identifier. |
| `name` | `String` | Student name. |
| `age` | `Integer` | Student age. |
| `email` | `String` | Student email address. |

## 3. API Endpoints

| HTTP method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/students` | Add a student. |
| `GET` | `/students` | Get all students. |
| `GET` | `/students/{id}` | Get a student by ID. |
| `DELETE` | `/students/{id}` | Delete a student. |

## 4. Business Rules

### RULE-001: Student Name

Student name is mandatory and must contain 3–30 characters, inclusive.

### RULE-002: Student Age

Student age must be between 18 and 60, inclusive.

### RULE-003: Student Email

Student email is mandatory and must contain a valid email address.

### RULE-004: Duplicate Email

Duplicate email addresses are not allowed. Email comparison is case-insensitive.

### RULE-005: Student ID

Student ID must be automatically generated and unique.

### RULE-006: Student Not Found

If a student ID does not exist, `GET /students/{id}` and `DELETE /students/{id}` must return `404 Not Found`.

### RULE-007: Data Integrity

An invalid or rejected request must not change existing student records.

## 5. Expected HTTP Status Codes

| Scenario | Expected status |
| --- | --- |
| Successful creation | `201 Created` |
| Successful retrieval | `200 OK` |
| Successful deletion | `204 No Content` |
| Invalid input | `400 Bad Request` |
| Student not found | `404 Not Found` |
| Duplicate email | `409 Conflict` |

## 6. Testing Requirements

- Write integration tests using JUnit 5 and MockMvc.
- Cover every rule ID, `RULE-001` through `RULE-007`.
- Include the relevant rule ID in each test's display name.
- Test minimum and maximum age boundaries (`18` and `60`) and values immediately outside the allowed boundaries (`17` and `61`).
- Verify that rejected requests do not change existing records.
- Derive expected results from this specification, not from implementation behavior.