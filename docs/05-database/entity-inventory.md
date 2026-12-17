# CampusSphere – Entity Inventory

**Document ID:** DB-001  
**Version:** 1.0  
**Status:** Initial Draft  
**Database:** PostgreSQL

## 1. Purpose

This document identifies the candidate entities required for the CampusSphere Academic ERP system.

The entities are derived from the 33 functional requirements and their corresponding use cases.

This inventory is an initial design proposal. Final entities, attributes, and relationships will be confirmed during ER modelling.

## 2. Common and Identity Entities

| Entity | Purpose |
|---|---|
| User | Stores login and authentication-related information. |
| Role | Represents user roles and access categories. |
| User Role | Associates users with roles. |

**Design note:** The original requirements identify different actors but do not define a complete authentication or authorization data model. These are proposed supporting entities.

## 3. Student Management Entities

| Entity | Purpose |
|---|---|
| Student | Stores student personal and academic information. |
| Student Domain | Stores academic domains such as M.Tech CSE and iM.Tech ECE. |
| Student Course Selection | Records courses selected by students. |
| Student Timetable | Represents timetable information derived from course selections and schedules. |

**Design note:** Student Timetable may be derived from course schedules and selections rather than stored as a separate table.

## 4. Course Management Entities

| Entity | Purpose |
|---|---|
| Course | Stores course information, credits, capacity, and schedule. |
| Course Specialisation | Stores specialisations such as Theory & Systems and Data Science. |
| Course Prerequisite | Represents prerequisite relationships between courses. |
| Faculty Course Assignment | Associates faculty members with courses they teach. |
| Course TA Assignment | Records students assigned as Teaching Assistants. |

## 5. Faculty Management Entities

| Entity | Purpose |
|---|---|
| Faculty | Stores faculty member information. |
| Student Grade | Stores marks or grades awarded to students for courses. |

**Design note:** Faculty course assignments may be shared with Course Management rather than duplicated.

## 6. Human Resource Management Entities

| Entity | Purpose |
|---|---|
| Employee | Stores university employee information. |
| Department | Stores university department information and employee capacity. |

## 7. Administration Entities

| Entity | Purpose |
|---|---|
| Student Domain | Stores domain information and capacity. |
| Student Specialisation | Represents the specialisation achieved by a student. |

**Design note:** Student Domain is shared with Student Management. Student Specialisation may be derived from accumulated course credits rather than maintained as an independent record.

## 8. Accounts and Financial Management Entities

| Entity | Purpose |
|---|---|
| Student Fee | Stores fee details assigned to students. |
| Student Bill | Represents an individual bill issued to a student. |
| Fee Payment | Records individual instalment payments. |
| Salary | Stores employee or faculty salary details. |
| Salary Disbursement | Records salary payments and disbursement history. |

## 9. Hostel Management Entities

| Entity | Purpose |
|---|---|
| Hostel | Represents a hostel building or facility. |
| Hostel Room | Stores room information, including floor and capacity. |
| Room Allocation | Records student room allocations. |
| Room Swap Request | Records requests between students to exchange room allocations. |

## 10. Alumni and Placement Management Entities

| Entity | Purpose |
|---|---|
| Organisation | Stores organisation details, HR contact information, and address. |
| Alumni Profile | Stores additional information associated with an alumnus. |
| Educational Qualification | Stores further educational qualifications of alumni. |
| Alumni Employment | Associates alumni with organisations and positions held. |
| Placement Offer | Stores organisation placement offers and eligibility criteria. |
| Placement Offer Domain | Associates placement offers with eligible academic domains. |
| Placement Offer Specialisation | Associates placement offers with eligible specialisations. |
| Placement Application | Records student applications for placement offers and associated CV information. |
| Placement Selection | Records students selected for placement offers. |

## 11. Initial Entity Count

The inventory contains candidate entities across all eight functional modules, along with common identity entities.

Some entries may become derived views, relationship tables, or attributes instead of independent database tables.

The final table count will be determined after relationship analysis and normalization.

## 12. Design Considerations

1. Each persistent entity should have a suitable primary key.
2. Relationships between entities should be represented using foreign keys or relationship tables where appropriate.
3. Many-to-many relationships should be modelled explicitly.
4. Student and faculty photographs should not be stored directly as database BLOBs, as specified in the original requirements.
5. Historical information should be considered when designing records such as fee payments, salary disbursements, room allocations, and placement applications.
6. Calculated information should not automatically be stored as independent data if it can reliably be derived from other records.
7. Shared entities should be modelled once and reused across modules.

## 13. Next Step

The next database design activity is to identify relationships and cardinalities between the candidate entities and prepare the CampusSphere Entity Relationship Diagram (ERD).