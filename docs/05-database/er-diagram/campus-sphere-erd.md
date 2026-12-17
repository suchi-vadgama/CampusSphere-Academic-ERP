# CampusSphere – Entity Relationship Diagram

**Document ID:** ERD-001  
**Version:** 2.0  
**Status:** Consolidated Logical Design – Proposed  
**Database:** PostgreSQL

## 1. Purpose

This document presents the consolidated Entity Relationship Diagram (ERD) for CampusSphere – Academic ERP.

The diagram represents the major database entities, their important attributes, primary keys, foreign keys, and relationships.

It is derived from:

- Functional requirements
- Detailed use-case specifications
- Entity inventory
- Entity relationship analysis
- Database design decisions
- Course enrollment design
- Course prerequisite design
- Student specialisation design
- Hostel allocation design
- Financial data design
- Alumni and placement design

This ERD is a proposed logical database design. The final physical database schema may change after normalization, constraint definition, and implementation review.

## 2. Database Design Overview

CampusSphere uses PostgreSQL as its relational database.

The database is organized around the following functional areas:

1. Student Management
2. Course Management
3. Faculty Management
4. HR Management
5. Administration
6. Accounts and Finance
7. Hostel Management
8. Alumni and Placement Management

The design uses primary keys, foreign keys, and junction entities to represent relationships between modules.

## 3. Entity Relationship Diagram

The following Mermaid ER diagram represents the consolidated logical database design.

