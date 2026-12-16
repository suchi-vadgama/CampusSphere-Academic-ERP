# UC-FAC-02: Faculty Details Modification

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-FAC-02 |
| Use Case Name | Faculty Details Modification |
| Module | Faculty Management |
| Primary Actor | Admin Department Employee |
| Source Requirement | FR-FAC-02 |
| Priority | High |

## 2. Description

This use case describes how an Admin Department Employee modifies the details of an existing faculty member.

The employee can modify faculty personal details, employee ID, photograph and assigned courses.

Any changes to faculty information must be reflected in the relevant referenced records and tables.

## 3. Preconditions

1. The Admin Department Employee must be logged in.
2. The employee must have permission to modify faculty details.
3. The faculty member whose details are to be modified must already exist in the system.

*Note: Authorisation and record availability are workflow assumptions.*

## 4. Main Flow

1. The Admin Department Employee logs in to the ERP system.
2. The employee navigates to the Faculty Management module.
3. The employee selects the Faculty Details Modification option.
4. The system displays the registered faculty members.
5. The employee selects a particular faculty member.
6. The system displays the existing faculty details.
7. The employee modifies the required personal details.
8. The employee modifies the employee ID if required.
9. The employee updates the faculty photograph if required.
10. The employee modifies the assigned courses using the available course dropdown.
11. The employee submits the updated information.
12. The system validates the submitted changes.
13. The system updates the faculty information.
14. The system updates all relevant referenced records and tables.
15. The system displays a successful update message.

## 5. Modifiable Faculty Information

| Field | Description |
|---|---|
| Personal Details | Existing faculty personal information |
| Employee ID | Faculty member's unique employee identifier |
| Photograph | Updated faculty photograph |
| Assigned Courses | Courses assigned to the faculty member |

## 6. Business Rules

1. Only an authorised Admin Department Employee can modify faculty information.
2. Faculty personal details must be modifiable.
3. Employee ID must be modifiable.
4. Faculty photograph must be modifiable.
5. Assigned courses must be modifiable using the course dropdown.
6. Changes must be reflected in relevant referenced records and tables.

## 7. Alternative Flows

### A1: Faculty Member Not Found

1. The employee opens the Faculty Details Modification section.
2. The system finds no matching faculty member.
3. The system displays an appropriate message.
4. No modification is performed.

### A2: Employee Cancels Modification

1. The employee opens the faculty details.
2. The employee starts modifying the information.
3. The employee cancels the operation.
4. The original faculty information remains unchanged.

## 8. Exception Flows

### E1: Invalid Updated Information

1. The employee submits modified faculty information.
2. The system detects invalid or incomplete information.
3. The system displays validation errors.
4. The employee corrects the information and submits it again.

### E2: Referenced Record Update Failure

1. The employee submits the updated faculty information.
2. The system encounters an error while updating relevant referenced records.
3. The system displays an appropriate error message.
4. The system must not report the entire modification as successful.

## 9. Postconditions

### Success

- Faculty information is updated.
- Employee ID is updated if modified.
- Faculty photograph is updated if modified.
- Assigned courses are updated.
- Relevant referenced records and tables reflect the changes.

### Failure

- The requested modification is not reported as successful.
- The system must maintain consistent faculty information and references.

## 10. Open Questions

1. Should the employee ID remain unique after modification?
2. Should course time-slot conflicts be checked again when assigned courses are modified?
3. What should happen to existing student records associated with a faculty member if their employee ID changes?
4. Should the system maintain the history of previous faculty details?
5. How should the system handle a photograph update if the new file is invalid?

These questions must be clarified during detailed system design.