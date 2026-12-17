# CampusSphere – Database Normalization Analysis

**Document ID:** DB-010  
**Version:** 1.0  
**Status:** Proposed Design  
**Database:** PostgreSQL

## 1. Purpose

This document describes the normalization analysis of the CampusSphere database.

The objective is to organize database entities to minimize redundant data, avoid data anomalies, and maintain data consistency.

The analysis covers:

- First Normal Form (1NF)
- Second Normal Form (2NF)
- Third Normal Form (3NF)

The proposed logical database design is intended to satisfy 3NF wherever applicable.

## 2. Why Normalization Is Required

Database normalization helps prevent the following problems.

### 2.1 Insertion Anomaly

An insertion anomaly occurs when a record cannot be inserted without inserting unrelated information.

### 2.2 Update Anomaly

An update anomaly occurs when the same information is stored in multiple places and must be updated consistently.

### 2.3 Deletion Anomaly

A deletion anomaly occurs when deleting one record unintentionally removes other useful information.

## 3. First Normal Form (1NF)

### Definition

A table satisfies 1NF when:

1. Each column contains atomic values.
2. There are no repeating groups.
3. Each record can be uniquely identified.

### Example: Unnormalized Student Course Data

| student_id | student_name | courses |
|---|---|---|
| 101 | Rahul | DBMS, OS, CN |
| 102 | Priya | DBMS, CN |

The courses column contains multiple values, violating 1NF.

### Proposed Normalized Design

**STUDENT**

| student_id (PK) | student_name |
|---|---|
| 101 | Rahul |
| 102 | Priya |

**STUDENT_ENROLLMENT**

| enrollment_id (PK) | student_id (FK) | offering_id (FK) |
|---|---|---|
| 1 | 101 | 201 |
| 2 | 101 | 202 |
| 3 | 101 | 203 |
| 4 | 102 | 201 |
| 5 | 102 | 203 |

Each enrollment is stored as an individual record.

### CampusSphere Application

The following relationships use separate records instead of storing multiple values in one column:

- Student and course enrollment.
- Course and prerequisite relationships.
- Faculty and course offering assignments.
- Placement offer and eligible domains.
- Placement offer and eligible specialisations.
- Alumni and educational qualifications.
- Alumni and employment records.

These relationships are represented using separate entities or junction tables.

## 4. Second Normal Form (2NF)

### Definition

A table satisfies 2NF when:

1. It satisfies 1NF.
2. Every non-key attribute depends on the whole candidate key, not only a proper subset of a composite candidate key.

### Example: Partial Dependency

Consider the following table.

**STUDENT_COURSE**

| student_id (PK) | course_id (PK) | student_name | course_name | marks |
|---|---|---|---|---|
| 101 | 201 | Rahul | DBMS | 85 |
| 101 | 202 | Rahul | OS | 90 |
| 102 | 201 | Priya | DBMS | 78 |

The composite primary key is:

(student_id, course_id)

Functional dependencies:

- student_id → student_name
- course_id → course_name
- (student_id, course_id) → marks

Student name depends only on student_id.

Course name depends only on course_id.

Therefore, partial dependencies exist.

### Proposed Normalized Design

Separate the information into:

- STUDENT
- COURSE
- STUDENT_ENROLLMENT
- STUDENT_GRADE

Each entity stores information belonging to its own responsibility.

### CampusSphere Application

The database separates:

- Student details from enrollment records.
- Course details from course offerings.
- Faculty details from faculty teaching assignments.
- Bill details from payment transactions.
- Employee salary details from salary disbursement transactions.

This avoids storing unrelated descriptive attributes repeatedly in relationship records.

## 5. Third Normal Form (3NF)

### Definition

A table satisfies 3NF when:

1. It satisfies 2NF.
2. Every non-key attribute depends on the key, the whole key, and nothing but the key.

More formally, for every non-trivial functional dependency X → A, at least one of these must hold:

- X is a superkey.
- A is a prime attribute.

### Example: Transitive Dependency

Consider:

**STUDENT**

| student_id (PK) | student_name | domain_id | domain_name |
|---|---|---|---|
| 101 | Rahul | 1 | M.Tech CSE |
| 102 | Priya | 2 | M.Tech ECE |
| 103 | Amit | 1 | M.Tech CSE |

Functional dependencies:

- student_id → domain_id
- domain_id → domain_name

Therefore:

student_id → domain_id → domain_name

The domain name is transitively dependent on student_id.

### Proposed Normalized Design

Separate the data into:

**STUDENT**

- student_id (PK)
- student_name
- domain_id (FK)

**STUDENT_DOMAIN**

- domain_id (PK)
- domain_name
- capacity
- qualification

Now domain information is stored separately.

### CampusSphere Application

Similar separation is used for:

- STUDENT and STUDENT_DOMAIN.
- EMPLOYEE and DEPARTMENT.
- COURSE and COURSE_SPECIALISATION.
- HOSTEL and HOSTEL_ROOM.
- ORGANISATION and PLACEMENT_OFFER.

This reduces redundant descriptive information.

## 6. Normalization Applied to Major CampusSphere Entities

| Design Area | Normalization Approach |
|---|---|
| Student Management | Student details are separated from course enrollment. |
| Course Management | Course definitions are separated from semester-specific offerings. |
| Course Prerequisites | A separate self-referencing junction entity stores prerequisite relationships. |
| Faculty Management | Faculty profiles are separated from common employee details. |
| Faculty Assignments | A junction entity connects faculty and course offerings. |
| Student Grades | Grade records reference individual student enrollments. |
| Accounts | Student bills and fee payments are stored separately. |
| Salary | Employee salary details and disbursement transactions are separated. |
| Hostel | Hostel, room and room allocation information are represented by separate entities. |
| Placement | Placement offers, eligibility criteria, applications and selections are separated. |
| Alumni | Alumni profiles, qualifications and employment records are represented separately. |

## 7. Proposed Normalization Status

| Normal Form | Design Objective | Proposed Status |
|---|---|---|
| 1NF | Atomic values and no repeating groups | Satisfied in the proposed entity design |
| 2NF | No partial dependency on a proper subset of a candidate key | To be validated against candidate keys |
| 3NF | No transitive dependency of non-key attributes | Target for the logical design |

Final confirmation requires checking all candidate keys and functional dependencies after the complete attribute definitions are finalized.

## 8. Important Design Considerations

Normalization should not be applied mechanically without considering application requirements.

The following points require attention:

1. Historical records should be preserved where required.
2. Course credit changes may require historical credit snapshots.
3. Salary revisions should not overwrite previous salary history.
4. Payment transactions should remain independently traceable.
5. Room allocation history should be preserved.
6. Placement application grade snapshots may be needed for historical reporting.
7. Dynamic specialisation calculations should use the agreed enrollment status rules.

Any deliberate denormalization for performance should be documented separately and supported by a clear reason.

## 9. Conclusion

The CampusSphere logical database design separates major business entities and resolves many-to-many relationships using junction tables.

The design aims to satisfy 1NF, 2NF and 3NF.

A complete normalization validation will be performed after all entity attributes, candidate keys and functional dependencies are finalized.

The next step is to define the detailed logical schema, including column data types, primary keys, foreign keys, unique constraints, check constraints and indexes.