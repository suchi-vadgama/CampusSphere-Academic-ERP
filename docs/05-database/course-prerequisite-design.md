# CampusSphere – Course Prerequisite Database Design

**Document ID:** DB-005  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document defines the proposed database structure for managing course prerequisites in CampusSphere.

The design is based on the Student Course Selection and Course Creation requirements.

## 2. Requirement Reference

**FR-STU-03: Student Course Selection**

Students must be able to select a course only if its prerequisite course has already been selected.

**FR-CRS-02: Course Creation**

Administrative employees can define prerequisites by selecting from already existing courses.

## 3. Problem Statement

A course may have multiple prerequisite courses.

A course may also act as a prerequisite for multiple other courses.

Therefore, a direct one-to-one relationship between courses and prerequisites is insufficient.

The database must support a many-to-many self-referencing relationship.

## 4. Proposed Entity: COURSE_PREREQUISITE

| Attribute | Description |
|---|---|
| course_id (PK, FK) | Course that requires a prerequisite |
| prerequisite_course_id (PK, FK) | Course that must already be selected |

Both attributes reference COURSE(course_id).

The combination of both columns forms a composite primary key.

## 5. Example Records

| course_id | prerequisite_course_id |
|---|---|
| 102 | 101 |
| 103 | 102 |
| 104 | 101 |
| 104 | 103 |

Interpretation:

- Course 102 requires Course 101.
- Course 103 requires Course 102.
- Course 104 requires both Courses 101 and 103.

## 6. Proposed Relationship

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Course | Has prerequisite | Course | M:N self-referencing |

## 7. Business Rules and Constraints

1. Prerequisites must reference existing courses.
2. A course must not be its own prerequisite.
3. Duplicate prerequisite relationships must not be allowed.
4. A course may have multiple prerequisites.
5. A course may be a prerequisite for multiple other courses.
6. Prerequisite relationships must be considered during student course selection.
7. The system must prevent prerequisite cycles, such as Course A requiring Course B while Course B requires Course A.

## 8. Prerequisite Validation

When a student attempts to select a course:

1. The system retrieves the prerequisite courses associated with the requested course.
2. The system checks whether the student has already selected the required prerequisite course or courses.
3. If the prerequisite condition is satisfied, the course can proceed through the selection workflow.
4. Otherwise, the system rejects the selection and displays the missing prerequisite information.

The original requirement refers to prior course selection. It does not explicitly require successful completion or passing of the prerequisite.

## 9. Pending Decisions

1. Can a course have multiple prerequisites, all of which must be selected?
2. Can prerequisite relationships change after students have selected courses?
3. Should prerequisite validation consider previous semesters?
4. Can a student select a prerequisite and its dependent course in the same selection process?
5. Should the system validate prerequisite cycles when an administrative employee creates or modifies prerequisites?
6. What should happen when a prerequisite course is deleted?
7. Should prerequisite relationships apply to course offerings or permanent course definitions?
8. Should prerequisite relationships be stored against permanent courses or semester-specific course offerings?

**Proposed decision:** Store prerequisite relationships against permanent COURSE records using COURSE_PREREQUISITE. Validate student enrollment history when checking prerequisites for a new offering.

**Reason:** The prerequisite relationship describes an academic dependency between courses, rather than between particular semester offerings.

**Status:** Proposed, pending confirmation.

10. How should prerequisite validation work with semester-specific enrollments?

**Proposed approach:** Check whether the student has previously selected or enrolled in the required prerequisite course. Do not require a passing grade unless the academic rules explicitly confirm this.

**Status:** Pending confirmation.

## 10. Next Step

Integrate COURSE_PREREQUISITE into the logical ER diagram and define the validation constraints before implementing the PostgreSQL schema.