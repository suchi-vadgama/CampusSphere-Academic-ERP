# CampusSphere – Course and Enrollment Database Design

**Document ID:** DB-004  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the proposed database structure for managing courses, semester-specific course offerings, student enrollment, faculty assignments, and grades.

The design aims to avoid duplication of course information while preserving semester-wise academic records.

## 2. Problem Statement

A course may be offered in multiple semesters and academic years.

Students may enroll in different courses across semesters. The same course may also be taught by different faculty members in different semesters.

Storing all these details directly in a single Course table would mix permanent course information with semester-specific information.

## 3. Proposed Entities

### 3.1 COURSE

Stores permanent course catalogue information.

| Attribute | Description |
|---|---|
| course_id (PK) | Unique course identifier |
| course_code | Course code |
| course_name | Course name |
| credits | Course credits |
| specialisation_id (FK) | Associated specialisation |

### 3.2 COURSE_OFFERING

Represents a particular instance of a course offered during an academic semester.

| Attribute | Description |
|---|---|
| offering_id (PK) | Unique offering identifier |
| course_id (FK) | Reference to the course |
| academic_year | Academic year |
| semester | Semester number |
| capacity | Maximum offering capacity |
| schedule | Proposed schedule information |

### 3.3 STUDENT_ENROLLMENT

Stores the enrollment of students in course offerings.

| Attribute | Description |
|---|---|
| enrollment_id (PK) | Unique enrollment identifier |
| student_id (FK) | Reference to student |
| offering_id (FK) | Reference to course offering |
| enrollment_status | Enrollment status |

### 3.4 FACULTY_COURSE_ASSIGNMENT

Associates faculty members with course offerings.

| Attribute | Description |
|---|---|
| assignment_id (PK) | Unique assignment identifier |
| faculty_id (FK) | Reference to faculty profile |
| offering_id (FK) | Reference to course offering |

### 3.5 STUDENT_GRADE

Stores the grade awarded to a student for a particular enrollment.

| Attribute | Description |
|---|---|
| grade_id (PK) | Unique grade identifier |
| enrollment_id (FK) | Reference to student enrollment |
| faculty_id (FK) | Faculty member awarding the grade |
| marks | Marks awarded |
| grade | Resulting grade |

## 4. Proposed Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Course | Has offerings | Course Offering | 1:N |
| Course Offering | Has enrollments | Student Enrollment | 1:N |
| Student | Has enrollments | Student Enrollment | 1:N |
| Faculty Profile | Teaches offerings | Faculty Course Assignment | 1:N |
| Course Offering | Has faculty assignments | Faculty Course Assignment | 1:N |
| Student Enrollment | Has grade record | Student Grade | 1:0..1 (proposed) |

## 5. Business Rules and Constraints

1. A course may have multiple offerings across academic years and semesters.
2. Every course offering must reference an existing course.
3. Every student enrollment must reference an existing student and course offering.
4. A student should not have duplicate active enrollments for the same course offering.
5. Enrollment capacity must be considered when students register.
6. Faculty assignments must reference existing faculty profiles and course offerings.
7. Grades must be associated with the correct student enrollment.
8. Course prerequisites must be evaluated according to the applicable academic rules.
9. **Proposed assumption – Course Selection Limit:** A student shall select a minimum of 4 and a maximum of 6 courses per academic semester. This limit shall be evaluated independently for each semester. This is a proposed design assumption pending confirmation.

## 6. Example

Consider the course Operating Systems.

| Offering ID | Course | Academic Year | Semester |
|---|---|---|---|
| 101 | Operating Systems | 2026 | 1 |
| 102 | Operating Systems | 2026 | 2 |
| 103 | Operating Systems | 2027 | 1 |

All three offerings reference the same Course record.

Students enroll separately in each offering, allowing the system to preserve semester-wise academic information.

## 7. Pending Decisions

1. Is course selection performed once per semester?
2. Does the minimum of four and maximum of six courses apply independently to each semester?
3. Can students repeat a course in a later semester?
4. Can a student enroll in multiple offerings of the same course?
5. Can one course offering have multiple faculty members?
6. Can an offering have multiple class schedules or classroom assignments?
7. How should course prerequisites be evaluated across semesters?
8. Should student enrollment records support withdrawal or cancellation?
9. Should grades be editable after they have been finalized?
10. Should the proposed minimum of 4 and maximum of 6 course selections apply independently to each semester? **Current design assumption:** Per semester. **Status:** Pending confirmation.

## 8. Design Impact

The initial ERD must be updated to introduce COURSE_OFFERING and STUDENT_ENROLLMENT.

Faculty assignments and student grades should reference semester-specific offerings or enrollments instead of relying only on the permanent Course entity.

## 9. Next Step

Refine the ER diagram with these proposed entities and relationships, then review the course prerequisite and student specialisation calculation models.