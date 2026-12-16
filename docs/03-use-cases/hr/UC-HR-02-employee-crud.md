# UC-HR-02: Employee CRUD

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HR-02 |
| Use Case Name | Employee CRUD |
| Module | Human Resource Management |
| Primary Actor | HR / Authorized Employee |
| Source Requirement | FR-HR-02 |
| Priority | High |

## 2. Description

This use case describes how an authorized employee manages university employee records.

The system allows authorized employees to register employees and modify their information.

During registration, the system collects employee details, photograph and department assignment.

The department must be selected from a dropdown list. Before assigning an employee, the system must check whether the selected department has available capacity.

The system must assign a unique employee ID.

Authorized employees must also be able to modify employee information, including employee ID, photograph and department.

## 3. Preconditions

1. The user must be logged in to the ERP system.
2. The user must be authorized to access Employee Management.
3. Departments must already be registered in the system so that they can be selected during employee registration.

*Note: The third condition is a workflow dependency inferred from the department dropdown requirement.*

## 4. Main Flow

### A. Employee Registration

1. The authorized employee logs in to the ERP system.
2. The employee opens the Human Resource Management module.
3. The employee selects Employee Management.
4. The system displays the existing employee records.
5. The employee selects the Register Employee option.
6. The system displays an employee registration form.
7. The authorized employee enters the employee details.
8. The authorized employee uploads the employee photograph.
9. The system allows the employee to select a department from a dropdown list.
10. The authorized employee selects the required department.
11. The system checks the selected department's employee capacity.
12. If capacity is available, the system proceeds with registration.
13. The system assigns a unique employee ID.
14. The system saves the employee information.
15. The system stores the photograph without saving it directly as a database BLOB.
16. The system displays a successful registration message.

### B. View Employees

1. The authorized employee opens Employee Management.
2. The system retrieves the registered employee records.
3. The system displays the employee list.
4. The authorized employee selects an employee to view their details.

### C. Modify Employee Details

1. The authorized employee opens Employee Management.
2. The authorized employee selects an existing employee.
3. The system displays the employee's current information.
4. The authorized employee selects the Modify option.
5. The authorized employee modifies the required information.
6. The authorized employee can modify:
   - Personal and other employee details.
   - Employee ID.
   - Photograph.
   - Department assignment.
7. If the department assignment is changed, the system checks the capacity of the newly selected department.
8. The authorized employee submits the changes.
9. The system validates the updated information.
10. The system saves the modifications.
11. The system updates the relevant referenced records.
12. The system displays a successful update message.

### D. Delete Employee

*Note: The original requirements explicitly mention registration and modification but do not explicitly specify employee deletion. This flow is included as a proposed extension of the CRUD title and requires confirmation.*

1. The authorized employee selects an existing employee.
2. The authorized employee selects the Delete option.
3. The system requests confirmation.
4. The authorized employee confirms the deletion.
5. The system processes the deletion according to the defined employee-record retention rules.
6. The system displays the operation result.

## 5. Information Maintained

| Information | Description |
|---|---|
| Employee Details | Personal and other employee information |
| Photograph | Employee photograph; must not be stored as a database BLOB |
| Department | Department selected from the available department list |
| Employee ID | Unique identifier assigned to the employee |

*Note: The original requirements do not specify the complete list of employee fields.*

## 6. Business Rules

1. The system must collect employee details during registration.
2. The system must collect an employee photograph.
3. Employee photographs must not be stored directly as database BLOBs.
4. The department must be selected from a dropdown list.
5. The system must check department capacity before assigning an employee.
6. Every employee must have a unique employee ID.
7. Authorized employees must be able to modify employee details.
8. Employee ID, photograph and department assignment must also be modifiable.
9. Changes must be reflected in the relevant referenced records.

## 7. Alternative Flows

### A1: Department Capacity Is Full

1. The authorized employee selects a department.
2. The system checks the department's employee capacity.
3. The system determines that the department has reached its capacity.
4. The system displays an appropriate message.
5. The employee cannot be assigned to that department through this registration operation.
6. The authorized employee may select another department.

### A2: No Departments Available

1. The authorized employee opens the employee registration form.
2. The system finds no available departments.
3. The system informs the authorized employee.
4. Employee registration cannot proceed with a department assignment.

### A3: Department Changed During Modification

1. The authorized employee modifies an existing employee's details.
2. The authorized employee selects a different department.
3. The system checks the capacity of the newly selected department.
4. If capacity is available, the system saves the department change.
5. The system updates the relevant referenced records.

## 8. Exception Flows

### E1: Invalid Employee Information

1. The authorized employee submits employee information.
2. The system detects missing or invalid information.
3. The system displays validation errors.
4. The employee record is not created or updated.

### E2: Duplicate Employee ID

1. The system attempts to assign or save an employee ID.
2. The system detects that the ID is already assigned to another employee.
3. The system rejects the duplicate ID.
4. The system requests a unique employee ID.

### E3: Employee Information Retrieval Failure

1. The authorized employee requests an employee record.
2. The system encounters an error while retrieving the information.
3. The system displays an appropriate error message.

### E4: Employee Information Update Failure

1. The authorized employee submits modified employee details.
2. The system encounters an error while saving the changes.
3. The system displays an appropriate error message.
4. The system must not report the update as successful.

## 9. Postconditions

### Success

- A new employee record is registered, or an existing employee record is modified.
- A unique employee ID is assigned.
- The employee is associated with the selected department.
- The employee photograph is stored without using a database BLOB.
- Relevant referenced records are updated when required.

### Failure

- The employee registration or modification is not reported as successful.
- Existing employee information remains unchanged when an update fails.

## 10. Open Questions

1. Which employee roles are authorized to register and modify employee records?
2. Which specific employee details must be collected during registration?
3. Should the employee ID be automatically generated or manually assigned?
4. What should happen if an employee's department is already at full capacity?
5. Can an employee be deleted, or should the employee record be deactivated instead?
6. What should happen to an employee's historical salary records if their details are modified or their record is deactivated?
7. Where should employee photographs be stored if they are not stored as database BLOBs?
8. Should employee ID changes update every historical and referenced record?

These questions must be clarified during detailed system design.