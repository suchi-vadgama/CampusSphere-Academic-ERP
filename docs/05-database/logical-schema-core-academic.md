# CampusSphere – Core Academic Module Logical Schema

**Document ID:** DB-011  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the proposed logical database schema for the core academic modules of CampusSphere.

It specifies:

- Table names.
- Column names.
- PostgreSQL data types.
- Primary keys.
- Foreign keys.
- Unique constraints.
- Check constraints.
- Important indexes.

The schema is based on the consolidated ERD and the functional requirements of Student, Course and Faculty Management.

## 2. Naming and Database Conventions

The following conventions are used:

1. Table names use uppercase snake case.
2. Column names use lowercase snake case.
3. Primary keys use the format `table_id`.
4. Foreign keys use the referenced entity's identifier.
5. Primary identifiers use `BIGINT GENERATED ALWAYS AS IDENTITY`.
6. Required columns use `NOT NULL`.
7. Optional columns allow `NULL`.
8. Monetary and precise decimal values use `NUMERIC`, not floating-point types.
9. Foreign key relationships are explicitly defined.
10. Dates and timestamps use PostgreSQL date and timestamp types.

## 3. Student Domain

### Table: STUDENT_DOMAIN

Stores the academic domains offered by the institution.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| domain_id | BIGINT | PK, Identity | Unique domain identifier |
| domain_name | VARCHAR(100) | NOT NULL, UNIQUE | Domain name |
| capacity | INTEGER | NOT NULL | Maximum domain capacity |
| qualification | VARCHAR(150) | NOT NULL | Qualification associated with the domain |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Proposed Constraints

- `capacity` must be greater than zero.
- `domain_name` must be unique.

## 4. Student

### Table: STUDENT

Stores student personal and academic information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| student_id | BIGINT | PK, Identity | Unique student identifier |
| roll_number | VARCHAR(30) | NOT NULL, UNIQUE | Student roll number |
| name | VARCHAR(150) | NOT NULL | Student name |
| email | VARCHAR(150) | NOT NULL, UNIQUE | Student email |
| contact_number | VARCHAR(20) | NULL | Contact number |
| photograph_path | TEXT | NULL | Photograph file path or URL |
| domain_id | BIGINT | FK, NOT NULL | References STUDENT_DOMAIN |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`domain_id` references `STUDENT_DOMAIN(domain_id)`.

### Proposed Constraints

- Roll number must be unique.
- Email must be unique.
- Every student must belong to a valid domain.
- Photograph information is stored as a file path or URL, not as a BLOB.

The roll number may be modified according to the original student modification requirement. Its uniqueness must still be enforced.

## 5. Course Specialisation

### Table: COURSE_SPECIALISATION

Stores available course specialisations.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| specialisation_id | BIGINT | PK, Identity | Unique specialisation identifier |
| name | VARCHAR(120) | NOT NULL, UNIQUE | Specialisation name |
| description | TEXT | NULL | Specialisation description |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

Examples:

- Theory & Systems
- Data Science

## 6. Course

### Table: COURSE

Stores permanent course information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| course_id | BIGINT | PK, Identity | Unique course identifier |
| course_code | VARCHAR(30) | NOT NULL, UNIQUE | Course code |
| course_name | VARCHAR(150) | NOT NULL | Course name |
| credits | INTEGER | NOT NULL | Course credit value |
| specialisation_id | BIGINT | FK, NOT NULL | References COURSE_SPECIALISATION |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`specialisation_id` references `COURSE_SPECIALISATION(specialisation_id)`.

### Proposed Constraints

- Course code must be unique.
- Course credits must be greater than zero.
- Every course must belong to a specialisation.

Course capacity and schedule are maintained in COURSE_OFFERING because they may vary between academic semesters.

## 7. Course Offering

### Table: COURSE_OFFERING

Represents a particular course offered during an academic year and semester.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| offering_id | BIGINT | PK, Identity | Unique offering identifier |
| course_id | BIGINT | FK, NOT NULL | References COURSE |
| academic_year | VARCHAR(9) | NOT NULL | Academic year |
| semester | VARCHAR(20) | NOT NULL | Semester identifier |
| capacity | INTEGER | NOT NULL | Maximum enrollment capacity |
| schedule | TEXT | NULL | Proposed schedule representation |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`course_id` references `COURSE(course_id)`.

### Proposed Constraints

- Capacity must be greater than zero.
- A course should not have duplicate offerings for the same academic year and semester under the current proposed model.

A proposed unique constraint is:

