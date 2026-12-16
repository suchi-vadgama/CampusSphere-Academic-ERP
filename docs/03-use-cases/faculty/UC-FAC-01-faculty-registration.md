# UC-FAC-01: Faculty Registration

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-FAC-01 |
| Use Case Name | Faculty Registration |
| Module | Faculty Management |
| Primary Actor | Admin Department Employee |
| Source Requirement | FR-FAC-01 |
| Priority | High |

## 2. Description

This use case describes how an Admin Department Employee registers a new faculty member in the university ERP system.

The system collects faculty details, photograph and courses that the faculty member will teach.

A unique employee ID must be assigned to every faculty member.

The system must also prevent assigning two courses to the same faculty member if they have the same time slot.

Faculty photographs must not be stored directly as database BLOBs.

## 3. Preconditions

1. The Admin Department Employee must be logged in.
2. The employee must have permission to register faculty.
3. Available courses must exist in the system for selection.

*Note: Employee authorisation and course availability are workflow assumptions.*

## 4. Main Flow

1. The Admin Department Employee logs in to the ERP system.
2. The employee navigates to the Faculty Management module.
3. The employee selects the Faculty Registration option.
4. The system displays the faculty registration form.
5. The employee enters the faculty details.
6. The employee uploads the faculty photograph.
7. The employee selects the courses that the faculty member will teach from the dropdown list.
8. The system checks the time slots of the selected courses.
9. The system verifies that no two selected courses have the same time slot.
10. The system assigns a unique employee ID to the faculty member.
11. The employee submits the registration form.
12. The system validates the submitted information.
13. The system saves the faculty information and course assignments.
14. The system stores the photograph without saving it as a database BLOB.
15. The system displays a successful registration message.

## 5. Faculty Information

| Field | Description |
|---|---|
| Faculty Details | Personal and other faculty information |
| Photograph | Faculty photograph, not stored as a database BLOB |
| Courses | Courses assigned to the faculty member |
| Employee ID | Unique identifier assigned to the faculty member |

## 6. Business Rules

1. Faculty members must be assigned unique employee IDs.
2. Faculty photographs must not be stored as database BLOBs.
3. Courses must be selected from the available courses using a dropdown.
4. A faculty member must not be assigned two courses having the same time slot.
5. Faculty information and course assignments must be stored in the system.

## 7. Alternative Flows

### A1: Course Time Slot Conflict

1. The employee selects multiple courses.
2. The system identifies that two selected courses have the same time slot.
3. The system prevents the conflicting course assignments.
4. The employee modifies the course selection.
5. The system checks the updated selection again.

### A2: No Courses Available

1. The employee opens the course selection dropdown.
2. The system finds no available courses.
3. The system displays an appropriate message.
4. Course assignment cannot proceed.

## 8. Exception Flows

### E1: Invalid Faculty Information

1. The employee submits the registration form.
2. The system detects missing or invalid information.
3. The system displays validation errors.
4. The employee corrects the information and submits it again.

### E2: Registration Failure

1. The employee submits the faculty registration form.
2. The system encounters an error while saving the information.
3. The system displays an appropriate error message.
4. The registration is not reported as successful.

## 9. Postconditions

### Success

- Faculty information is stored in the system.
- A unique employee ID is assigned.
- The faculty photograph is stored without using a database BLOB.
- The selected courses are assigned to the faculty member.
- No two assigned courses have the same time slot.

### Failure

- The faculty member is not reported as successfully registered.
- Incomplete registration information is not treated as a successful record.

## 10. Open Questions

1. What exact personal details must be collected during faculty registration?
2. What format should the unique employee ID follow?
3. Where should faculty photographs be stored if they are not stored as database BLOBs?
4. Can a faculty member be registered without assigning any courses?
5. Should the system check time-slot conflicts against all courses already assigned to the faculty member, as well as newly selected courses?

These questions must be clarified during detailed system design.