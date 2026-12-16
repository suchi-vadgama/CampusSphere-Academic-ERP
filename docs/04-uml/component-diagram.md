# UML Component Diagram – CampusSphere

**Document ID:** UML-001  
**Project:** CampusSphere Academic ERP  
**Diagram Type:** UML Component Diagram

## 1. Purpose

The component diagram represents the high-level software components of CampusSphere and their dependencies.

It illustrates the React frontend, Spring Boot backend, eight business modules, shared infrastructure and PostgreSQL database.

## 2. System Components

### 2.1 Frontend
- React
- TypeScript
- Pages and UI components
- API Client

The frontend communicates with the backend through REST APIs using JSON.

### 2.2 Backend
The backend is implemented as a Spring Boot Modular Monolith.

It contains eight business modules:

1. Student
2. Course
3. Faculty
4. HR
5. Admin
6. Accounts
7. Hostel
8. Alumni and Placement

Each module owns its business responsibilities and exposes controlled functionality to other modules.

### 2.3 Shared Infrastructure
Shared infrastructure provides common technical capabilities:

- Spring Security
- Request validation
- Global exception handling
- Transaction management
- Logging and auditing

### 2.4 Database
PostgreSQL is the relational database used to persist application data.

Each business module accesses data through its repository layer. Module boundaries should be maintained even when modules share the same database.

## 3. Communication

- User interacts with the React frontend.
- Frontend communicates with Spring Boot using REST APIs.
- Backend modules execute business operations.
- Modules communicate through defined service interfaces or controlled application-level mechanisms.
- Repositories access PostgreSQL.
- Shared infrastructure supports cross-cutting application concerns.

## 4. Architecture Principles

- Modular monolith deployment.
- Separation of business responsibilities.
- High cohesion within modules.
- Low coupling between modules.
- Controlled module dependencies.
- Clear ownership of business logic and data access.

## 5. Design Status

This is the initial high-level component design.

Module dependencies and detailed interactions will be validated during use-case analysis and implementation.

## 6. Related Documents

- `docs/02-system-design/architecture-decision.md`
- `docs/02-system-design/high-level-architecture.md`
- `docs/02-system-design/component-architecture.md`
- `docs/01-requirements/functional-requirements.md`
- Original Academic ERP database ER diagram (reference for database design).


## Diagram Source


```mermaid
flowchart TB
    U["User / Browser"]

    subgraph FRONTEND["Frontend - React + TypeScript"]
        UI["Pages and UI Components"]
        API["API Client"]
        UI --> API
    end

    subgraph BACKEND["Backend - Spring Boot Modular Monolith"]
        subgraph MODULES["Business Modules"]
            STU["Student Module"]
            CRS["Course Module"]
            FAC["Faculty Module"]
            HR["HR Module"]
            ADM["Admin Module"]
            ACC["Accounts Module"]
            HOS["Hostel Module"]
            PLC["Alumni & Placement Module"]
        end

        subgraph SHARED["Shared Infrastructure"]
            SEC["Spring Security"]
            VAL["Validation"]
            EX["Exception Handling"]
        end
    end

    DB[("PostgreSQL Database")]

    U --> UI
    API <-->|"HTTPS / REST / JSON"| STU
    API <-->|"HTTPS / REST / JSON"| CRS
    API <-->|"HTTPS / REST / JSON"| FAC
    API <-->|"HTTPS / REST / JSON"| HR
    API <-->|"HTTPS / REST / JSON"| ADM
    API <-->|"HTTPS / REST / JSON"| ACC
    API <-->|"HTTPS / REST / JSON"| HOS
    API <-->|"HTTPS / REST / JSON"| PLC

    STU --> CRS
    ACC --> STU
    PLC --> STU
    HR --> ADM

    STU --> DB
    CRS --> DB
    FAC --> DB
    HR --> DB
    ADM --> DB
    ACC --> DB
    HOS --> DB
    PLC --> DB

    SEC -.-> MODULES
    VAL -.-> MODULES
    EX -.-> MODULES
```
