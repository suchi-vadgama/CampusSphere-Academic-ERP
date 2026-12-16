# UC-STU-04 – Student Timetable

**Project:** CampusSphere Academic ERP  
**Module:** Student  
**Use Case ID:** UC-STU-04  
**Use Case Name:** Student Timetable  
**Primary Actor:** Student  
**Source:** Academic ERP Project Usecases.pdf – Section 1.4

## 1. Description

This use case allows a student to view their timetable based on the courses they have selected.

The system displays the timetable along with course details, including the associated faculty, room number and specialisation.

## 2. Preconditions

- The student must have selected courses.
- The system must have timetable information for the selected courses.

*These are inferred prerequisites based on the required timetable functionality.*

## 3. Main Success Flow

1. Student opens the timetable functionality.
2. The system identifies the student's selected courses.
3. The system retrieves the timetable information for those courses.
4. The system displays the student's timetable.
5. The system displays the course details.
6. The system displays the faculty associated with each course.
7. The system displays the room number for each course.
8. The system displays the specialisation associated with each course.

## 4. Business Rules

- The timetable must be based on the courses selected by the particular student.
- Course details must be displayed along with the timetable.
- Faculty information must be displayed.
- Room number must be displayed.
- Specialisation information must be displayed.

## 5. Alternative and Exception Flows

**A1 – Student Has Not Selected Any Courses**

1. The student opens the timetable functionality.
2. The system finds no selected courses.
3. The system has no selected-course timetable to display.

*The exact message or alternative screen is not specified in the original requirements.*

**A2 – Timetable Information Unavailable**

1. The system retrieves the student's selected courses.
2. Timetable information for a course is unavailable.
3. The system cannot display the complete timetable information for that course.

*The handling of missing timetable data requires further design.*

## 6. Postconditions

- The student's timetable is displayed based on their selected courses.
- Associated course, faculty, room number and specialisation details are displayed.

## 7. Open Design Questions

- Should the timetable be displayed in daily, weekly or both formats?
- Should the system detect timetable conflicts?
- Should students be able to download their timetable?
- Should timetable changes automatically appear in the student's timetable?
- What should happen when a selected course has no assigned room or faculty?