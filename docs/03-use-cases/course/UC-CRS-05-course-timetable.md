# UC-CRS-05: Course Timetable

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-CRS-05 |
| Use Case Name | Course Timetable |
| Module | Course Management |
| Primary Actors | Student / Faculty / Administrative User |
| Source Requirement | FR-CRS-05 |
| Priority | High |

## 2. Description

This use case describes how users view the timetable of a selected academic domain, such as M.Tech CSE or iM.Tech ECE.

The system displays the faculty associated with every course in the selected domain.

When a user selects a particular course, the system displays the list of students enrolled in that course.

## 3. Preconditions

1. Academic domains must be available in the system.
2. Courses must be registered under the selected domain.
3. Faculty information must be associated with the relevant courses.

*Note: These are workflow assumptions based on the required timetable information.*

## 4. Main Flow

### A. View Domain Timetable

1. The user opens the Course Timetable section.
2. The system displays the available academic domains.
3. The user selects a domain, such as M.Tech CSE or iM.Tech ECE.
4. The system retrieves the courses associated with the selected domain.
5. The system displays the timetable for the selected domain.
6. The system displays the faculty associated with every course.

### B. View Students Enrolled in a Course

7. The user selects a particular course from the displayed timetable.
8. The system retrieves the students enrolled in that course.
9. The system displays the list of enrolled students.

## 5. Information Displayed

The timetable shall display:

| Information | Description |
|---|---|
| Academic Domain | Selected domain, such as M.Tech CSE |
| Course Details | Information about courses in the selected domain |
| Faculty | Faculty associated with each course |
| Enrolled Students | Students registered for a selected course |

## 6. Business Rules

1. The timetable must be displayed for the selected academic domain.
2. The system must display the faculty associated with every course.
3. Selecting a particular course must display the students enrolled in that course.

## 7. Alternative Flows

### A1: No Academic Domains Available

1. The user opens the Course Timetable section.
2. The system finds no available academic domains.
3. The system displays an appropriate message.
4. The user cannot select a domain.

### A2: No Courses Available in Selected Domain

1. The user selects an academic domain.
2. The system finds no courses associated with that domain.
3. The system displays an appropriate message.
4. No course timetable is displayed.

### A3: No Students Enrolled in Selected Course

1. The user selects a course.
2. The system finds no enrolled students.
3. The system displays an appropriate message indicating that no students are enrolled.

## 8. Exception Flows

### E1: Timetable Retrieval Failure

1. The user selects an academic domain.
2. The system encounters an error while retrieving timetable information.
3. The system displays an error message.
4. The timetable is not reported as successfully loaded.

### E2: Course Student Retrieval Failure

1. The user selects a particular course.
2. The system encounters an error while retrieving enrolled student information.
3. The system displays an appropriate error message.

## 9. Postconditions

### Success

- The timetable for the selected academic domain is displayed.
- Faculty information is displayed for every course.
- The enrolled student list is displayed when a course is selected.

### Failure

- The requested information is not reported as successfully displayed.
- The system displays an appropriate error message.

## 10. Open Questions

1. Should the timetable display the course day, time and room number?
2. Should students, faculty and administrative users have different viewing permissions?
3. Should users be able to filter the timetable by faculty or specialisation?
4. What should happen when a course has multiple faculty members?
5. Should the timetable include only currently active courses?

These questions are not explicitly answered in the original requirements and must be clarified during detailed system design.