# CampusSphere – Student Specialisation and Credit Calculation Design

**Document ID:** DB-006  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the proposed database design for calculating student specialisations based on cumulative course credits.

The design is based on FR-ADM-02: Compute Student Specialisation.

## 2. Requirement Reference

The system shall allow authorized administrative employees to view students and their specialisations and filter students by academic domain and specialisation.

A student achieves a specialisation when the cumulative credits of selected courses belonging to that specialisation are greater than 20.

## 3. Calculation Rule

The proposed calculation is:

Total Specialisation Credits = Sum of credits of selected courses belonging to that specialisation.

A student achieves the specialisation when:

Total Specialisation Credits > 20.

Examples:

| Total Credits | Specialisation Status |
|---:|---|
| 12 | Not Achieved |
| 18 | Not Achieved |
| 20 | Not Achieved |
| 21 | Achieved |
| 24 | Achieved |

## 4. Required Entities

The calculation uses the following existing entities:

| Entity | Purpose |
|---|---|
| Student | Identifies the student. |
| Course | Stores course credit values and specialisation. |
| Course Specialisation | Identifies the specialisation. |
| Course Offering | Represents a course offered in an academic semester. |
| Student Enrollment | Records student course selections. |

### Entity Relationship Path

The calculation follows this relationship:

STUDENT
  → STUDENT_ENROLLMENT
  → COURSE_OFFERING
  → COURSE
  → COURSE_SPECIALISATION

The student enrollment identifies the selected course offering.
The course offering identifies the underlying course.
The course identifies its specialisation and credit value.

The student's academic domain is obtained through the STUDENT entity.

## 5. Proposed Calculation Flow

1. The administrative employee opens the Student Specialisation section.
2. The system retrieves student course selection records.
3. The system identifies the specialisation associated with each selected course.
4. The system retrieves the credit value of each course.
5. The system calculates cumulative credits for each student and specialisation.
6. The system checks whether the total is greater than 20.
7. The system displays the achieved and not-achieved specialisations.
8. The employee can filter the results by academic domain and specialisation.

## 6. Storage Strategy

### Proposed Approach: Dynamic Calculation

Calculate the cumulative credits from student enrollment and course records when required.

This avoids maintaining a separate total-credit value that could become inconsistent when course or enrollment records change.

A separate student specialisation achievement table may be considered later if historical snapshots or reporting requirements justify it.

### Entity Relationship Path

The calculation follows this relationship:

STUDENT
  → STUDENT_ENROLLMENT
  → COURSE_OFFERING
  → COURSE
  → COURSE_SPECIALISATION

The student enrollment identifies the selected course offering.
The course offering identifies the underlying course.
The course identifies its specialisation and credit value.

The student's academic domain is obtained through the STUDENT entity.

## 7. Business Rules

1. Course credits must be associated with the correct course.
2. Every course must be associated with its applicable specialisation.
3. Credits must be grouped by student and course specialisation.
4. The achievement condition is strictly greater than 20 credits.
5. Exactly 20 credits does not qualify.
6. The system must allow employees to view student specialisation information.
7. The system must support filtering by academic domain and specialisation.

## 8. Pending Decisions

1. Should only successfully completed courses count toward specialisation credits, or should all selected courses count?
2. Should failed courses contribute credits?
3. Should repeated courses be counted once or multiple times?
4. Should withdrawn course enrollments be excluded?
5. Should credits from different semesters be accumulated?
6. What should happen if a course's credit value changes after a student has completed it?
7. Should achievement status be calculated dynamically or stored as a historical record?
8. Can a student achieve multiple specialisations?

## 9. Next Step

Review the calculation rules and refine the logical ER diagram to ensure student course enrollment and specialisation calculations are correctly represented.