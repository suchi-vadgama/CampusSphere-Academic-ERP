# UC-FAC-04: Faculty Display Timetable

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-FAC-04 |
| Use Case Name | Faculty Display Timetable |
| Module | Faculty Management |
| Primary Actor | Faculty Member |
| Source Requirement | FR-FAC-04 |
| Priority | High |

## 2. Description

This use case describes how a faculty member views the timetable of all courses they teach.

The system displays course information, specialisation and room number for every course taught by the logged-in faculty member.

When the faculty member selects a particular course, the system displays all students enrolled in that course.

## 3. Preconditions

1. The faculty member must be logged in.
2. The faculty member must have courses assigned to them.
3. Timetable information must be available for the assigned courses.

*Note: These are workflow assumptions based on the original requirements.*

## 4. Main Flow

### A. View Faculty Timetable

1. The faculty member logs in to the ERP system.
2. The system authenticates the faculty member.
3. The faculty member navigates to the Faculty Management module.
4. The faculty member selects the Display Timetable option.
5. The system retrieves all courses taught by the logged-in faculty member.
6. The system retrieves the timetable information for those courses.
7. The system displays the faculty timetable.
8. The timetable includes course information, specialisation and room number.

### B. View Students Enrolled in a Course

9. The faculty member selects a particular course from the timetable.
10. The system retrieves all students enrolled in that course.
11. The system displays the list of enrolled students.

## 5. Information Displayed

| Information | Description |
|---|---|
| Course Information | Details of courses taught by the faculty member |
| Specialisation | Specialisation associated with each course |
| Room Number | Room assigned to each course |
| Enrolled Students | Students registered in a selected course |

## 6. Business Rules

1. Only the logged-in faculty member's timetable must be displayed.
2. The timetable must include all courses taught by that faculty member.
3. The timetable must display course information, specialisation and room number.
4. Selecting a particular course must display all students enrolled in that course.

## 7. Alternative Flows

### A1: No Courses Assigned

1. The faculty member opens the timetable section.
2. The system finds no courses assigned to the faculty member.
3. The system displays an appropriate message.
4. No timetable is displayed.

### A2: No Students Enrolled

1. The faculty member selects a course.
2. The system finds no students enrolled in that course.
3. The system displays an appropriate message indicating that no students are enrolled.

## 8. Exception Flows

### E1: Timetable Retrieval Failure

1. The faculty member opens the timetable section.
2. The system encounters an error while retrieving timetable information.
3. The system displays an appropriate error message.
4. The timetable is not reported as successfully loaded.

### E2: Student List Retrieval Failure

1. The faculty member selects a course.
2. The system encounters an error while retrieving enrolled student information.
3. The system displays an appropriate error message.

## 9. Postconditions

### Success

- The timetable of the logged-in faculty member is displayed.
- Course information, specialisation and room number are visible.
- The enrolled student list is displayed when a course is selected.

### Failure

- The requested information is not reported as successfully displayed.
- The system displays an appropriate error message.

## 10. Open Questions

1. Should the timetable also display the day and time of each course?
2. Should faculty members be able to filter courses by specialisation?
3. What should happen if a course has multiple faculty members?
4. Should the timetable include only currently active courses?
5. Should faculty members be able to download their timetable?

These questions are not explicitly answered in the original requirements and must be clarified during detailed system design.