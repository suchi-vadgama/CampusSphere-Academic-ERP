# CampusSphere – Entity Relationship Analysis

**Document ID:** DB-002  
**Version:** 1.0  
**Status:** Initial Draft

## 1. Purpose

This document identifies relationships between the candidate entities of CampusSphere.

It describes relationship types and cardinalities that will be used to prepare the Entity Relationship Diagram.

## 2. Relationship Types

| Relationship Type | Meaning |
|---|---|
| One-to-One (1:1) | One record is associated with at most one record on the other side. |
| One-to-Many (1:N) | One record can be associated with multiple records on the other side. |
| Many-to-Many (M:N) | Multiple records on both sides can be associated. |

## 3. Student Management Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Student Domain | Contains | Student | 1:N |
| Student | Selects | Course | M:N |
| Student | Receives grades for | Course | M:N |
| Student | Has | Student Specialisation | 1:N (proposed) |

## 4. Course Management Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Course Specialisation | Contains | Course | 1:N |
| Course | Has prerequisite | Course | M:N (self-referencing) |
| Faculty | Teaches | Course | M:N |
| Faculty | Registers TA for | Course | 1:N or M:N depending on assignment rules |
| Student | Is assigned as TA to | Course | M:N |

## 5. Faculty and HR Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Department | Has | Employee | 1:N |
| Faculty | Is associated with | Department | N:1 (proposed) |
| Faculty | Teaches | Course | M:N |

## 6. Accounts Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Student | Has | Student Bill | 1:N |
| Student Bill | Has | Fee Payment | 1:N |
| Employee | Has | Salary Disbursement | 1:N |
| Faculty | Has | Salary Disbursement | 1:N |

**Design note:** Faculty and other employees may share a common employee identity model. The exact salary and employee relationship structure will be decided during schema design.

## 7. Hostel Management Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Hostel | Contains | Hostel Room | 1:N |
| Student | Has | Room Allocation | 1:N over time |
| Hostel Room | Has | Room Allocation | 1:N over time |
| Student | Sends room swap request to | Student | M:N (self-referencing) |

## 8. Alumni and Placement Relationships

| Entity A | Relationship | Entity B | Cardinality |
|---|---|---|---|
| Organisation | Has | Placement Offer | 1:N |
| Student | Submits | Placement Application | 1:N |
| Placement Offer | Receives | Placement Application | 1:N |
| Placement Offer | Specifies | Student Domain | M:N |
| Placement Offer | Specifies | Course Specialisation | M:N |
| Student | Has | Placement Selection | 1:N (proposed) |
| Placement Offer | Has | Placement Selection | 1:N |
| Alumni | Has | Educational Qualification | 1:N |
| Alumni | Has employment record at | Organisation | M:N |

## 9. Junction Tables

The following candidate relationships require associative entities or junction tables:

| Relationship | Candidate Junction Entity |
|---|---|
| Student–Course | Student Course Selection |
| Faculty–Course | Faculty Course Assignment |
| Course–Course Prerequisite | Course Prerequisite |
| Placement Offer–Student Domain | Placement Offer Domain |
| Placement Offer–Specialisation | Placement Offer Specialisation |
| Alumni–Organisation | Alumni Employment |

## 10. Important Design Decisions to Resolve

1. Whether a student can select the same course in multiple semesters.
2. Whether faculty can teach the same course in multiple semesters.
3. Whether a course can have multiple prerequisites.
4. Whether student grades need a separate record for each course and semester.
5. Whether room allocations must preserve complete historical records.
6. Whether room swap requests require additional approval.
7. Whether faculty and employees should share a common employee entity.
8. Whether placement selections represent shortlisting or final placement.
9. Whether alumni employment records need start dates, end dates, and current employment status.
10. Whether student specialisation should be calculated dynamically or stored.

## 11. Next Step

Use these relationships and unresolved design decisions to prepare the CampusSphere Entity Relationship Diagram (ERD).

The ERD will define entities, attributes, primary keys, foreign keys, and relationship cardinalities.