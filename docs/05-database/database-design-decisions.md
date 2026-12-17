# CampusSphere – Database Design Decisions

**Document ID:** DB-003  
**Version:** 1.0  
**Status:** Initial Design Proposal  
**Database:** PostgreSQL

## 1. Purpose

This document records important decisions made while designing the CampusSphere relational database.

The purpose is to maintain consistency across database entities, relationships, constraints, and future SQL implementation.

## 2. Decision DB-001: Employee and Faculty Modelling

### Problem

The initial ER diagram contains separate Employee and Faculty entities.

However, faculty members are also university employees. Maintaining completely independent records may duplicate common employee information.

### Proposed Decision

Use an Employee supertype and a Faculty Profile subtype.

### Proposed Structure

**EMPLOYEE**

- employee_id (PK)
- name
- email
- department_id (FK)
- photograph_path

**FACULTY_PROFILE**

- employee_id (PK, FK)
- faculty-specific attributes

### Relationship

- An Employee may or may not have a Faculty Profile.
- Every Faculty Profile must belong to exactly one Employee.
- An Employee record must exist before creating its Faculty Profile.

### Benefits

1. Avoids duplication of common employee information.
2. Provides a common employee identity.
3. Allows faculty-specific information to remain separate.
4. Supports shared salary and employee management.

### Status

Proposed – to be validated before SQL implementation.

## 3. Decision DB-002: Shared Department Entity

### Problem

Faculty and other university employees belong to university departments.

### Proposed Decision

Maintain one Department entity and reference it from Employee.

### Benefits

1. Avoids duplicate department records.
2. Centralizes department capacity and information.
3. Supports employee listing by department.

### Status

Proposed.

## 4. Decision DB-003: Shared Student Domain Entity

### Problem

Academic domains are referenced by multiple modules:

- Student admission.
- Student information.
- Course and academic operations.
- Placement eligibility.

### Proposed Decision

Maintain a single Student Domain entity and reuse it across the system.

### Benefits

1. Avoids duplicate domain information.
2. Provides consistent domain references.
3. Simplifies placement eligibility filtering.

### Status

Proposed.

## 5. Decision DB-004: Many-to-Many Relationships

### Proposed Decision

Represent many-to-many relationships using associative entities.

Examples:

| Entities | Associative Entity |
|---|---|
| Student and Course | Student Course Selection |
| Faculty and Course | Faculty Course Assignment |
| Course and Prerequisite Course | Course Prerequisite |
| Placement Offer and Domain | Placement Offer Domain |
| Placement Offer and Specialisation | Placement Offer Specialisation |
| Alumni and Organisation | Alumni Employment |

### Status

Proposed.

## 6. Decision DB-005: Historical Records

### Proposed Decision

Entities involving transactions and time-dependent relationships should be designed to preserve relevant history.

Examples:

- Student room allocations.
- Fee payments.
- Salary disbursements.
- Placement applications.
- Alumni employment.

Historical records should not be overwritten without considering their reporting and audit requirements.

### Status

Proposed – detailed retention rules remain open.

## 7. Pending Decisions

The following decisions still require detailed analysis:

1. Course selection across multiple semesters.
2. Course timetable and schedule modelling.
3. Course prerequisite constraints.
4. Grade calculation and semester-specific grading.
5. Hostel room capacity and allocation history.
6. Room swap approval and cancellation rules.
7. Student specialisation calculation.
8. Placement selection versus final placement.
9. Alumni employment dates and current employment status.
10. Salary structure and salary transaction history.

## 8. Next Step

Continue refining the database model, resolve pending design decisions, and update the ER diagram before defining the final PostgreSQL schema.