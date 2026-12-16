# UC-PLC-01: Organisation Registration

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-01 |
| Use Case Name | Organisation Registration |
| Module | Alumni and Placement Management |
| Primary Actor | Outreach Department Employee |
| Related Requirement | FR-PLC-01 |
| Priority | High |

## 2. Description

This use case allows an Outreach Department Employee to register organisations in the CampusSphere system.

The organisation record includes organisation details, HR contact information, and address.

The system also allows authorized employees to view, search, modify, and delete organisation records.

These registered organisations can subsequently be selected when creating placement offers and recording alumni employment information.

## 3. Preconditions

1. The Outreach Department Employee must be authenticated.
2. The employee must have permission to manage organisation records.
3. The CampusSphere system must be available.

## 4. Main Flow

### A. Register a New Organisation

1. The Outreach Department Employee logs in to CampusSphere.
2. The employee navigates to the Organisation Management section.
3. The employee selects the option to register a new organisation.
4. The system displays the organisation registration form.
5. The employee enters the organisation details.
6. The employee enters the HR contact information.
7. The employee enters the organisation address.
8. The employee submits the form.
9. The system validates the submitted information.
10. The system saves the organisation record.
11. The system displays a success message.

### B. View and Search Organisations

1. The employee opens the Organisation Management section.
2. The system displays registered organisations.
3. The employee searches for an organisation.
4. The system displays matching organisation records.
5. The employee selects an organisation to view its details.

### C. Modify an Organisation

1. The employee searches for and selects an existing organisation.
2. The system displays its current information.
3. The employee modifies the required details.
4. The employee submits the changes.
5. The system validates and saves the updated information.
6. The system displays a confirmation message.

### D. Delete an Organisation

1. The employee searches for and selects an organisation.
2. The employee selects the delete option.
3. The system requests confirmation.
4. The employee confirms the deletion.
5. The system deletes the organisation record.
6. The system displays a confirmation message.

## 5. Business Rules

1. Only authorized Outreach Department Employees can manage organisation records.
2. Organisation information must include organisation details, HR contact information, and address.
3. Registered organisations must be available for selection in relevant Alumni and Placement workflows.
4. Organisation records must support viewing, searching, modification, and deletion.

## 6. Alternative Flows

### A1. Organisation Not Found

1. The employee searches for an organisation.
2. No matching record is found.
3. The system displays an appropriate message.
4. The employee may perform another search.

### A2. Employee Cancels Modification

1. The employee opens an existing organisation record.
2. The employee starts modifying its information.
3. The employee cancels the operation.
4. The system discards the unsaved changes.

### A3. Employee Cancels Deletion

1. The employee selects the delete option.
2. The system requests confirmation.
3. The employee cancels the operation.
4. The organisation record remains unchanged.

## 7. Exception Flows

### E1. Invalid Organisation Information

1. The employee submits incomplete or invalid information.
2. The system detects validation errors.
3. The system displays the relevant error messages.
4. The employee corrects the information and submits again.

### E2. Database Operation Failure

1. The employee submits an organisation registration or modification request.
2. The system encounters a database error.
3. The system displays an appropriate failure message.
4. The operation is not reported as successful.

### E3. Organisation Referenced by Other Records

1. The employee attempts to delete an organisation.
2. The organisation may already be referenced by placement offers or alumni employment records.
3. The system's deletion behaviour must follow the relationship and deletion policy defined during database design.

## 8. Postconditions

### Successful Registration
- A new organisation record is stored in the system.

### Successful Modification
- The organisation record contains the updated information.

### Successful Deletion
- The organisation record is deleted according to the system's deletion policy.

### View/Search
- The requested organisation information is displayed.

## 9. Open Questions

The following details are not explicitly defined in the original requirements and must be decided during detailed design:

1. What exact fields should be included under organisation details?
2. What HR contact fields are required (name, email, phone number, designation, etc.)?
3. Can one organisation have multiple HR contacts?
4. What should happen if an organisation is already associated with placement offers or alumni employment records and an employee attempts to delete it?
5. Should organisation names be unique?
6. Should deleted organisations be permanently removed or marked as inactive?

