# CampusSphere – Remaining Modules Logical Schema

**Document ID:** DB-012  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the remaining logical database tables for HR, Accounts, Hostel, Alumni and Placement modules.

Existing entities such as `EMPLOYEE`, `STUDENT`, `STUDENT_DOMAIN` and `COURSE_SPECIALISATION` are reused from DB-011.

## 2. HR Module

### DEPARTMENT

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| department_id | BIGINT | PK, Identity |
| department_name | VARCHAR(120) | NOT NULL, UNIQUE |
| capacity | INTEGER | NOT NULL, CHECK (capacity > 0) |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

`EMPLOYEE.department_id` references `DEPARTMENT.department_id`.

Employee details are already defined in DB-011.

## 3. Accounts and Finance Module

### STUDENT_BILL

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| bill_id | BIGINT | PK, Identity |
| student_id | BIGINT | FK, NOT NULL |
| total_amount | NUMERIC(12,2) | NOT NULL |
| outstanding_amount | NUMERIC(12,2) | NOT NULL |
| bill_date | DATE | NOT NULL |
| due_date | DATE | NULL |
| status | VARCHAR(30) | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |

### FEE_PAYMENT

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| payment_id | BIGINT | PK, Identity |
| bill_id | BIGINT | FK, NOT NULL |
| amount | NUMERIC(12,2) | NOT NULL |
| payment_date | TIMESTAMP | NOT NULL |
| payment_reference | VARCHAR(100) | UNIQUE, NULL |
| status | VARCHAR(30) | NOT NULL |

### EMPLOYEE_SALARY

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| salary_id | BIGINT | PK, Identity |
| employee_id | BIGINT | FK, NOT NULL |
| salary_amount | NUMERIC(12,2) | NOT NULL |
| effective_from | DATE | NOT NULL |
| effective_to | DATE | NULL |

### SALARY_DISBURSEMENT

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| disbursement_id | BIGINT | PK, Identity |
| salary_id | BIGINT | FK, NOT NULL |
| amount | NUMERIC(12,2) | NOT NULL |
| disbursement_date | DATE | NOT NULL |
| payment_period | VARCHAR(7) | NOT NULL |
| payment_reference | VARCHAR(100) | UNIQUE, NULL |
| status | VARCHAR(30) | NOT NULL |

### Relationships

- STUDENT 1:N STUDENT_BILL
- STUDENT_BILL 1:N FEE_PAYMENT
- EMPLOYEE 1:N EMPLOYEE_SALARY
- EMPLOYEE_SALARY 1:N SALARY_DISBURSEMENT

Payment and salary transactions must preserve historical records.

## 4. Hostel Module

### HOSTEL

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| hostel_id | BIGINT | PK, Identity |
| hostel_name | VARCHAR(120) | NOT NULL |

### HOSTEL_ROOM

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| room_id | BIGINT | PK, Identity |
| hostel_id | BIGINT | FK, NOT NULL |
| room_number | VARCHAR(30) | NOT NULL |
| floor | INTEGER | NOT NULL |
| capacity | INTEGER | NOT NULL |

Proposed unique constraint: `(hostel_id, room_number)`.

### ROOM_ALLOCATION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| allocation_id | BIGINT | PK, Identity |
| student_id | BIGINT | FK, NOT NULL |
| room_id | BIGINT | FK, NOT NULL |
| allocation_date | DATE | NOT NULL |
| allocation_end_date | DATE | NULL |
| status | VARCHAR(30) | NOT NULL |

### ROOM_SWAP_REQUEST

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| request_id | BIGINT | PK, Identity |
| requester_id | BIGINT | FK, NOT NULL |
| receiver_id | BIGINT | FK, NOT NULL |
| status | VARCHAR(30) | NOT NULL |
| request_date | TIMESTAMP | NOT NULL |
| response_date | TIMESTAMP | NULL |

### Relationships

