# CampusSphere – Entity Relationship Diagram

**Document ID:** ERD-001  
**Version:** 1.0  
**Status:** Initial Conceptual and Logical Draft  
**Database:** PostgreSQL

## 1. Purpose

This document presents the initial Entity Relationship Diagram (ERD) for CampusSphere.

The diagram represents the major entities, their important attributes, primary keys, foreign keys, and relationships.

It is derived from the functional requirements, use-case specifications, entity inventory, and relationship analysis.

This is an initial design proposal. The final database structure may change after detailed schema design and normalization.

## 2. ER Diagram

The following Mermaid ER diagram provides an initial overview of the major CampusSphere entities.

```mermaid
erDiagram

    STUDENT_DOMAIN ||--o{ STUDENT : contains
    STUDENT ||--o{ STUDENT_COURSE_SELECTION : selects
    COURSE ||--o{ STUDENT_COURSE_SELECTION : selected_in

    COURSE_SPECIALISATION ||--o{ COURSE : categorizes
    COURSE ||--o{ COURSE_PREREQUISITE : has
    COURSE ||--o{ COURSE_PREREQUISITE : prerequisite_of

    FACULTY ||--o{ FACULTY_COURSE_ASSIGNMENT : teaches
    COURSE ||--o{ FACULTY_COURSE_ASSIGNMENT : assigned_to

    STUDENT ||--o{ STUDENT_GRADE : receives
    COURSE ||--o{ STUDENT_GRADE : graded_for
    FACULTY ||--o{ STUDENT_GRADE : awards

    DEPARTMENT ||--o{ EMPLOYEE : has

    STUDENT ||--o{ STUDENT_BILL : receives
    STUDENT_BILL ||--o{ FEE_PAYMENT : paid_through

    EMPLOYEE ||--o{ SALARY_DISBURSEMENT : receives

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
        string roll_number
        string name
        string email
        bigint domain_id FK
    }

    COURSE {
        bigint course_id PK
        string course_code
        string course_name
        int credits
        int capacity
        bigint specialisation_id FK
    }

    COURSE_SPECIALISATION {
        bigint specialisation_id PK
        string name
    }

    STUDENT_COURSE_SELECTION {
        bigint selection_id PK
        bigint student_id FK
        bigint course_id FK
    }

    COURSE_PREREQUISITE {
        bigint course_id FK
        bigint prerequisite_course_id FK
    }

    FACULTY {
        bigint faculty_id PK
        string employee_id
        string name
    }

    FACULTY_COURSE_ASSIGNMENT {
        bigint assignment_id PK
        bigint faculty_id FK
        bigint course_id FK
    }

    STUDENT_GRADE {
        bigint grade_id PK
        bigint student_id FK
        bigint course_id FK
        bigint faculty_id FK
        decimal marks
        string grade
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
        bigint department_id FK
    }

    STUDENT_BILL {
        bigint bill_id PK
        bigint student_id FK
        decimal total_amount
        decimal outstanding_amount
    }

    FEE_PAYMENT {
        bigint payment_id PK
        bigint bill_id FK
        decimal amount
        date payment_date
    }

    SALARY_DISBURSEMENT {
        bigint disbursement_id PK
        bigint employee_id FK
        decimal amount
        date disbursement_date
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
    }

    ROOM_SWAP_REQUEST {
        bigint request_id PK
        bigint requester_id FK
        bigint receiver_id FK
        string status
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
    }

    PLACEMENT_OFFER_DOMAIN {
        bigint offer_id FK
        bigint domain_id FK
    }

    PLACEMENT_OFFER_SPECIALISATION {
        bigint offer_id FK
        bigint specialisation_id FK
    }

    PLACEMENT_APPLICATION {
        bigint application_id PK
        bigint student_id FK
        bigint offer_id FK
        string cv_path
        decimal grade_snapshot
    }

    PLACEMENT_SELECTION {
        bigint selection_id PK
        bigint student_id FK
        bigint offer_id FK
        date selection_date
    }

    ALUMNI_PROFILE {
        bigint alumni_id PK
        bigint student_id FK
        string contact_details
    }

    EDUCATIONAL_QUALIFICATION {
        bigint qualification_id PK
        bigint alumni_id FK
        string qualification_name
    }

    ALUMNI_EMPLOYMENT {
        bigint employment_id PK
        bigint alumni_id FK
        bigint organisation_id FK
        string position
    }
```

## 3. Understanding the Major Relationships

### A. Student and Course

A student can select multiple courses, and a course can be selected by multiple students.

This is a Many-to-Many relationship.

We resolve it using `STUDENT_COURSE_SELECTION`.

### B. Faculty and Course

A faculty member can teach multiple courses, and a course can have multiple faculty assignments.

We resolve this using `FACULTY_COURSE_ASSIGNMENT`.

### C. Department and Employee

One department can contain multiple employees.

The `department_id` foreign key is stored in the Employee table.

### D. Student and Hostel Room

A student can have multiple room allocation records over time.

A room can also have multiple allocation records over time.

The allocation table preserves the relationship between students and rooms.

### E. Organisation and Placement Offer

One organisation can create multiple placement offers.

The `organisation_id` foreign key is stored in Placement Offer.

### F. Student and Placement Offer

A student can apply for multiple placement offers, and each offer can receive applications from multiple students.

We resolve this relationship using `PLACEMENT_APPLICATION`.

### G. Alumni and Organisation

An alumnus can have employment records at multiple organisations, and an organisation can employ multiple alumni.

We resolve this using `ALUMNI_EMPLOYMENT`.

## 4. Important Design Decisions Still Pending

1. Whether Faculty should be a separate entity or a subtype of Employee.
2. Whether a student can select the same course in multiple semesters.
3. Whether course schedules require a separate timetable entity.
4. Whether student grades need semester-specific records.
5. Whether hostel room capacity allows multiple students per room.
6. Whether room allocation history needs an allocation end date.
7. Whether student specialisation should be calculated dynamically.
8. Whether salary records should be separated into salary details and salary transactions.
9. Whether placement selection represents shortlisting or final placement.
10. Whether alumni registration should be represented as an extension of the Student record.

## 5. Next Step

Review the diagram and resolve the remaining design decisions.

After that, the ERD will be refined with complete attributes, constraints, optionality, and normalization before PostgreSQL SQL scripts are created.