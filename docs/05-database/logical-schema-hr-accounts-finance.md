# CampusSphere – HR, Accounts and Financial Module Logical Schema

**Document ID:** DB-012  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the proposed logical database schema for the HR, Accounts and Financial modules of CampusSphere.

It covers:

- Department management.
- Student fee bills.
- Student fee payments and instalments.
- Employee salary details.
- Salary disbursement transactions.

The schema is based on the functional requirements, use-case specifications, consolidated ERD and financial data design.

## 2. Department

### Table: DEPARTMENT

Stores institutional departments such as Administration, Accounts, HR and academic departments.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| department_id | BIGINT | PK, Identity | Unique department identifier |
| department_name | VARCHAR(120) | NOT NULL, UNIQUE | Department name |
| capacity | INTEGER | NOT NULL | Maximum employee capacity |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Proposed Constraints

- Department name must be unique.
- Department capacity must be greater than zero.

### Relationship

One department can contain multiple employees.

The `EMPLOYEE.department_id` foreign key references `DEPARTMENT.department_id`.

Department capacity must be checked when registering or transferring employees.

## 3. Student Bill

### Table: STUDENT_BILL

Stores fee bills generated for students.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| bill_id | BIGINT | PK, Identity | Unique bill identifier |
| student_id | BIGINT | FK, NOT NULL | References STUDENT |
| total_amount | NUMERIC(12,2) | NOT NULL | Total bill amount |
| outstanding_amount | NUMERIC(12,2) | NOT NULL | Remaining amount to be paid |
| bill_date | DATE | NOT NULL | Bill generation date |
| due_date | DATE | NULL | Payment due date |
| status | VARCHAR(30) | NOT NULL | Bill payment status |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`student_id` references `STUDENT(student_id)`.

### Proposed Constraints

- Total amount must be greater than or equal to zero.
- Outstanding amount must be between zero and total amount.
- Bill status must use approved values.

Proposed statuses:

- UNPAID
- PARTIALLY_PAID
- PAID

### Business Rules

1. A student can have multiple fee bills.
2. A bill can be paid in multiple instalments.
3. The system must maintain the outstanding amount.
4. A fully paid bill should have an outstanding amount of zero.
5. Students must be able to view due and paid bills.

## 4. Fee Payment

### Table: FEE_PAYMENT

Stores individual payment transactions against student bills.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| payment_id | BIGINT | PK, Identity | Unique payment identifier |
| bill_id | BIGINT | FK, NOT NULL | References STUDENT_BILL |
| amount | NUMERIC(12,2) | NOT NULL | Payment amount |
| payment_date | TIMESTAMP | NOT NULL | Payment date and time |
| payment_reference | VARCHAR(100) | NULL, UNIQUE | Payment reference |
| payment_method | VARCHAR(30) | NULL | Payment method |
| status | VARCHAR(30) | NOT NULL | Payment status |
| created_at | TIMESTAMP | NOT NULL | Record creation time |

### Foreign Key

`bill_id` references `STUDENT_BILL(bill_id)`.

### Proposed Constraints

- Payment amount must be greater than zero.
- Payment reference must be unique when provided.
- Payment status must use approved values.

Proposed statuses:

- SUCCESS
- FAILED
- PENDING

### Business Rules

1. A bill can have multiple successful payment transactions.
2. Each payment transaction belongs to one bill.
3. Successful payments reduce the bill's outstanding amount.
4. Failed and pending payments must not reduce the outstanding amount.
5. A payment must not exceed the outstanding amount.
6. Payment history must be preserved.
7. The system should support downloading payment receipts.

### Transaction Consideration

Payment recording and outstanding balance updates should occur consistently.

The application should use a database transaction to:

1. Validate the outstanding amount.
2. Record the payment.
3. Update the outstanding amount.
4. Update the bill status.

Concurrent payment attempts must be handled safely to prevent overpayment.

## 5. Employee Salary

### Table: EMPLOYEE_SALARY

Stores salary information and salary revision history for employees.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| salary_id | BIGINT | PK, Identity | Unique salary record identifier |
| employee_id | BIGINT | FK, NOT NULL | References EMPLOYEE |
| salary_amount | NUMERIC(12,2) | NOT NULL | Salary amount |
| effective_from | DATE | NOT NULL | Salary effective start date |
| effective_to | DATE | NULL | Salary effective end date |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`employee_id` references `EMPLOYEE(employee_id)`.

