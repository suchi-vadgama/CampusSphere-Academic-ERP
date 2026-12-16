# UC-FAC-03: Faculty Grade Students

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-FAC-03 |
| Use Case Name | Faculty Grade Students |
| Module | Faculty Management |
| Primary Actor | Faculty Member |
| Source Requirement | FR-FAC-03 |
| Priority | High |

## 2. Description

This use case describes how a faculty member grades students enrolled in the courses they teach.

The faculty member logs in, selects one of their assigned courses, and views the students enrolled in that course.

The faculty member can assign marks to an individual student or a group of students.

## 3. Preconditions

1. The faculty member must be logged in.
2. The faculty member must have courses assigned to them.
3. Students must be enrolled in the selected course.

*Note: The availability and authorisation conditions are workflow assumptions.*

## 4. Main Flow

1. The faculty member logs in to the ERP system.
2. The system authenticates the faculty member.
3. The faculty member navigates to the Faculty Management module.
4. The faculty member selects the Faculty Grade Students option.
5. The system displays the courses assigned to the logged-in faculty member.
6. The faculty member selects a particular course.
7. The system retrieves the students enrolled in the selected course.
8. The system displays the list of enrolled students.
9. The faculty member selects an individual student or a group of students.
10. The faculty member enters marks for the selected student or students.
11. The faculty member submits the grades.
12. The system validates the submitted marks.
13. The system stores the grades.
14. The system displays a successful grading message.

## 5. Business Rules

1. Only an authorised faculty member can grade students through this use case.
2. A faculty member must select a course from the courses they teach.
3. The system must display students enrolled in the selected course.
4. Faculty members must be able to grade an individual student.
5. Faculty members must be able to grade a group of students.
6. Grades must be associated with the appropriate students and course.

## 6. Alternative Flows

### A1: No Courses Assigned

1. The faculty member opens the grading section.
2. The system finds no courses assigned to the faculty member.
3. The system displays an appropriate message.
4. Grading cannot proceed.

### A2: No Students Enrolled

1. The faculty member selects a course.
2. The system finds no students enrolled in that course.
3. The system displays an appropriate message.
4. No grades can be assigned.

### A3: Faculty Grades an Individual Student

1. The system displays the enrolled students.
2. The faculty member selects one student.
3. The faculty member enters marks for that student.
4. The system saves the student's grade.

### A4: Faculty Grades a Group of Students

1. The system displays the enrolled students.
2. The faculty member selects multiple students.
3. The faculty member enters marks for the selected students.
4. The system saves the grades for the selected students.

## 7. Exception Flows

### E1: Invalid Marks

1. The faculty member submits marks.
2. The system detects invalid or incomplete marks.
3. The system displays an appropriate validation error.
4. The faculty member corrects the marks and submits them again.

*Note: The original requirements do not specify the grading scale or valid marks range.*

### E2: Grade Saving Failure

1. The faculty member submits the grades.
2. The system encounters an error while saving the grades.
3. The system displays an appropriate error message.
4. The grades are not reported as successfully saved.

## 8. Postconditions

### Success

- Grades are stored for the selected students.
- Each grade is associated with the appropriate student and course.

### Failure

- The requested grading operation is not reported as successful.
- The system does not treat unsaved grades as completed.

## 9. Open Questions

1. What grading scale should the system use?
2. Should marks be entered out of 100 or another maximum value?
3. Can faculty members modify grades after submission?
4. Should students be able to view their grades immediately?
5. Should the system maintain grade modification history?
6. Should the system support separate assessment components such as assignments, examinations and projects?

These questions must be clarified during detailed system design.