`UNIQUE(course_id, academic_year, semester)`

The schedule column is a temporary logical-design representation. If a course has multiple sessions, classrooms or weekly meeting times, a separate COURSE_SESSION table may be required.

## 8. Student Enrollment

### Table: STUDENT_ENROLLMENT

Stores student selections of course offerings.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| enrollment_id | BIGINT | PK, Identity | Unique enrollment identifier |
| student_id | BIGINT | FK, NOT NULL | References STUDENT |
| offering_id | BIGINT | FK, NOT NULL | References COURSE_OFFERING |
| enrollment_status | VARCHAR(30) | NOT NULL | Enrollment status |
| enrollment_date | DATE | NOT NULL | Enrollment date |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Keys

- `student_id` references `STUDENT(student_id)`.
- `offering_id` references `COURSE_OFFERING(offering_id)`.

### Proposed Constraints

- A student should not have duplicate enrollment records for the same offering under the current proposed model.
- Enrollment status should be restricted to approved values.

Proposed unique constraint:

`UNIQUE(student_id, offering_id)`

Proposed enrollment statuses:

- SELECTED
- WITHDRAWN

Additional statuses may be introduced after the enrollment lifecycle is finalized.

### Proposed Course Selection Rule

A student must select a minimum of four and a maximum of six courses per academic semester.

This is a proposed assumption pending confirmation.

The application must validate the number of eligible active enrollments for the student and semester.

The rule cannot be reliably enforced using a simple row-level CHECK constraint because it depends on multiple enrollment records.

## 9. Course Prerequisite

### Table: COURSE_PREREQUISITE

Stores prerequisite relationships between courses.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| course_id | BIGINT | PK, FK | Course requiring a prerequisite |
| prerequisite_course_id | BIGINT | PK, FK | Required prerequisite course |

### Foreign Keys

- `course_id` references `COURSE(course_id)`.
- `prerequisite_course_id` references `COURSE(course_id)`.

### Proposed Constraints

- Composite primary key: `(course_id, prerequisite_course_id)`.
- A course cannot be its own prerequisite.
- Duplicate prerequisite relationships are not allowed.
- Circular prerequisite relationships must be prevented through application-level validation or an appropriate database procedure.

### Prerequisite Validation

Before selecting a course, the system retrieves its prerequisite courses.

The system checks whether the student has already selected the required prerequisite courses.

The current functional requirement does not require a passing grade.

The exact behavior across semesters and when prerequisites are modified remains subject to pending decisions.

## 10. Employee

### Table: EMPLOYEE

Stores common employee information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| employee_id | BIGINT | PK, Identity | Unique employee identifier |
| employee_code | VARCHAR(30) | NOT NULL, UNIQUE | Institutional employee identifier |
| name | VARCHAR(150) | NOT NULL | Employee name |
| email | VARCHAR(150) | NOT NULL, UNIQUE | Employee email |
| contact_number | VARCHAR(20) | NULL | Contact number |
| photograph_path | TEXT | NULL | Photograph file path or URL |
| department_id | BIGINT | FK, NOT NULL | References DEPARTMENT |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`department_id` references `DEPARTMENT(department_id)`.

The DEPARTMENT table is defined in the HR module logical schema.

### Proposed Design Decision

The employee table stores common information shared by faculty and other employees.

The original requirement identifies a unique employee ID. `employee_code` is the proposed representation of that institutional identifier, while `employee_id` is the internal database primary key.

## 11. Faculty

### Table: FACULTY

Stores faculty-specific information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| employee_id | BIGINT | PK, FK | References EMPLOYEE |
| designation | VARCHAR(100) | NULL | Faculty designation |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Key

`employee_id` references `EMPLOYEE(employee_id)`.

### Design Explanation

The FACULTY table is a subtype of EMPLOYEE.

The employee ID is shared between the two tables.

Common information such as name, email and department is stored only in EMPLOYEE.

Faculty-specific information is stored in FACULTY.

## 12. Faculty Course Assignment

### Table: FACULTY_COURSE_ASSIGNMENT

Stores the teaching assignments of faculty members.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| assignment_id | BIGINT | PK, Identity | Unique assignment identifier |
| faculty_id | BIGINT | FK, NOT NULL | References FACULTY |
| offering_id | BIGINT | FK, NOT NULL | References COURSE_OFFERING |
| created_at | TIMESTAMP | NOT NULL | Assignment creation time |

### Foreign Keys

- `faculty_id` references `FACULTY(employee_id)`.
- `offering_id` references `COURSE_OFFERING(offering_id)`.

