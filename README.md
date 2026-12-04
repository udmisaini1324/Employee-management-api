# Employee Management REST API

A RESTful Employee Management application built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This project provides CRUD operations for managing employee records, along with input validation, exception handling, pagination, and automated testing.

## 🚀 Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Database:** MySQL 8.4
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **Testing:** JUnit 5, Mockito, Spring Boot Test
- **Containerization:** Docker & Docker Compose
- **API Testing:** Postman

## ✨ Features

- Create a new employee
- Retrieve employee details
- Retrieve all employees
- Update employee information
- Delete employee records
- DTO-based request and response handling
- Entity-to-DTO mapping
- Input validation
- Global exception handling
- Custom Resource Not Found exception
- Pagination support
- MySQL database integration
- Dockerized application and database
- Unit and integration testing

## 📁 Project Structure

```text
demo/
│
├── src/
│   ├── main/
│   │   ├── java/com/student/demo/
│   │   │   ├── Controller/
│   │   │   ├── Dto/
│   │   │   ├── Entity/
│   │   │   ├── Exception/
│   │   │   ├── Mapper/
│   │   │   ├── Repository/
│   │   │   ├── Service/
│   │   │   └── DemoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-docker.properties
│   │
│   └── test/
│       ├── java/com/student/demo/
│       │   ├── Controller/
│       │   ├── Repository/
│       │   └── Service/
│       │
│       └── resources/
│           └── application-test.properties
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── mvnw
└── README.md
```

## ⚙️ Prerequisites

Make sure you have installed:

- Java 21 or compatible configured JDK
- Maven (or use the included Maven Wrapper)
- MySQL 8.4
- Docker Desktop (for containerized execution)
- Postman (for API testing)

## 🛠️ Run Locally

**1. Clone the repository**

```bash
git clone https://github.com/udmisaini1324/employee-management-api.git
```

**2. Navigate to the project**

```bash
cd employee-management-api
```

**3. Create a MySQL database**

```sql
CREATE DATABASE stu;
```

**4. Configure database credentials**

Update `src/main/resources/application.properties` with your local MySQL username, password, and database URL.

**5. Run the application**

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8081
```

## 🐳 Run Using Docker

Build and start the containers:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker ps
```

Stop the containers:

```bash
docker compose down
```

## 🧪 Run Tests

Run all tests:

```powershell
.\mvnw.cmd test
```

The project includes unit tests and integration tests for controller, service, and repository layers.

## 🔌 API Endpoints

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employee` | Create employee |
| GET | `/api/employee` | Get employees |
| GET | `/api/employee/{id}` | Get employee by ID |
| PUT | `/api/employee/{id}` | Update employee |
| DELETE | `/api/employee/{id}` | Delete employee |

*Note: Verify endpoint paths and request parameters against the latest controller implementation.*

## 🏗️ Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests.
- **Service Layer:** Contains business logic.
- **Repository Layer:** Handles database operations.
- **Entity Layer:** Represents database entities.
- **DTO Layer:** Transfers data between client and application.
- **Mapper Layer:** Converts entities into DTOs and vice versa.
- **Exception Layer:** Handles application errors globally.

## 👨‍💻 Author

**Udmi Saini**

B.Tech Computer Science Engineering Student

GitHub: [@udmisaini1324](https://github.com/udmisaini1324)

---

⭐ If you find this project useful, feel free to star the repository!