- HOSTEL 1:N HOSTEL_ROOM
- STUDENT 1:N ROOM_ALLOCATION
- HOSTEL_ROOM 1:N ROOM_ALLOCATION
- STUDENT 1:N ROOM_SWAP_REQUEST as requester
- STUDENT 1:N ROOM_SWAP_REQUEST as receiver

Room allocation history must be preserved. Room capacity and concurrent allocation checks require transactional validation.

## 5. Alumni and Placement Module

### ORGANISATION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| organisation_id | BIGINT | PK, Identity |
| organisation_name | VARCHAR(150) | NOT NULL |
| hr_contact | VARCHAR(150) | NULL |
| address | TEXT | NULL |

### PLACEMENT_OFFER

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| offer_id | BIGINT | PK, Identity |
| organisation_id | BIGINT | FK, NOT NULL |
| minimum_grade | NUMERIC(5,2) | NULL |
| maximum_intake | INTEGER | NOT NULL |
| application_deadline | DATE | NULL |

### PLACEMENT_OFFER_DOMAIN

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| offer_id | BIGINT | PK, FK |
| domain_id | BIGINT | PK, FK |

Composite primary key: `(offer_id, domain_id)`.

### PLACEMENT_OFFER_SPECIALISATION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| offer_id | BIGINT | PK, FK |
| specialisation_id | BIGINT | PK, FK |

Composite primary key: `(offer_id, specialisation_id)`.

### PLACEMENT_APPLICATION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| application_id | BIGINT | PK, Identity |
| student_id | BIGINT | FK, NOT NULL |
| offer_id | BIGINT | FK, NOT NULL |
| cv_path | TEXT | NOT NULL |
| grade_snapshot | NUMERIC(5,2) | NULL |
| application_date | TIMESTAMP | NOT NULL |
| status | VARCHAR(30) | NOT NULL |

Proposed unique constraint: `(student_id, offer_id)` if only one application per student per offer is permitted.

### PLACEMENT_SELECTION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| selection_id | BIGINT | PK, Identity |
| application_id | BIGINT | FK, NOT NULL, UNIQUE |
| selected_at | TIMESTAMP | NOT NULL |
| selection_status | VARCHAR(30) | NOT NULL |

The selection references the application so that the selected student and offer can be identified.

### ALUMNI_PROFILE

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| alumni_id | BIGINT | PK, Identity |
| student_id | BIGINT | FK, UNIQUE, NULL |
| graduation_year | INTEGER | NOT NULL |
| contact_email | VARCHAR(150) | NULL |
| contact_phone | VARCHAR(20) | NULL |

### EDUCATIONAL_QUALIFICATION

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| qualification_id | BIGINT | PK, Identity |
| alumni_id | BIGINT | FK, NOT NULL |
| qualification_name | VARCHAR(150) | NOT NULL |
| institution_name | VARCHAR(150) | NULL |
| completion_year | INTEGER | NULL |

### ALUMNI_EMPLOYMENT

| Column | PostgreSQL Type | Constraints |
|---|---|---|
| employment_id | BIGINT | PK, Identity |
| alumni_id | BIGINT | FK, NOT NULL |
| organisation_id | BIGINT | FK, NOT NULL |
| position_title | VARCHAR(150) | NOT NULL |
| start_date | DATE | NULL |
| end_date | DATE | NULL |

A null `end_date` represents current employment.

## 6. Important Pending Decisions

1. Salary components and multiple disbursements per month.
2. Fee payment methods and failed-payment handling.
3. Hostel room capacity and concurrent allocation rules.
4. Room swap cancellation and approval rules.
5. Placement selection versus final placement.
6. Placement grade calculation and historical snapshots.
7. Alumni identity matching with existing student records.

## 7. Conclusion

This document completes the proposed column-level logical schema for the remaining CampusSphere modules.

Together, DB-011 and DB-012 cover the proposed database entities.

The next step is to validate foreign keys and constraints, then prepare the PostgreSQL SQL scripts.