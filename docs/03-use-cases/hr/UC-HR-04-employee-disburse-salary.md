# UC-HR-04: Employee Disburse Salary

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HR-04 |
| Use Case Name | Employee Disburse Salary |
| Module | Human Resource Management |
| Primary Actor | Accounts Department Employee |
| Source Requirement | FR-HR-04 |
| Priority | High |

## 2. Description

This use case describes how an employee of the Accounts Department manages and disburses salaries to university employees.

The Accounts Department Employee must log in to the ERP system.

The system allows the authorized employee to modify salary details and disburse salaries.

Salary disbursement can be performed for:
- A single employee.
- A selected group of employees.

The logged-in Accounts Department Employee must not be included in the salary disbursement selection.

## 3. Preconditions

1. The Accounts Department Employee must be logged in to the ERP system.
2. The logged-in user must be authorized to perform employee salary disbursement.
3. Employee records must be available in the system.
4. Salary information must be available or entered before disbursement.

*Note: Preconditions 2–4 are workflow assumptions that require confirmation during detailed design.*

## 4. Main Flow

### A. Access Employee Salary Management

1. The Accounts Department Employee logs in to the ERP system.
2. The system authenticates the employee.
3. The employee opens the Human Resource Management module.
4. The employee selects the Employee Salary Disbursement option.
5. The system displays the available employee records and salary management options.

### B. Modify Employee Salary Details

1. The Accounts Department Employee selects an employee.
2. The system retrieves the selected employee's salary details.
3. The system displays the current salary information.
4. The Accounts Department Employee modifies the required salary details.
5. The employee submits the updated salary information.
6. The system validates the submitted information.
7. The system saves the modified salary details.
8. The system displays a successful update message.

### C. Disburse Salary to a Single Employee

1. The Accounts Department Employee selects the single employee disbursement option.
2. The system displays the list of eligible employees.
3. The logged-in Accounts Department Employee is excluded from the selection.
4. The Accounts Department Employee selects one employee.
5. The system retrieves the selected employee's salary information.
6. The Accounts Department Employee initiates salary disbursement.
7. The system processes the salary disbursement.
8. The system records the disbursement details.
9. The system displays the result of the operation.

### D. Disburse Salary to Multiple Employees

1. The Accounts Department Employee selects the multiple employee disbursement option.
2. The system displays the list of eligible employees.
3. The logged-in Accounts Department Employee is excluded from the selection.
4. The Accounts Department Employee selects multiple employees.
5. The system retrieves the salary information of the selected employees.
6. The Accounts Department Employee initiates salary disbursement.
7. The system processes salary disbursement for the selected employees.
8. The system records the disbursement details.
9. The system displays the result of the operation.

## 5. Information Maintained

| Information | Description |
|---|---|
| Employee Details | Information identifying the employee receiving salary |
| Salary Details | Salary information associated with the employee |
| Disbursement Details | Information about the salary payment |
| Selected Employees | One or multiple employees selected for disbursement |
| Logged-in Employee | Accounts Department Employee performing the operation |

*Note: The original requirements do not specify the exact salary components or disbursement record fields.*

## 6. Business Rules

1. Only an authorized Accounts Department Employee can perform employee salary disbursement.
2. The system must allow modification of employee salary details.
3. The system must support salary disbursement for a single employee.
4. The system must support salary disbursement for a selected group of employees.
5. The logged-in Accounts Department Employee must not be included in the salary disbursement selection.
6. The system must record salary disbursement information.

*Note: Rule 6 describes a proposed system-recording requirement to support salary history and requires confirmation during detailed design.*

## 7. Alternative Flows

### A1: No Employees Available

1. The Accounts Department Employee opens the salary disbursement section.
2. The system finds no eligible employees.
3. The system displays an appropriate message.
4. Salary disbursement cannot proceed.

### A2: No Employee Selected

1. The Accounts Department Employee opens the salary disbursement section.
2. The employee does not select any recipient.
3. The system does not initiate salary disbursement.
4. The system requests the employee to select at least one recipient.

### A3: Logged-in Employee Appears in the Selection

1. The system prepares the list of employees eligible for salary disbursement.
2. The system excludes the logged-in Accounts Department Employee.
3. The logged-in employee cannot be selected as a salary recipient.

## 8. Exception Flows

### E1: Invalid Salary Information

1. The Accounts Department Employee modifies salary information.
2. The system detects invalid or incomplete information.
3. The system displays validation errors.
4. The salary details are not updated.

### E2: Salary Update Failure

1. The Accounts Department Employee submits modified salary details.
2. The system encounters an error while saving the changes.
3. The system displays an appropriate error message.
4. The system does not report the update as successful.

### E3: Salary Disbursement Failure

1. The Accounts Department Employee initiates salary disbursement.
2. The system encounters an error while processing the disbursement.
3. The system displays an appropriate error message.
4. The system does not report the failed disbursement as successful.

### E4: Employee Information Retrieval Failure

1. The Accounts Department Employee requests employee salary information.
2. The system encounters an error while retrieving the records.
3. The system displays an appropriate error message.

## 9. Postconditions

### Success

- Employee salary details are modified when an update is requested.
- Salary is disbursed to the selected employee or group of employees.
- Disbursement information is recorded.

### Failure

- The requested salary modification or disbursement is not reported as successful.
- The system displays an appropriate error message.
- Failed disbursements must not be represented as completed payments.

## 10. Open Questions

1. Which salary components can the Accounts Department Employee modify?
2. Does salary disbursement require approval from another authorized employee?
3. Should the system support partial success when disbursing salaries to multiple employees?
4. What payment methods will be supported?
5. Should the system generate a salary disbursement report?
6. How should the system handle duplicate disbursement requests for the same employee and salary period?
7. Should failed disbursements be retried automatically or manually?
8. Should salary disbursement records be linked to the employee salary history?

These questions must be clarified during detailed system design.