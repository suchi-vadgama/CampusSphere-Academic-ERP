# UC-CRS-03: Course Update and Deletion

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-CRS-03 |
| Use Case Name | Course Update and Deletion |
| Module | Course Management |
| Primary Actor | Admin Department Employee |
| Source Requirement | FR-CRS-03 |
| Priority | High |

## 2. Description

This use case describes how an Admin Department Employee views registered courses and updates or deletes existing courses.

The system must also handle dependencies between courses. If a prerequisite course is updated or deleted, the corresponding changes must be propagated to all relevant dependent records.

## 3. Preconditions

1. The employee must be logged in.
2. The employee must have permission to manage courses.
3. Registered courses must be available in the system.

*Note: Authorisation and record availability are workflow assumptions.*

## 4. Main Flow

### A. View Registered Courses

1. The Admin Department Employee logs in.
2. The employee navigates to the Course Management module.
3. The employee selects the Course Update/Delete option.
4. The system displays the list of registered courses.
5. The employee selects a particular course.

### B. Update a Course

6. The employee selects the Update option.
7. The system displays the existing course details.
8. The employee modifies the required information.
9. The employee submits the updated information.
10. The system validates the changes.
11. The system saves the updated course information.
12. The system propagates relevant changes to dependent records where required.
13. The system displays a success message.

### C. Delete a Course

14. The employee selects a registered course.
15. The employee selects the Delete option.
16. The system processes the deletion request.
17. The system propagates the corresponding changes to relevant dependent records.
18. The system displays a success message.

## 5. Business Rules

1. Only an authorised Admin Department Employee can update or delete courses.
2. The system must display registered courses before allowing the employee to select one for modification or deletion.
3. Changes to a prerequisite course must be propagated to all relevant dependent records.
4. Deletion of a course must account for its prerequisite dependencies.

## 6. Alternative Flows

### A1: No Courses Available

1. The employee opens the Course Update/Delete section.
2. The system finds no registered courses.
3. The system displays an appropriate message.
4. No update or deletion can be performed.

### A2: Employee Cancels an Update

1. The employee opens a course for modification.
2. The employee decides not to continue.
3. The employee cancels the operation.
4. The original course information remains unchanged.

## 7. Exception Flows

### E1: Invalid Updated Information

1. The employee submits updated course information.
2. The system detects invalid information.
3. The system displays validation errors.
4. The employee corrects the information and submits it again.

### E2: Course Update/Delete Failure

1. The employee submits an update or deletion request.
2. The system encounters an error while processing the request.
3. The system displays an error message.
4. The system does not report the operation as successful.

## 8. Postconditions

### Success

- The course information is updated or the course is deleted.
- Relevant dependent records are updated according to the required cascading behaviour.

### Failure

- The requested operation is not reported as successful.
- The system retains a consistent state.

## 9. Open Questions

1. What should happen when a course that is a prerequisite for other courses is deleted?
2. Should dependent courses have their prerequisite removed, or should deletion be restricted?
3. If a course code or course identity changes, how should references to that course be updated?
4. What should happen if students are already enrolled in a course that an employee wants to delete?
5. Should the system ask for confirmation before deleting a course?
6. What exactly should cascade when a prerequisite course is updated or deleted?

These questions must be resolved during detailed system design. The original requirement does not specify the exact cascading behaviour.