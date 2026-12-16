# UC-ACC-02: Fee Details Management

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ACC-02 |
| Use Case Name | Fee Details Management |
| Module | Accounts |
| Primary Actor | Accounts Department Employee |
| Goal | To allow authorized Accounts Department Employees to create, view, modify, and delete student fee records. |
| Priority | High |

## 2. Description

This use case describes how an Accounts Department Employee manages fee details for students.

The system must support CRUD operations (Create, Read, Update, Delete) on student fee records.

An Accounts Department Employee can:
- Create fee records for an individual student.
- Create or assign fee records to all students belonging to a selected academic domain.
- View existing fee details.
- Modify existing fee details.
- Delete fee details.

**Example:**

Suppose the Accounts Department needs to assign a fee of ₹50,000 to students belonging to the M.Tech CSE domain.

The employee selects the M.Tech CSE domain and assigns the fee. The system applies the fee record to all students belonging to that domain.

Alternatively, the employee can create a fee record for one specific student without applying it to the entire domain.

## 3. Preconditions

1. The Accounts Department Employee must have a registered account.
2. The employee must be logged in.
3. The employee must have authorization to manage student fee records.
4. Student records must exist in the system.
5. Academic domain records must exist if the employee wants to assign fees by domain.

## 4. Main Flow

### 4.1 Create Fee Record for an Individual Student

1. The Accounts Department Employee logs in.
2. The employee navigates to the Fee Details Management section.
3. The employee selects the option to create a fee record.
4. The system displays the available students.
5. The employee selects an individual student.
6. The employee enters the required fee details.
7. The employee submits the fee record.
8. The system validates the entered information.
9. The system creates the fee record and associates it with the selected student.
10. The system displays a success message.

### 4.2 Assign Fee Records to All Students in a Domain

1. The Accounts Department Employee logs in.
2. The employee navigates to the Fee Details Management section.
3. The employee selects the option to create fee records for a domain.
4. The system displays the available academic domains.
5. The employee selects a domain.
6. The system identifies all students belonging to that domain.
7. The employee enters the required fee details.
8. The employee submits the fee assignment.
9. The system validates the information.
10. The system creates the corresponding fee records for all students belonging to the selected domain.
11. The system displays a confirmation message.

### 4.3 View Fee Details

1. The employee opens the Fee Details Management section.
2. The employee searches for or selects a student or academic domain.
3. The system retrieves the corresponding fee records.
4. The system displays the available fee details.

### 4.4 Modify Fee Details

1. The employee searches for an existing fee record.
2. The system displays the selected fee details.
3. The employee modifies the required information.
4. The employee submits the changes.
5. The system validates the updated information.
6. The system saves the modifications.
7. The system displays a success message.

### 4.5 Delete Fee Details

1. The employee searches for an existing fee record.
2. The system displays the selected fee details.
3. The employee selects the delete option.
4. The system requests confirmation.
5. The employee confirms the deletion.
6. The system deletes the selected fee record.
7. The system displays a confirmation message.

## 5. Business Rules

1. Only an authorized Accounts Department Employee can manage student fee records.
2. The system must support creating fee records for individual students.
3. The system must support assigning fee records to all students belonging to a selected academic domain.
4. The system must support viewing existing fee records.
5. The system must support modifying existing fee details.
6. The system must support deleting fee details.
7. When fees are assigned to a domain, all students belonging to that selected domain must be included in the assignment.

## 6. Alternative Flows

### 6.1 No Students Found in the Selected Domain

1. The employee selects an academic domain.
2. The system searches for students belonging to that domain.
3. If no students are found, the system displays an appropriate message.
4. No fee records are created.

### 6.2 Employee Cancels Fee Creation

1. The employee starts creating a fee record.
2. The employee decides to cancel the operation.
3. The system discards the unsaved information.
4. No new fee record is created.

### 6.3 Employee Cancels Deletion

1. The employee selects an existing fee record.
2. The employee chooses the delete option.
3. The system requests confirmation.
4. The employee cancels the deletion.
5. The existing fee record remains unchanged.

## 7. Exception Flows

1. **Student Not Found:** If the selected student does not exist, the system displays an error message.
2. **Domain Not Found:** If the selected academic domain does not exist, the system cannot proceed with domain-based fee assignment.
3. **Invalid Fee Details:** If the entered fee information is invalid, the system displays validation errors.
4. **Unauthorized Access:** If an unauthorized user attempts to manage fee records, the system denies access.
5. **Database Operation Failure:** If the system fails to save, update, or delete a fee record, it displays an appropriate error message and avoids reporting the operation as successful.

## 8. Postconditions

### On Successful Creation

1. A new fee record is created.
2. The fee record is associated with the selected student or students belonging to the selected domain.

### On Successful Modification

1. The selected fee record is updated.
2. The updated details are available for subsequent viewing.

### On Successful Deletion

1. The selected fee record is deleted.
2. The deleted record is no longer available as an active fee record.

### On Successful Viewing

1. The requested fee details are displayed to the employee.
2. No data is modified.

## 9. Open Questions

The following details are not specified in the original requirement and need to be clarified during system design:

1. What information should each fee record contain? For example, fee category, academic year, semester, amount, and due date.
2. Should domain-based fee assignment create separate fee records for every student or maintain a common domain-level fee definition?
3. What should happen if a new student joins a domain after fees have already been assigned to that domain?
4. Can an employee modify or delete a fee record after a student has made partial payments?
5. Should deletion be permanent or should the system maintain a record of deleted fee details?
6. Should the system prevent duplicate fee assignments for the same student and academic period?
7. Should fee modifications affect existing student bills or only future bills?

These questions will remain open until the corresponding business requirements are confirmed.