```mermaid
erDiagram

    STUDENT_DOMAIN ||--o{ STUDENT : contains

    STUDENT ||--o{ STUDENT_ENROLLMENT : makes
    COURSE ||--o{ COURSE_OFFERING : offered_as
    COURSE_OFFERING ||--o{ STUDENT_ENROLLMENT : receives

    COURSE_SPECIALISATION ||--o{ COURSE : categorizes

    COURSE ||--o{ COURSE_PREREQUISITE : has
    COURSE ||--o{ COURSE_PREREQUISITE : prerequisite_of

    DEPARTMENT ||--o{ EMPLOYEE : has
    EMPLOYEE ||--o| FACULTY : faculty_profile

    FACULTY ||--o{ FACULTY_COURSE_ASSIGNMENT : teaches
    COURSE_OFFERING ||--o{ FACULTY_COURSE_ASSIGNMENT : assigned_to

    STUDENT_ENROLLMENT ||--o| STUDENT_GRADE : receives
    FACULTY ||--o{ STUDENT_GRADE : awards

    STUDENT ||--o{ COURSE_TA_ASSIGNMENT : assigned_as_ta
    FACULTY_COURSE_ASSIGNMENT ||--o{ COURSE_TA_ASSIGNMENT : supervises

    STUDENT ||--o{ STUDENT_BILL : receives
    STUDENT_BILL ||--o{ FEE_PAYMENT : paid_through

    EMPLOYEE ||--o{ EMPLOYEE_SALARY : has
    EMPLOYEE_SALARY ||--o{ SALARY_DISBURSEMENT : paid_through

    HOSTEL ||--o{ HOSTEL_ROOM : contains
    STUDENT ||--o{ ROOM_ALLOCATION : assigned
    HOSTEL_ROOM ||--o{ ROOM_ALLOCATION : allocated_through

    STUDENT ||--o{ ROOM_SWAP_REQUEST : sends
    STUDENT ||--o{ ROOM_SWAP_REQUEST : receives

    ORGANISATION ||--o{ PLACEMENT_OFFER : creates

    PLACEMENT_OFFER ||--o{ PLACEMENT_OFFER_DOMAIN : specifies
    STUDENT_DOMAIN ||--o{ PLACEMENT_OFFER_DOMAIN : eligible_for

    PLACEMENT_OFFER ||--o{ PLACEMENT_OFFER_SPECIALISATION : specifies
    COURSE_SPECIALISATION ||--o{ PLACEMENT_OFFER_SPECIALISATION : eligible_for

    STUDENT ||--o{ PLACEMENT_APPLICATION : submits
    PLACEMENT_OFFER ||--o{ PLACEMENT_APPLICATION : receives

    STUDENT ||--o{ PLACEMENT_SELECTION : selected
    PLACEMENT_OFFER ||--o{ PLACEMENT_SELECTION : has

    STUDENT ||--o| ALUMNI_PROFILE : has
    ALUMNI_PROFILE ||--o{ EDUCATIONAL_QUALIFICATION : has
    ALUMNI_PROFILE ||--o{ ALUMNI_EMPLOYMENT : has
    ORGANISATION ||--o{ ALUMNI_EMPLOYMENT : employs


    STUDENT_DOMAIN {
        bigint domain_id PK
        string domain_name
        int capacity
        string qualification
    }

    STUDENT {
        bigint student_id PK
        string roll_number UK
        string name
        string email
        string contact_number
        string photograph_path
        bigint domain_id FK
    }

    COURSE_SPECIALISATION {
        bigint specialisation_id PK
        string name
        string description
    }

    COURSE {
        bigint course_id PK
        string course_code UK
        string course_name
        int credits
        bigint specialisation_id FK
    }

    COURSE_OFFERING {
        bigint offering_id PK
        bigint course_id FK
        string academic_year
        string semester
        int capacity
        string schedule
    }

    STUDENT_ENROLLMENT {
        bigint enrollment_id PK
        bigint student_id FK
        bigint offering_id FK
        string enrollment_status
        date enrollment_date
    }

    COURSE_PREREQUISITE {
        bigint course_id PK, FK
        bigint prerequisite_course_id PK, FK
    }

    DEPARTMENT {
        bigint department_id PK
        string department_name
        int capacity
    }

    EMPLOYEE {
        bigint employee_id PK
        string name
        string email
        string contact_number
        string photograph_path
        bigint department_id FK
    }

    FACULTY {
        bigint employee_id PK, FK
        string designation
    }

    FACULTY_COURSE_ASSIGNMENT {
        bigint assignment_id PK
        bigint faculty_id FK
        bigint offering_id FK
    }

    STUDENT_GRADE {
        bigint grade_id PK
        bigint enrollment_id FK
        bigint faculty_id FK
        decimal marks
        string grade
    }

    COURSE_TA_ASSIGNMENT {
        bigint ta_assignment_id PK
        bigint student_id FK
        bigint assignment_id FK
        date assigned_at
    }

    STUDENT_BILL {
        bigint bill_id PK
        bigint student_id FK
        decimal total_amount
        decimal outstanding_amount
        date bill_date
        string status
    }

    FEE_PAYMENT {
        bigint payment_id PK
        bigint bill_id FK
        decimal amount
        date payment_date
        string payment_reference
    }

    EMPLOYEE_SALARY {
        bigint salary_id PK
        bigint employee_id FK
        decimal salary_amount
        date effective_from
        date effective_to
    }

    SALARY_DISBURSEMENT {
        bigint disbursement_id PK
        bigint salary_id FK
        decimal amount
        date disbursement_date
        string payment_reference
    }

    HOSTEL {
        bigint hostel_id PK
        string hostel_name
    }

    HOSTEL_ROOM {
        bigint room_id PK
        bigint hostel_id FK
        string room_number
        int floor
        int capacity
    }

    ROOM_ALLOCATION {
        bigint allocation_id PK
        bigint student_id FK
        bigint room_id FK
        date allocation_date
        date allocation_end_date
        string status
    }

    ROOM_SWAP_REQUEST {
        bigint request_id PK
        bigint requester_id FK
        bigint receiver_id FK
        string status
        date request_date
        date response_date
    }

    ORGANISATION {
        bigint organisation_id PK
        string organisation_name
        string hr_contact
        string address
    }

    PLACEMENT_OFFER {
        bigint offer_id PK
        bigint organisation_id FK
        decimal minimum_grade
        int maximum_intake
        date application_deadline
    }

    PLACEMENT_OFFER_DOMAIN {
        bigint offer_id PK, FK
        bigint domain_id PK, FK
    }

    PLACEMENT_OFFER_SPECIALISATION {
        bigint offer_id PK, FK
        bigint specialisation_id PK, FK
    }

    PLACEMENT_APPLICATION {
        bigint application_id PK
        bigint student_id FK
        bigint offer_id FK
        string cv_path
        decimal grade_snapshot
        date application_date
        string status
    }

    PLACEMENT_SELECTION {
        bigint selection_id PK
        bigint student_id FK
        bigint offer_id FK
        date selection_date
        string selection_status
    }

    ALUMNI_PROFILE {
        bigint alumni_id PK
        bigint student_id FK
        string contact_details
        int graduation_year
    }

    EDUCATIONAL_QUALIFICATION {
        bigint qualification_id PK
        bigint alumni_id FK
        string qualification_name
        string institution_name
        int completion_year
    }

    ALUMNI_EMPLOYMENT {
        bigint employment_id PK
        bigint alumni_id FK
        bigint organisation_id FK
        string position
        date start_date
        date end_date
    }
```

## 4. Understanding the Major Relationships

### 4.1 Student and Student Domain

- One student domain can contain multiple students.
- Each student belongs to one student domain.
- The `domain_id` foreign key is stored in the `STUDENT` table.

### 4.2 Course and Course Specialisation

- One specialisation can contain multiple courses.
- Each course belongs to one specialisation in the current design.
- The `specialisation_id` foreign key is stored in the `COURSE` table.

### 4.3 Course and Course Offering

- One permanent course can have multiple offerings.
- Each offering represents a course conducted in a particular academic year and semester.
- The `course_id` foreign key is stored in `COURSE_OFFERING`.

