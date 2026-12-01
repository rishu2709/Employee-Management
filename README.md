# Employee Management System

A RESTful Employee Management System built using **Java and Spring Boot** to manage employee records efficiently. This project demonstrates backend development concepts including REST APIs, CRUD operations, database integration, Object-Oriented Programming, and API documentation.

## 🚀 Overview

The Employee Management System provides APIs to create, retrieve, update, and delete employee records. It uses Spring Boot for backend development and PostgreSQL for persistent data storage.

The project follows a structured architecture using Controllers, Entities, and Repositories, making the application easier to maintain and extend.

## ✨ Features

- Create new employee records
- Retrieve all employees
- Retrieve employee details by ID
- Update existing employee records
- Partially update employee details using PATCH
- Delete employee records
- PostgreSQL database integration
- ORM-based database operations using Spring Data JPA and Hibernate
- ID Card entity management
- RESTful API architecture
- API documentation using Swagger UI
- Exception handling for API requests

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management |
| Swagger / OpenAPI | API documentation |
| Git & GitHub | Version control |

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Client / API Request
        |
        v
Controller Layer
        |
        v
Repository Layer
        |
        v
PostgreSQL Database
```

### Layers

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Entity:** Represents database tables using Java classes.
- **Repository:** Performs database operations using Spring Data JPA.
- **Database:** PostgreSQL stores employee information and related data.

## 📂 Project Structure

```text
Employee-Management/
│
├── Employee/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/Employee/
│   │   │   │       ├── EmployeeApplication.java
│   │   │   │       ├── EmployeeController.java
│   │   │   │       ├── IDCardController.java
│   │   │   │       ├── EmpEntity.java
│   │   │   │       ├── IDCard.java
│   │   │   │       └── Repository/
│   │   │   │
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   │
│   │   └── test/
│   │
│   └── pom.xml
│
└── README.md
```

## ⚙️ Installation & Setup

### Prerequisites

Make sure you have installed:

- Java JDK 17 or compatible version
- Maven
- PostgreSQL
- IDE such as IntelliJ IDEA or VS Code

### 1. Clone the repository

```bash
git clone https://github.com/rishu2709/Employee-Management.git
```

### 2. Navigate to the project folder

```bash
cd Employee-Management
```

### 3. Configure PostgreSQL

Create a PostgreSQL database for the project.

Update your `application.properties` file with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

> Replace the database name, username, and password with your local PostgreSQL configuration.

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the `EmployeeApplication.java` main class from your IDE.

The application will start at:

```text
http://localhost:8080
```

## 📡 API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/employees` | Retrieve all employees |
| GET | `/employees/{id}` | Retrieve employee by ID |
| POST | `/employees` | Create a new employee |
| PUT | `/employees/{id}` | Update employee details |
| PATCH | `/employees/{id}` | Partially update employee details |
| DELETE | `/employees/{id}` | Delete an employee |

*Note: Confirm these endpoint paths against your controller mappings before publishing.*

## 📖 API Documentation

Swagger UI is available for testing and exploring the REST APIs.

Once the application is running, visit:

[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

Swagger allows you to:

- View available API endpoints
- Understand request and response structures
- Execute API requests directly from the browser
- Test CRUD operations

## 🧠 Concepts Learned

Through this project, I practiced and improved my understanding of:

- Java and Object-Oriented Programming
- Spring Boot application development
- REST API design
- CRUD operations
- Spring Data JPA
- Hibernate ORM
- PostgreSQL database integration
- Entity relationships
- HTTP methods and status codes
- PUT vs PATCH
- API testing and documentation
- Debugging backend applications

## 🔮 Future Improvements

- Implement DTOs for request and response handling
- Add centralized exception handling
- Implement input validation
- Add authentication and authorization using Spring Security
- Add pagination and sorting
- Improve API response structure
- Add unit and integration testing
- Implement service layer separation

## 👨‍💻 Author

**Rishu Jha**

- GitHub: [@rishu2709](https://github.com/rishu2709)
- Project Repository: [Employee-Management](https://github.com/rishu2709/Employee-Management)

---

⭐ If you find this project useful, feel free to explore the repository.
