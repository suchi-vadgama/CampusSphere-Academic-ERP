# CampusSphere – Academic ERP

CampusSphere is a modular Academic Enterprise Resource Planning (ERP) system intended to centralize academic and administrative workflows for an educational institution.

The project is being developed as a **Modular Monolith**: one deployable backend, organized into modules with clear business responsibilities.

## Project Overview

The planned system covers:

1. Student Management
2. Course Management
3. Faculty Management
4. HR Management
5. Administration
6. Accounts and Finance
7. Hostel Management
8. Alumni and Placement

> **Implementation note:** The repository currently contains the initial Spring Boot backend and the implemented Student and Student Domain APIs. The other modules are part of the project scope and documentation; they should not be considered implemented until their code is added.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | React, TypeScript (planned; frontend directory currently contains a placeholder) |
| Backend | Java 21, Spring Boot |
| API | Spring MVC / REST |
| Persistence | Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| Build Tool | Maven |
| Configuration | Environment variables, `spring-dotenv` |
| Architecture | Modular Monolith |

## Repository Structure

```text
CampusSphere-Academic-ERP/
├── backend/
│   ├── .env.example
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/campussphere/backend/
│       │   │   ├── BackendApplication.java
│       │   │   ├── controller/
│       │   │   │   └── HealthController.java
│       │   │   ├── exception/
│       │   │   │   └── GlobalExceptionHandler.java
│       │   │   └── modules/
│       │   │       └── student/
│       │   │           ├── controller/
│       │   │           ├── dto/
│       │   │           ├── entity/
│       │   │           ├── repository/
│       │   │           └── service/
│       │   └── resources/
│       │       └── application.properties
│       └── test/
├── docs/
│   ├── 01-requirements/
│   ├── 02-system-design/
│   ├── 03-use-cases/
│   ├── 04-uml/
│   └── 05-database/
│       ├── sql/
│       └── logical-schema-*.md
├── frontend/
└── README.md
```

The `student` module currently contains Student and Student Domain functionality. The directory layout will expand as additional modules are implemented.

## Current Implementation Status

### Backend foundation

- [x] Spring Boot application setup
- [x] Java 21 and Maven configuration
- [x] PostgreSQL connectivity
- [x] Environment-based datasource configuration
- [x] Hibernate schema validation (`ddl-auto=validate`)
- [x] Global exception handling
- [x] Request DTO validation support
- [x] Health-check endpoint

### Student module

- [x] Create, read, update and delete students
- [x] Retrieve students with pagination
- [x] Student listing sort-field and sort-direction validation
- [x] Validate that the referenced student domain exists
- [x] Prevent duplicate student roll numbers and email addresses
- [x] Student response DTO

### Student Domain module

- [x] Create, read, update and delete student domains
- [x] Case-insensitive duplicate domain-name checks
- [x] Prevent deletion of a domain assigned to students
- [x] Appropriate conflict and not-found responses

### Remaining work

- [ ] Course Management
- [ ] Faculty Management
- [ ] HR Management
- [ ] Administration
- [ ] Accounts and Finance
- [ ] Hostel Management
- [ ] Alumni and Placement
- [ ] Authentication and authorization
- [ ] React + TypeScript frontend
- [ ] Automated integration and end-to-end tests
- [ ] Deployment

## Project Documentation

Detailed requirements and design material is maintained in `docs/`.

| Documentation | Description |
|---|---|
| [01 – Requirements](docs/01-requirements/) | Project scope, functional and non-functional requirements, business rules and traceability |
| [02 – System Design](docs/02-system-design/) | Architecture decisions, high-level architecture and component design |
| [03 – Use Cases](docs/03-use-cases/) | Use-case documentation |
| [04 – UML Diagrams](docs/04-uml/) | UML diagrams, including use-case and component diagrams |
| [05 – Database Design](docs/05-database/) | Logical schemas, entity relationships, database design material and SQL scripts |

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Maven (or the Maven Wrapper included in the repository)
- Git

