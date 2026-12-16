# UC-CRS-02: Course Creation

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-CRS-02 |
| Use Case Name | Course Creation |
| Module | Course Management |
| Primary Actor | Admin Department Employee |
| Source Requirement | FR-CRS-02 |
| Priority | High |

## 2. Description

This use case describes how an Admin Department Employee creates a new course in the university ERP system.

The employee enters the course details, including credits, capacity, schedule, specialisation and prerequisites.

The specialisation must be selected from existing specialisations, and prerequisites must be selected from already existing courses.

## 3. Preconditions

1. The employee must be logged in.
2. The employee must have permission to create courses.
3. Existing specialisations must be available for selection.
4. Existing courses must be available for prerequisite selection, if prerequisites are required.

*Note: Employee authorisation and the availability of existing records are workflow assumptions based on the use case.*

## 4. Main Flow

1. The Admin Department Employee logs in to the ERP system.
2. The employee navigates to the Course Management module.
3. The employee selects the Course Creation option.
4. The system displays a course creation form.
5. The employee enters the course details.
6. The employee enters the number of credits.
7. The employee enters the course capacity.
8. The employee provides the course schedule.
9. The system displays the available specialisations.
10. The employee selects a specialisation from the dropdown list.
11. The system displays already existing courses for prerequisite selection.
12. The employee selects the required prerequisite course or courses.
13. The employee submits the form.
14. The system validates the submitted information.
15. The system saves the new course.
16. The system displays a success message.

## 5. Course Information

The course creation form shall include:

| Field | Description |
|---|---|
| Course Details | Information describing the course |
| Credits | Number of academic credits assigned to the course |
| Capacity | Maximum number of students the course can accommodate |
| Schedule | Timing of the course |
| Specialisation | Selected from existing specialisations |
| Prerequisites | Selected from already existing courses |

## 6. Business Rules

1. Only an authorised Admin Department Employee can create a course.
2. Specialisation must be selected from existing specialisations.
3. Prerequisites must be selected from already existing courses.
4. Course information must be saved after successful submission.

## 7. Alternative Flows

### A1: No Specialisation Available

1. The system checks the available specialisations.
2. No specialisation is available.
3. The system cannot provide a specialisation for selection.
4. The employee must ensure that a specialisation exists before creating the course.

### A2: No Prerequisite Required

1. The employee opens the prerequisite selection field.
2. The employee does not select any prerequisite.
3. The course is submitted without a prerequisite.

*Note: The original requirements mention prerequisites, if any, in the student course-selection use case. This flow is a reasonable interpretation, but the Course Creation use case does not explicitly state whether prerequisites are optional.*

## 8. Exception Flows

### E1: Invalid Course Information

1. The employee submits incomplete or invalid course information.
2. The system displays appropriate validation errors.
3. The employee corrects the information and submits the form again.

*Note: Specific validation rules are proposed and need confirmation during detailed design.*

### E2: Course Creation Failure

1. The employee submits the course information.
2. The system encounters an error while saving the course.
3. The system displays an error message.
4. The course is not reported as successfully created.

## 9. Postconditions

### Success

- The new course is stored in the system.
- The course is associated with the selected specialisation.
- The selected prerequisites are associated with the course.

### Failure

- The course is not created.
- The employee receives an appropriate error message.

## 10. Open Questions

1. Should every course have a unique course code?
2. Can a course have multiple prerequisites?
3. Can a course be created without a prerequisite?
4. What validation rules should apply to credits and capacity?
5. Can multiple courses have overlapping schedules?

These questions will be resolved during detailed system design.