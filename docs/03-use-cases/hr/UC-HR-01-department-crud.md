# UC-HR-01: Department CRUD

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HR-01 |
| Use Case Name | Department CRUD |
| Module | Human Resource Management |
| Primary Actor | Authorized Employee (provisional; exact actor not specified in original requirements) |
| Source Requirement | FR-HR-01 |
| Priority | High |

## 2. Description

This use case describes how an authorized employee manages university departments through CRUD operations.

The system allows the employee to create, view, update and delete department records.

Each department must have a defined employee capacity.

When the employee selects a particular department, the system displays all employees associated with that department.

Examples of departments include Administration and Accounts.

## 3. Preconditions

1. The user must have access to the Human Resource Management module.
2. The user must be authorized to perform department management operations.

*Note: Authorization details are assumptions for the workflow and must be finalized during security design.*

## 4. Main Flow

### A. Create Department

1. The authorized employee opens the HR module.
2. The employee selects the Department Management option.
3. The system displays the existing departments.
4. The employee selects the Create Department option.
5. The system displays a department creation form.
6. The employee enters the department details, including department name and capacity.
7. The employee submits the form.
8. The system validates the entered information.
9. The system creates the department record.
10. The system displays a success message.

### B. View Departments

1. The employee opens Department Management.
2. The system retrieves the registered departments.
3. The system displays the department list.
4. The employee can select a department to view its details.

### C. Update Department

1. The employee selects an existing department.
2. The system displays its current details.
3. The employee selects the Update option.
4. The employee modifies the required information.
5. The employee submits the changes.
6. The system validates the updated information.
7. The system saves the changes.
8. The system displays a success message.

### D. Delete Department

1. The employee selects an existing department.
2. The employee selects the Delete option.
3. The system requests confirmation.
4. The employee confirms the deletion.
5. The system deletes the department record.
6. The system displays a success message.

### E. View Employees in a Department

1. The employee opens the department list.
2. The employee selects a particular department.
3. The system retrieves all employees associated with that department.
4. The system displays the employee list.

## 5. Information Maintained

| Information | Description |
|---|---|
| Department Name | Name of the university department |
| Department Capacity | Defined employee capacity of the department |
| Associated Employees | Employees belonging to the selected department |

*Note: The original requirements explicitly mention department capacity and associated employees. Other department fields are not yet specified.*

## 6. Business Rules

1. The system must support Create, Read, Update and Delete operations for university departments.
2. Every department must have a defined employee capacity.
3. Selecting a department must display all employees associated with that department.
4. Department examples include Administration and Accounts.

## 7. Alternative Flows

### A1: No Departments Available

1. The employee opens Department Management.
2. The system finds no registered departments.
3. The system displays an appropriate message.
4. The employee may proceed to create a department.

### A2: Department Has No Employees

1. The employee selects a department.
2. The system finds no employees associated with it.
3. The system displays an appropriate message indicating that no employees are currently associated with the department.

## 8. Exception Flows

### E1: Invalid Department Information

1. The employee submits department information.
2. The system detects invalid or missing information.
3. The system displays validation errors.
4. The department is not created or updated.

### E2: Department Retrieval Failure

1. The employee requests the department list.
2. The system encounters an error while retrieving department records.
3. The system displays an appropriate error message.

### E3: Department Deletion Failure

1. The employee requests department deletion.
2. The system encounters an error while deleting the department.
3. The system displays an appropriate error message.

## 9. Postconditions

### Success

- The department record is created, viewed, updated or deleted according to the selected operation.
- The employee can view employees associated with a selected department.

### Failure

- The requested operation is not reported as successfully completed.
- Existing department information remains unchanged when an update or deletion fails.

## 10. Open Questions

1. Which specific employee role is authorized to manage departments?
2. Can a department be deleted if employees are currently assigned to it?
3. Can department capacity be reduced below the current number of employees?
4. Should department names be unique?
5. Should the system maintain a history of department updates and deletions?
6. What additional department details, if any, should be maintained?

These questions must be clarified during detailed system design.