Node.js and npm will be required when frontend development begins.

### 1. Clone the repository

```bash
git clone https://github.com/suchi-vadgama/CampusSphere-Academic-ERP.git
cd CampusSphere-Academic-ERP
```

### 2. Create the PostgreSQL database

Create the database expected by the default example configuration:

```sql
CREATE DATABASE campus_sphere_db;
```

Review the SQL scripts under `docs/05-database/sql/` and apply the schema scripts in the documented order when setting up a fresh database.

### 3. Configure environment variables

Go to the backend directory:

```powershell
cd backend
```

Copy `.env.example` to `.env` and update the database credentials:

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/campus_sphere_db
DB_USERNAME=postgres
DB_PASSWORD=your_actual_password
```

Do not commit `.env` or real credentials to source control. Keep `.env.example` populated only with placeholder values.

The Spring configuration reads these variables:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

The project includes `spring-dotenv` to load local `.env` configuration during application startup.

### 4. Run the backend

From the `backend` directory, on Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

If the Maven Wrapper is unavailable in your local checkout but Maven is installed, use:

```powershell
mvn spring-boot:run
```

Wait for the Spring Boot log message indicating that `BackendApplication` has started. A Maven build success message by itself does not confirm that the web server is still running.

### 5. Verify the backend

Open this URL in a browser:

```text
http://localhost:8080/api/health
```

## Implemented REST API Endpoints

Base URL: `http://localhost:8080`

### Health

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Check backend health |

### Students

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get students with pagination and sorting |
| GET | `/api/students/{id}` | Get a student by ID |
| POST | `/api/students` | Create a student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

The student listing endpoint supports these query parameters:

| Parameter | Default | Description |
|---|---:|---|
| `page` | `0` | Zero-based page number |
| `size` | `10` | Page size (allowed range: 1–100) |
| `sortBy` | `studentId` | Sort field: `studentId`, `rollNumber`, `name`, `email`, `createdAt`, or `updatedAt` |
| `direction` | `asc` | Sort direction: `asc` or `desc` |

Example:

```powershell
curl.exe "http://localhost:8080/api/students?page=0&size=10&sortBy=studentId&direction=asc"
```

### Student Domains

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/student-domains` | Get all student domains |
| GET | `/api/student-domains/{id}` | Get a student domain by ID |
| POST | `/api/student-domains` | Create a student domain |
| PUT | `/api/student-domains/{id}` | Update a student domain |
| DELETE | `/api/student-domains/{id}` | Delete a student domain |

Domain deletion is rejected when students are assigned to that domain.

## Testing APIs from PowerShell

Use `curl.exe` in PowerShell to avoid the Windows PowerShell `curl` alias.

Example – retrieve student domains:

```powershell
curl.exe "http://localhost:8080/api/student-domains"
```

Example – create a student domain:

```powershell
curl.exe -X POST "http://localhost:8080/api/student-domains" `
  -H "Content-Type: application/json" `
  -d '{"domainName":"Example Domain","capacity":60,"qualification":"B.Tech"}'
```

Replace example values with data appropriate for your local database.

## Configuration and Database Notes

- The backend listens on port `8080` by default.
- Hibernate is configured with `spring.jpa.hibernate.ddl-auto=validate`. It validates entity mappings against the existing database schema; it does not create or update the schema automatically.
- SQL schema and database design materials are maintained under `docs/05-database/`.
- Keep database credentials in the local `.env` file and never publish real secrets.

## Development Roadmap

The next backend milestone is **Course Management**, beginning with Course Specialisation CRUD. Subsequent work will build on the existing database design and add the remaining academic and administrative modules incrementally.

## Repository

[CampusSphere – Academic ERP on GitHub](https://github.com/suchi-vadgama/CampusSphere-Academic-ERP)

---

*CampusSphere – Centralizing Academic and Administrative Management.*
