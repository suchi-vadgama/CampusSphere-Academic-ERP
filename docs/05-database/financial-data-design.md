# DB-008: Accounts and Salary Database Design

## 1. Purpose

This document describes the proposed database design for student fee management and employee salary management in CampusSphere.

It covers:

- Student fee bill generation and management.
- Instalment-based fee payments.
- Student payment history.
- Employee salary information.
- Salary disbursement and history.

## 2. Requirement References

### Student Accounts
- UC-ACC-01: Student Fee Payment
- UC-ACC-02: Fee Details Management
- UC-ACC-03: Student View Bill History

### Employee Salary
- UC-HR-03: Employee View Salary History
- UC-HR-04: Employee Disburse Salary
- UC-ACC-04: Faculty Salary Disbursement
- UC-FAC-05: Faculty View Salary History

## 3. Proposed Entities

### 3.1 STUDENT_BILL

Stores fee bills generated for individual students.

| Attribute | Description |
|---|---|
| bill_id (PK) | Unique bill identifier |
| student_id (FK) | References STUDENT |
| bill_amount | Total amount of the bill |
| due_date | Payment due date |
| bill_status | Pending, Partially Paid or Paid |
| created_at | Bill creation timestamp |

A student can have multiple bills.

### 3.2 FEE_PAYMENT

Stores individual payments made against a student bill.

| Attribute | Description |
|---|---|
| payment_id (PK) | Unique payment identifier |
| bill_id (FK) | References STUDENT_BILL |
| payment_amount | Amount paid in this transaction |
| payment_date | Date and time of payment |
| payment_method | Payment method |
| transaction_reference | External payment reference, if applicable |
| payment_status | Payment status |

One bill can have multiple payment records because students can pay in instalments.

### 3.3 EMPLOYEE

Stores common information about employees.

| Attribute | Description |
|---|---|
| employee_id (PK) | Unique employee identifier |
| department_id (FK) | References DEPARTMENT |
| employee_name | Employee name |
| email | Employee email |
| phone | Contact number |
| photo_path | Photograph file path or URL |

Faculty members are also employees. The existing employee/faculty relationship design should be retained rather than creating unrelated duplicate employee records.

### 3.4 EMPLOYEE_SALARY

Stores salary details applicable to an employee.

| Attribute | Description |
|---|---|
| salary_id (PK) | Unique salary record identifier |
| employee_id (FK) | References EMPLOYEE |
| basic_salary | Basic salary amount |
| allowances | Additional allowances |
| deductions | Salary deductions |
| effective_from | Date from which salary details apply |
| effective_to | Date until which salary details apply; nullable for current details |

This entity separates salary information from individual disbursement transactions.

### 3.5 SALARY_DISBURSEMENT

Stores individual salary disbursement records.

| Attribute | Description |
|---|---|
| disbursement_id (PK) | Unique disbursement identifier |
| employee_id (FK) | References EMPLOYEE |
| salary_id (FK) | References EMPLOYEE_SALARY |
| salary_month | Month for which salary is paid |
| gross_amount | Gross salary amount |
| deduction_amount | Total deductions |
| net_amount | Amount paid to employee |
| disbursement_date | Date of disbursement |
| disbursement_status | Disbursement status |
| payslip_path | Generated salary slip file path or URL |

Salary history can be displayed using the disbursement records.

## 4. Relationships

| Relationship | Cardinality |
|---|---|
| STUDENT to STUDENT_BILL | One-to-Many |
| STUDENT_BILL to FEE_PAYMENT | One-to-Many |
| DEPARTMENT to EMPLOYEE | One-to-Many |
| EMPLOYEE to EMPLOYEE_SALARY | One-to-Many over time |
| EMPLOYEE to SALARY_DISBURSEMENT | One-to-Many |
| EMPLOYEE_SALARY to SALARY_DISBURSEMENT | One-to-Many |

## 5. Student Fee Payment Workflow

1. Student logs in.
2. Student views outstanding fee bills.
3. Student selects a bill.
4. Student makes a payment.
5. System records the payment in FEE_PAYMENT.
6. System calculates the outstanding amount.
7. System updates the bill status:
   - Pending: No successful payment has been recorded.
   - Partially Paid: Some amount has been paid, but an outstanding balance remains.
   - Paid: The full bill amount has been paid.
8. Student can view payment history and download the receipt.

### Example

Bill amount: ₹60,000

| Instalment | Amount Paid | Outstanding Amount |
|---|---:|---:|
| Initial | ₹0 | ₹60,000 |
| First | ₹20,000 | ₹40,000 |
| Second | ₹15,000 | ₹25,000 |
| Third | ₹25,000 | ₹0 |

## 6. Salary Disbursement Workflow

1. Accounts employee logs in.
2. Accounts employee selects an employee or faculty member.
3. System retrieves the applicable salary details.
4. Accounts employee initiates salary disbursement.
5. System records the disbursement.
6. Employee can view salary history.
7. Employee can download the salary slip for a selected month.

The source requirements allow an Accounts employee to disburse salary for one or multiple employees, except themselves.

## 7. Business Rules

### Student Fee Management

- A student can have multiple fee bills.
- A bill can be paid in multiple instalments.
- Payment records must be associated with the relevant bill.
- Outstanding amount is calculated as bill amount minus successful payments.
- Payment history must retain individual instalment details.
- A receipt should be available for the relevant payment.

### Employee Salary Management

- Faculty members are also employees.
- Salary details and salary disbursement records must be stored separately.
- Salary history must be available to the employee.
- Salary slips should be downloadable for a selected month.
- Accounts employees cannot disburse their own salary according to the source requirement.

## 8. Important Database Constraints

Proposed constraints and validations:

- Primary keys for all entities.
- Foreign keys connecting bills to students and payments to bills.
- Foreign keys connecting salary records to employees.
- Positive bill, payment and salary amounts.
- Payment amount should not exceed the outstanding bill amount.
- A bill should not be marked Paid while an outstanding balance remains.
- Salary disbursement records should reference the applicable salary details.
- Prevent duplicate salary disbursements for the same employee and salary month, subject to the institution's payroll policy.

## 9. Open Design Questions

| ID | Question |
|---|---|
| TBD-FIN-01 | Can a student pay a bill after its due date? |
| TBD-FIN-02 | Can a student make an overpayment? |
| TBD-FIN-03 | What payment methods should be supported? |
| TBD-FIN-04 | Can a bill be modified after a partial payment? |
| TBD-FIN-05 | Should failed payments be retained in payment history? |
| TBD-FIN-06 | Which salary components are required: basic salary, allowances, deductions or others? |
| TBD-FIN-07 | Can salary be disbursed in multiple transactions for the same month? |
| TBD-FIN-08 | How should salary corrections or adjustments be recorded? |
| TBD-FIN-09 | What should happen if salary details change after a disbursement? |

These questions must be resolved before finalizing the database schema.

## 10. Design Status

**Status:** Proposed database design.

The entities and workflows are based on the Accounts, HR and Faculty use cases. Additional payment and payroll policies remain subject to the open design questions above.