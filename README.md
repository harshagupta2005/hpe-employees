# Employee Management RESTful Web Service (HPE Simulation)

A RESTful backend web service built with **Java** and **Spring Boot** as part of the **Hewlett Packard Enterprise (HPE) Software Engineering Job Simulation** on Forage.

## 🚀 Features
- **GET `/employees`**: Retrieves the list of all employees in JSON format (`Employees` wrapper using `@JsonProperty`).
- **POST `/employees`**: Adds a new employee record via JSON deserialization (`@RequestBody`) and returns an HTTP `201 Created` status with the `Location` URI header.
- **Unit Testing**: Automated test suite using **JUnit 5** and **Mockito** (`@Mock`, `@InjectMocks`) to validate controller endpoints and repository logic.

## 🛠️ Tech Stack
- **Language**: Java
- **Framework**: Spring Boot (Spring Web)
- **Build Tool**: Gradle
- **Testing**: JUnit 5, Mockito, Spring MockMvc/MockHttpServletRequest
- **API Testing**: Postman

## 📂 Project Structure
```text
src/
├── main/java/com/example/hpe_employees/
│   ├── HpeEmployeesApplication.java   # Main Spring Boot entry point
│   ├── Employee.java                  # Employee data model (fields, constructors, getters/setters)
│   ├── Employees.java                 # Wrapper class for JSON array serialization
│   ├── EmployeeManager.java           # @Repository managing in-memory employee data
│   └── EmployeeController.java        # @RestController exposing GET & POST /employees
└── test/java/com/example/hpe_employees/
    └── EmployeeTests.java             # Unit tests for Controller and Manager
```

## 🧪 API Endpoints

### 1. Get All Employees
- **Method**: `GET`
- **URL**: `http://localhost:8080/employees`
- **Response (`200 OK`)**:
```json
{
  "Employees": [
    {
      "employee_id": "1",
      "first_name": "Harsha",
      "last_name": "Gupta",
      "email": "harsha@example.com",
      "title": "Software Engineer"
    }
  ]
}
```

### 2. Add a New Employee
- **Method**: `POST`
- **URL**: `http://localhost:8080/employees`
- **Request Body**:
```json
{
  "employee_id": "4",
  "first_name": "Karan",
  "last_name": "Mehta",
  "email": "karan@example.com",
  "title": "DevOps Engineer"
}
```
- **Response**: `201 Created` with `Location: http://localhost:8080/employees/4`

## ▶️ How to Run Locally
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Run the application:
   ```bash
   ./gradlew bootRun
   ```
3. Run unit tests:
   ```bash
   ./gradlew test
   ```
