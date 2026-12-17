# CampusSphere – Academic ERP

A modular Academic Enterprise Resource Planning (ERP) system designed to manage academic and administrative activities within an educational institution.

## Project Overview

CampusSphere aims to provide a centralized platform for managing students, courses, faculty, HR, administration, accounts, hostel allocation, and alumni and placement activities.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | React, TypeScript |
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA |
| Build Tool | Maven |
| Architecture | Modular Monolith |

## Architecture

CampusSphere follows a **Modular Monolith** architecture. The application is maintained as a single deployable backend while separating business functionality into independent modules.

## Project Modules

1. Student Management
2. Course Management
3. Faculty Management
4. HR Management
5. Administration
6. Accounts and Finance
7. Hostel Management
8. Alumni and Placement

## Current Implementation Status

- [x] Spring Boot backend setup
- [x] PostgreSQL database integration
- [x] Student CRUD APIs
- [x] Student domain CRUD APIs
- [x] Request validation and exception handling
- [x] Pagination and sorting
- [ ] Remaining backend modules
- [ ] React frontend integration
- [ ] Authentication and authorization
- [ ] Deployment

## Project Documentation

Detailed project documentation is maintained in the [`docs/`](docs/) directory.

| Documentation | Description |
|---|---|
| [01 – Requirements](docs/01-requirements/) | Project overview, functional and non-functional requirements, business rules and traceability |
| [02 – System Design](docs/02-system-design/) | Architecture decisions, high-level architecture and component design |
| [03 – Use Cases](docs/03-use-cases/) | Detailed documentation of all 33 use cases |
| [04 – UML Diagrams](docs/04-uml/) | Use-case and component diagrams |
| [05 – Database Design](docs/05-database/) | Entity relationships, ER diagrams, normalization, logical schemas and SQL scripts |

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Maven (or the included Maven Wrapper)
- Node.js and npm (for frontend development)

### Backend Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/suchi-vadgama/CampusSphere-Academic-ERP.git
   ```

2. Navigate to the backend:

   ```bash
   cd CampusSphere-Academic-ERP/backend
   ```

3. Create a PostgreSQL database and execute the SQL scripts in `docs/05-database/sql/`.

4. Configure your database credentials using the environment variables documented in `.env.example`.

5. Run the backend on Windows:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

6. Verify the backend:

   ```text
   http://localhost:8080/api/health
   ```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Backend health check |
| GET | `/api/students` | Get students with pagination and sorting |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |
| GET | `/api/student-domains` | Get all student domains |
| GET | `/api/student-domains/{id}` | Get domain by ID |
| POST | `/api/student-domains` | Create domain |
| PUT | `/api/student-domains/{id}` | Update domain |
| DELETE | `/api/student-domains/{id}` | Delete domain |

## Repository

[CampusSphere – Academic ERP on GitHub](https://github.com/suchi-vadgama/CampusSphere-Academic-ERP)

---

*CampusSphere – Centralizing Academic and Administrative Management.*