### Proposed Constraints

- Duplicate faculty-to-offering assignments should be prevented.

Proposed unique constraint:

`UNIQUE(faculty_id, offering_id)`

Faculty timetable conflicts must be validated when creating or modifying assignments.

## 13. Student Grade

### Table: STUDENT_GRADE

Stores marks and grades awarded to students for specific enrollments.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| grade_id | BIGINT | PK, Identity | Unique grade identifier |
| enrollment_id | BIGINT | FK, NOT NULL | References STUDENT_ENROLLMENT |
| faculty_id | BIGINT | FK, NOT NULL | References FACULTY |
| marks | NUMERIC(5,2) | NULL | Marks awarded |
| grade | VARCHAR(10) | NULL | Grade awarded |
| created_at | TIMESTAMP | NOT NULL | Record creation time |
| updated_at | TIMESTAMP | NOT NULL | Last update time |

### Foreign Keys

- `enrollment_id` references `STUDENT_ENROLLMENT(enrollment_id)`.
- `faculty_id` references `FACULTY(employee_id)`.

### Proposed Constraints

- One grade record per enrollment under the current proposed model.
- Marks must not be negative.
- The maximum marks and grade scale must be defined before applying the upper-bound constraint.
- The assigned faculty member should be authorized to grade the associated course offering.

Proposed unique constraint:

`UNIQUE(enrollment_id)`

## 14. Course TA Assignment

### Table: COURSE_TA_ASSIGNMENT

Stores student teaching-assistant assignments.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| ta_assignment_id | BIGINT | PK, Identity | Unique TA assignment identifier |
| student_id | BIGINT | FK, NOT NULL | References STUDENT |
| assignment_id | BIGINT | FK, NOT NULL | References FACULTY_COURSE_ASSIGNMENT |
| assigned_at | TIMESTAMP | NOT NULL | Assignment date and time |

### Foreign Keys

- `student_id` references `STUDENT(student_id)`.
- `assignment_id` references `FACULTY_COURSE_ASSIGNMENT(assignment_id)`.

### Proposed Constraints

- The faculty member must teach the associated course offering.
- The student must be eligible for TA registration.
- Duplicate active TA assignments for the same student and faculty assignment should be prevented.

Eligibility conditions and whether a student can hold multiple TA assignments remain subject to confirmation.

## 15. Important Indexes

The following indexes are proposed for frequently accessed foreign keys and search columns.

| Table | Column(s) | Purpose |
|---|---|---|
| STUDENT | domain_id | Retrieve students by domain |
| STUDENT | roll_number | Search by roll number; unique constraint already indexes it |
| COURSE | specialisation_id | Retrieve courses by specialisation |
| COURSE_OFFERING | course_id | Retrieve offerings for a course |
| STUDENT_ENROLLMENT | student_id | Retrieve a student's enrollments |
| STUDENT_ENROLLMENT | offering_id | Retrieve students in an offering |
| COURSE_PREREQUISITE | prerequisite_course_id | Find courses depending on a prerequisite |
| FACULTY_COURSE_ASSIGNMENT | faculty_id | Retrieve faculty teaching assignments |
| FACULTY_COURSE_ASSIGNMENT | offering_id | Retrieve faculty for an offering |
| STUDENT_GRADE | enrollment_id | Retrieve grade for an enrollment |
| COURSE_TA_ASSIGNMENT | student_id | Retrieve student TA assignments |

Unique constraints and primary keys create indexes automatically in PostgreSQL. Additional indexes should be created only after evaluating query patterns.

## 16. Pending Decisions

1. Should course offerings support multiple sessions and classrooms through a separate COURSE_SESSION table?
2. Should repeated course enrollment be permitted?
3. What enrollment statuses should be supported?
4. How should prerequisite validation work across academic semesters?
5. Should course credits be preserved as snapshots when students enroll?
6. What is the approved marks range and grade scale?
7. Can multiple faculty members award grades for one enrollment?
8. What are the eligibility rules for registering a student as a TA?
9. Can a student have multiple simultaneous TA assignments?
10. What are the complete employee and faculty attributes required by the institution?

## 17. Conclusion

This document defines the proposed logical schema for the core academic entities of CampusSphere.

The schema separates student, course, offering, enrollment, faculty and grading responsibilities.

It also provides the foundation for prerequisite validation, semester-based course selection, faculty teaching assignments, student grading and TA registration.

The remaining design decisions must be resolved before generating the physical PostgreSQL SQL scripts.