# Component Architecture – CampusSphere

**Document ID:** ARCH-002  
**Project:** CampusSphere Academic ERP  
**Architecture Style:** Modular Monolith

## 1. Introduction

This document describes the internal component organization of the CampusSphere Academic ERP backend.

The backend will be developed as a modular monolith using Java and Spring Boot. Each ERP module will have clearly defined responsibilities and controlled interactions with other modules.

## 2. Backend Module Structure

The backend consists of eight major business modules:

1. Student Module
2. Course Module
3. Faculty Module
4. HR Module
5. Admin Module
6. Accounts Module
7. Hostel Module
8. Alumni and Placement Module

## 3. Internal Component Structure

Each module will follow a layered structure where applicable:

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Implements business logic and coordinates operations.
- **Repository:** Handles database access.
- **Entity:** Represents persistent database objects.
- **DTO:** Defines data transferred between the frontend and backend.

## 4. Module Responsibilities

### 4.1 Student Module
- Student admission and registration.
- Student profile management.
- Course selection.
- Student timetable retrieval.

### 4.2 Course Module
- Specialisation management.
- Course creation, modification and deletion.
- Teaching Assistant registration.
- Course timetable management.

### 4.3 Faculty Module
- Faculty registration and profile management.
- Student grading.
- Faculty timetable retrieval.
- Salary history and salary slip access.

### 4.4 HR Module
- Department management.
- Employee registration and profile management.
- Employee salary history.
- Employee salary disbursement.

### 4.5 Admin Module
- Student domain management.
- Domain capacity and qualification management.
- Specialisation calculation based on selected course credits.

### 4.6 Accounts Module
- Student fee management.
- Fee payments and instalments.
- Bill generation and receipt history.
- Faculty salary disbursement.

### 4.7 Hostel Module
- Hostel room allocation.
- Room filtering.
- Student room swap requests.
- Accepting or rejecting swap requests.

### 4.8 Alumni and Placement Module
- Organisation management.
- Alumni registration and profile updates.
- Placement offer creation.
- Placement applications and eligibility evaluation.
- Candidate selection and placement history.

## 5. Module Communication

Modules will communicate through defined service interfaces or other controlled application-level mechanisms.

Examples:

- Student Module uses Course Module functionality for course selection.
- Accounts Module uses Student Module information for fee management.
- Placement Module uses student academic information for eligibility evaluation.
- HR Module uses department information during employee registration.

Direct access to another module's internal repositories should be avoided.

## 6. Design Principles

- Separation of concerns.
- High cohesion within each module.
- Low coupling between modules.
- Clear ownership of business logic.
- Controlled access to module functionality.
- Reusable services where appropriate.
- Maintainable and testable components.

## 7. Technology

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security

## 8. Future Design Documents

The following documents will further detail the system:

- Component interaction diagrams.
- UML diagrams.
- Database ER diagram.
- Database schema and relationships.
- API documentation.