The semester-based offering model is a proposed database design extension because the original requirements do not explicitly define a semester entity.

### 4.4 Student and Course Enrollment

- A student can enroll in multiple course offerings.
- Each course offering can have multiple student enrollments.
- The `STUDENT_ENROLLMENT` table resolves this many-to-many relationship.

This design supports semester-specific course selection.

The proposed minimum and maximum course selection limits are four and six courses per student per semester, respectively. This is a proposed assumption pending confirmation.

### 4.5 Course Prerequisites

- A course can have multiple prerequisite courses.
- One course can be a prerequisite for multiple other courses.
- `COURSE_PREREQUISITE` resolves this self-referencing many-to-many relationship.

Both foreign keys reference the `COURSE` table.

The prerequisite rule is based on whether the prerequisite course has already been selected. A passing grade is not required by the current functional requirement.

### 4.6 Faculty and Employee

- `EMPLOYEE` stores common employee information.
- `FACULTY` stores faculty-specific information.
- `FACULTY.employee_id` is both its primary key and a foreign key referencing `EMPLOYEE.employee_id`.

This proposed inheritance-style design avoids duplicating common employee information.

An employee may have a faculty profile, but not every employee is necessarily a faculty member.

### 4.7 Faculty and Course Offering

- A faculty member can teach multiple course offerings.
- A course offering can have multiple faculty assignments.
- `FACULTY_COURSE_ASSIGNMENT` resolves this many-to-many relationship.

### 4.8 Student Grade

- A student enrollment may have zero or one grade record in the current model.
- Each grade record belongs to one specific enrollment.
- The faculty member who awards the grade is referenced through `faculty_id`.

This ensures that grades are associated with a particular course offering rather than only the permanent course.

### 4.9 Course TA Assignment

- A student can have multiple TA assignments.
- A faculty course assignment can have multiple TA students.
- `COURSE_TA_ASSIGNMENT` records the student and the faculty teaching assignment.

This supports the faculty TA registration use case.

### 4.10 Student Bills and Fee Payments

- One student can receive multiple bills.
- One bill can have multiple payment transactions.
- `FEE_PAYMENT` supports instalment-based payments and payment history.

The outstanding amount should be maintained consistently with the total bill amount and recorded payments.

### 4.11 Employee Salary and Disbursement

- One employee can have multiple salary records over time.
- One salary record can have multiple disbursement transactions.
- `EMPLOYEE_SALARY` stores salary details.
- `SALARY_DISBURSEMENT` stores payment transactions.

This separation supports salary history and monthly disbursement records.

### 4.12 Hostel and Room Allocation

- One hostel can contain multiple rooms.
- A student can have multiple room allocation records over time.
- A room can have multiple allocation records over time.
- `ROOM_ALLOCATION` preserves allocation history.

The optional `allocation_end_date` represents the end of an allocation.

Actual room occupancy must respect the room capacity.

### 4.13 Student Room Swap Requests

- A student can submit multiple room swap requests.
- A student can receive multiple room swap requests.
- `ROOM_SWAP_REQUEST` stores the requester, receiver and request status.

An accepted swap should update both room allocations consistently within a database transaction.

### 4.14 Organisation and Placement Offer

- One organisation can create multiple placement offers.
- Each placement offer belongs to one organisation.
- The `organisation_id` foreign key is stored in `PLACEMENT_OFFER`.

### 4.15 Placement Offer Eligibility

Placement offers can specify multiple eligible domains and specialisations.

The relationships are resolved using:

- `PLACEMENT_OFFER_DOMAIN`
- `PLACEMENT_OFFER_SPECIALISATION`

This supports offers that target multiple academic domains or specialisations.

The source requirement also allows eligibility criteria to be empty.

### 4.16 Student Placement Application

- A student can submit multiple placement applications.
- One placement offer can receive applications from multiple students.
- `PLACEMENT_APPLICATION` resolves this many-to-many relationship.

The application stores the uploaded CV path and a grade snapshot.

The exact grade calculation and snapshot policy require further confirmation.

### 4.17 Student Placement Selection

- A student can have multiple placement selection records.
- A placement offer can have multiple selected students.
- `PLACEMENT_SELECTION` records selection information.

Whether selection represents shortlisting or final placement remains a pending decision.

### 4.18 Alumni and Organisation

- A student may have an alumni profile.
- An alumni profile can contain multiple educational qualifications.
- An alumnus can have employment records at multiple organisations.
- An organisation can employ multiple alumni.

`ALUMNI_EMPLOYMENT` resolves the many-to-many relationship between alumni and organisations.

## 5. Student Specialisation Calculation

Student specialisation achievement is calculated dynamically using the following relationship path:

```text
STUDENT
   |
STUDENT_ENROLLMENT
   |
COURSE_OFFERING
   |
COURSE
   |
COURSE_SPECIALISATION
```