### Proposed Constraints

- Salary amount must be greater than or equal to zero.
- Effective end date must not be earlier than effective start date.
- Salary revision history should be preserved.

### Business Rules

1. An employee can have multiple salary records over time.
2. Each salary record belongs to one employee.
3. Salary changes should create a new historical record rather than overwrite previous salary information.
4. The system should be able to identify the applicable salary record for a particular date.

The exact salary components and revision rules remain subject to confirmation.

## 6. Salary Disbursement

### Table: SALARY_DISBURSEMENT

Stores salary payment transactions.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| disbursement_id | BIGINT | PK, Identity | Unique disbursement identifier |
| salary_id | BIGINT | FK, NOT NULL | References EMPLOYEE_SALARY |
| amount | NUMERIC(12,2) | NOT NULL | Amount disbursed |
| disbursement_date | DATE | NOT NULL | Disbursement date |
| payment_reference | VARCHAR(100) | NULL, UNIQUE | Payment reference |
| payment_period | VARCHAR(7) | NOT NULL | Salary month in YYYY-MM format |
| status | VARCHAR(30) | NOT NULL | Disbursement status |
| created_at | TIMESTAMP | NOT NULL | Record creation time |

### Foreign Key

`salary_id` references `EMPLOYEE_SALARY(salary_id)`.

### Proposed Constraints

- Disbursement amount must be greater than zero.
- Payment reference must be unique when provided.
- Payment period must represent a valid year and month.
- Disbursement status must use approved values.

Proposed statuses:

- PENDING
- SUCCESS
- FAILED

### Business Rules

1. One salary record can have multiple disbursement transactions.
2. Each disbursement belongs to one salary record.
3. The system must preserve salary disbursement history.
4. Authorized Accounts employees can disburse salaries.
5. An Accounts employee cannot disburse their own salary according to the original requirement.
6. Employees must be able to view salary and disbursement history.
7. Monthly salary slips should be downloadable.

The exact salary payment calculation and whether multiple payments are permitted for the same employee and period require confirmation.

## 7. Relationships Summary

| Parent Entity | Child Entity | Relationship | Description |
|---|---|---|---|
| DEPARTMENT | EMPLOYEE | 1:N | Department contains employees |
| STUDENT | STUDENT_BILL | 1:N | Student receives multiple bills |
| STUDENT_BILL | FEE_PAYMENT | 1:N | Bill can have multiple instalments |
| EMPLOYEE | EMPLOYEE_SALARY | 1:N | Employee has salary records over time |
| EMPLOYEE_SALARY | SALARY_DISBURSEMENT | 1:N | Salary record has payment transactions |

## 8. Important Indexes

| Table | Column(s) | Purpose |
|---|---|---|
| EMPLOYEE | department_id | Retrieve employees by department |
| STUDENT_BILL | student_id | Retrieve student bills |
| STUDENT_BILL | status | Filter unpaid and partially paid bills |
| FEE_PAYMENT | bill_id | Retrieve payment history |
| FEE_PAYMENT | payment_date | Search payment transactions by date |
| EMPLOYEE_SALARY | employee_id | Retrieve employee salary history |
| SALARY_DISBURSEMENT | salary_id | Retrieve salary disbursements |
| SALARY_DISBURSEMENT | payment_period | Retrieve monthly salary transactions |

Primary keys and unique constraints automatically create supporting indexes in PostgreSQL.

Additional indexes should be finalized after query analysis.

## 9. Pending Design Decisions

1. Should fee bills be generated individually or in bulk for all students in a domain?
2. Can an Accounts employee modify an already generated bill?
3. How should overpayment attempts be handled?
4. Should failed payment transactions be retained?
5. Which payment methods should be supported?
6. Should salary contain separate components such as basic pay and allowances?
7. Can salary be revised multiple times during a month?
8. Can an employee receive multiple salary disbursements for the same payment period?
9. How should salary slips represent salary components and deductions?
10. What should happen to salary history when an employee leaves the institution?
11. Should department capacity be calculated from active employees only?

## 10. Conclusion

This document defines the proposed logical schema for HR, Accounts and Financial Management.

The design separates department, employee, bill, payment, salary and disbursement information.

It supports student fee instalments, payment history, employee salary revisions and salary disbursement history.

The remaining business decisions must be resolved before physical PostgreSQL schema implementation.