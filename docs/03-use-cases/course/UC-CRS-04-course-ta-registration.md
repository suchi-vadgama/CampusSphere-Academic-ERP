# UC-CRS-04: Course TA Registration

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-CRS-04 |
| Use Case Name | Course TA Registration |
| Module | Course Management |
| Primary Actor | Faculty Member |
| Source Requirement | FR-CRS-04 |
| Priority | High |

## 2. Description

This use case describes how a faculty member registers a student as a Teaching Assistant (TA) and allocates the student to a particular course.

The faculty member must select a student and choose a course from the list of courses taught by that faculty member.

## 3. Preconditions

1. The faculty member must be logged in.
2. The faculty member must have courses assigned to them.
3. Student records must be available for selection.

*Note: These are workflow assumptions based on the original use case.*

## 4. Main Flow

1. The faculty member logs in to the ERP system.
2. The system authenticates the faculty member.
3. The faculty member navigates to the Course Management module.
4. The faculty member selects the TA Registration option.
5. The system displays the available students.
6. The faculty member selects a student to register as a TA.
7. The system displays the courses taught by the logged-in faculty member.
8. The faculty member selects a particular course from the dropdown list.
9. The faculty member submits the TA registration.
10. The system processes the registration.
11. The system stores the TA allocation.
12. The system displays a success message.

## 5. Business Rules

1. Only a faculty member can perform TA registration through this use case.
2. A student must be selected for TA registration.
3. The course must be selected from the courses taught by the logged-in faculty member.
4. A faculty member cannot allocate a student to a course that they do not teach.

## 6. Alternative Flows

### A1: No Students Available

1. The faculty member opens the TA Registration section.
2. The system finds no students available for selection.
3. The system displays an appropriate message.
4. TA registration cannot proceed.

### A2: No Courses Assigned to Faculty

1. The faculty member opens the TA Registration section.
2. The system finds that the faculty member has no courses assigned.
3. The system displays an appropriate message.
4. TA registration cannot proceed.

## 7. Exception Flows

### E1: Invalid TA Registration

1. The faculty member submits the registration.
2. The system detects invalid or incomplete information.
3. The system displays an appropriate error message.
4. The faculty member corrects the information and retries.

### E2: Registration Failure

1. The faculty member submits the TA registration.
2. The system encounters an error while saving the allocation.
3. The system displays an error message.
4. The registration is not reported as successful.

## 8. Postconditions

### Success

- The selected student is registered as a Teaching Assistant.
- The TA is allocated to the selected course.
- The allocation is associated with the faculty member's course.

### Failure

- The TA allocation is not reported as successful.
- No incomplete allocation should be treated as completed.

## 9. Open Questions

1. Can one student be a TA for multiple courses?
2. Can multiple students be registered as TAs for the same course?
3. Can a TA allocation be modified or removed?
4. Are there eligibility criteria for selecting a student as a TA?
5. Can a student be registered as a TA for a course in which they are also enrolled?

These questions are not specified in the original requirements and must be clarified during detailed system design.