The calculation groups selected course credits by student and specialisation.

The achievement condition is:

**Total Specialisation Credits > 20**

Examples:

| Total Credits | Achievement Status |
|---:|---|
| 12 | Not Achieved |
| 18 | Not Achieved |
| 20 | Not Achieved |
| 21 | Achieved |
| 24 | Achieved |

No separate student specialisation achievement table is included in the current design because dynamic calculation is the proposed approach.

The treatment of failed, repeated and withdrawn enrollments remains subject to pending decisions.

## 6. Important Database Design Decisions

| ID | Design Decision | Current Approach |
|---|---|---|
| DB-DEC-01 | Course selection | Use `COURSE_OFFERING` and `STUDENT_ENROLLMENT`. |
| DB-DEC-02 | Course prerequisites | Use self-referencing `COURSE_PREREQUISITE`. |
| DB-DEC-03 | Faculty and employee | Use `EMPLOYEE` with a `FACULTY` profile subtype. |
| DB-DEC-04 | Faculty teaching assignment | Link faculty to course offerings. |
| DB-DEC-05 | Student grades | Link grades to student enrollment. |
| DB-DEC-06 | TA registration | Use `COURSE_TA_ASSIGNMENT`. |
| DB-DEC-07 | Student specialisation | Calculate credits dynamically. |
| DB-DEC-08 | Salary records | Separate salary details and disbursement transactions. |
| DB-DEC-09 | Fee payments | Support multiple payment transactions per bill. |
| DB-DEC-10 | Hostel allocation | Preserve room allocation history. |
| DB-DEC-11 | Room swapping | Update both allocations atomically after acceptance. |
| DB-DEC-12 | Placement eligibility | Use domain and specialisation junction tables. |
| DB-DEC-13 | Alumni information | Use a separate alumni profile linked to student. |

These are proposed design decisions and should be validated before final physical schema implementation.

## 7. Constraints to Consider

The following constraints should be evaluated during physical database schema design.

1. Student roll numbers should be unique.
2. Course codes should be unique.
3. Employee identifiers should be unique.
4. Course prerequisite relationships should not contain self-references.
5. Duplicate prerequisite relationships should not be allowed.
6. Course prerequisite relationships should not create cycles.
7. A student should not have duplicate enrollment records for the same offering under the current proposed model.
8. Student course selection should respect the proposed four-to-six course limit per semester.
9. Faculty course assignments should respect timetable conflict rules.
10. Room occupancy should not exceed room capacity.
11. Placement selection should respect offer intake limits.
12. Fee payments should not exceed the outstanding bill amount.
13. Salary disbursements should reference valid salary records.
14. Student specialisation achievement should use the strict greater-than-20-credit condition.

Some constraints, such as semester selection limits, timetable conflicts, capacity checks, and placement intake limits, require application-level or transactional validation in addition to database constraints.

## 8. Pending Design Decisions

The following decisions remain open before final schema implementation.

| ID | Question |
|---|---|
| TBD-01 | Can a student select the same course in multiple semesters? |
| TBD-02 | How should the system handle a prerequisite course that is updated or deleted? |
| TBD-03 | What should happen when a course with enrolled students is deleted? |
| TBD-04 | Should multiple course sessions and classrooms be represented using a separate timetable entity? |
| TBD-05 | Can multiple faculty members teach the same course offering? |
| TBD-06 | How should failed, repeated and withdrawn enrollments affect grades and specialisation credits? |
| TBD-07 | Should course credit values be preserved as historical snapshots at enrollment time? |
| TBD-08 | Can a student achieve multiple specialisations? |
| TBD-09 | Should specialisation achievement be stored historically or calculated dynamically only? |
| TBD-10 | Can multiple students occupy one hostel room, and how should capacity be enforced? |
| TBD-11 | Should accepted room swaps require additional approval? |
| TBD-12 | What is the final salary history and salary revision model? |
| TBD-13 | Does placement selection represent shortlisting or final placement? |
| TBD-14 | How should placement eligibility grades be calculated and preserved? |
| TBD-15 | Should alumni registration automatically create an alumni profile from a graduated student record? |
| TBD-16 | How should historical records be handled when student or employee details are modified? |

## 9. Next Steps

The next database design activities are:

1. Review and finalize the logical ERD.
2. Resolve the remaining design decisions.
3. Perform normalization analysis (1NF, 2NF and 3NF).
4. Define complete table attributes and data types.
5. Define primary keys, foreign keys, unique constraints and check constraints.
6. Identify required indexes.
7. Prepare PostgreSQL database creation scripts.
8. Prepare schema creation and reference-data scripts.
9. Validate the database design against all 33 use cases.

The ERD will be treated as the consolidated logical design until the remaining decisions are resolved and the physical database schema is finalized.