# UC-STU-03 – Student Course Selection

**Project:** CampusSphere Academic ERP  
**Module:** Student  
**Use Case ID:** UC-STU-03  
**Use Case Name:** Student Course Selection  
**Primary Actor:** Student  
**Source:** Academic ERP Project Usecases.pdf – Section 1.3

## 1. Description

This use case allows a student to view available courses and select courses for their academic programme.

The system displays course information, including the professor and prerequisites, if any.

## 2. Preconditions

- The student must be logged in.
- The student must have access to the course selection functionality.

*Note: The login requirement is inferred from the portal-based workflow; the source does not explicitly state it in Section 1.3.*

## 3. Main Success Flow

1. Student opens the course selection page.
2. System displays the available courses.
3. System displays the professor associated with each course.
4. System displays prerequisites, if any, for each course.
5. Student selects a course.
6. System checks whether the prerequisite course has already been selected.
7. System checks that the student does not exceed the maximum selection limit of 6 courses.
8. System records the course selection.
9. Student continues selecting courses until the desired selection is complete.
10. The student must select at least 4 and at most 6 courses.

## 4. Business Rules

- A student must select a minimum of 4 courses.
- A student can select a maximum of 6 courses.
- A course can only be selected if its prerequisite has already been selected.

## 5. Alternative and Exception Flows

**A1 – Prerequisite Not Selected**

1. Student attempts to select a course.
2. System checks the prerequisite.
3. If the prerequisite has not already been selected, the system does not allow the selection.

**A2 – Maximum Course Limit Reached**

1. Student has already selected 6 courses.
2. Student attempts to select another course.
3. System rejects the additional selection.

**A3 – Minimum Course Limit Not Reached**

1. Student has selected fewer than 4 courses.
2. The minimum selection requirement has not been met.

*The source specifies the minimum of 4 courses but does not specify the exact submission or confirmation workflow.*

## 6. Postconditions

- Successfully selected courses are associated with the student.
- The system maintains the student's course selections.

## 7. Open Design Questions

- Can a student change selected courses after confirming them?
- Can a student select courses across multiple semesters?
- What happens if a prerequisite course is removed later?
- Does the system need to prevent timetable conflicts for students?

These questions are not answered by the original requirements and must be decided during detailed design.