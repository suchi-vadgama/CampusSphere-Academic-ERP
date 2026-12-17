# Requirement Traceability Matrix (RTM)

## CampusSphere – Integrated Academic ERP System

**Document ID:** RTM-001  
**Version:** 1.0  
**Status:** Initial Draft

## 1. Introduction

The Requirement Traceability Matrix (RTM) establishes a relationship between the functional requirements and their corresponding detailed use-case specifications.

It helps ensure that every functional requirement is documented and can be traced throughout system design, implementation, and testing.

## 2. Traceability Matrix

### 2.1 Student Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-STU-01 | Student Admission | UC-STU-01 | UC-STU-01-student-admission.md |
| FR-STU-02 | Student Details Modification | UC-STU-02 | UC-STU-02-student-details-modification.md |
| FR-STU-03 | Student Course Selection | UC-STU-03 | UC-STU-03-course-selection.md |
| FR-STU-04 | Student Timetable | UC-STU-04 | UC-STU-04-student-timetable.md |

### 2.2 Course Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-CRS-01 | Course Specialisation Management | UC-CRS-01 | UC-CRS-01-course-specialisation-crud.md |
| FR-CRS-02 | Course Creation | UC-CRS-02 | UC-CRS-02-course-creation.md |
| FR-CRS-03 | Course Update and Deletion | UC-CRS-03 | UC-CRS-03-course-update-deletion.md |
| FR-CRS-04 | Course TA Registration | UC-CRS-04 | UC-CRS-04-course-ta-registration.md |
| FR-CRS-05 | Course Timetable | UC-CRS-05 | UC-CRS-05-course-timetable.md |

### 2.3 Faculty Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-FAC-01 | Faculty Registration | UC-FAC-01 | UC-FAC-01-faculty-registration.md |
| FR-FAC-02 | Faculty Details Modification | UC-FAC-02 | UC-FAC-02-faculty-details-modification.md |
| FR-FAC-03 | Faculty Grading | UC-FAC-03 | UC-FAC-03-faculty-grade-students.md |
| FR-FAC-04 | Faculty Timetable | UC-FAC-04 | UC-FAC-04-faculty-display-timetable.md |
| FR-FAC-05 | Faculty Salary History | UC-FAC-05 | UC-FAC-05-faculty-view-salary-history.md |

### 2.4 Human Resource Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-HR-01 | Department Management | UC-HR-01 | UC-HR-01-department-crud.md |
| FR-HR-02 | Employee Management | UC-HR-02 | UC-HR-02-employee-crud.md |
| FR-HR-03 | Employee Salary History | UC-HR-03 | UC-HR-03-employee-view-salary-history.md |
| FR-HR-04 | Employee Salary Disbursement | UC-HR-04 | UC-HR-04-employee-disburse-salary.md |

### 2.5 Administration

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-ADM-01 | Student Domain Management | UC-ADM-01 | UC-ADM-01-student-domain-crud.md |
| FR-ADM-02 | Compute Student Specialisation | UC-ADM-02 | UC-ADM-02-compute-student-specialisation.md |

### 2.6 Accounts and Financial Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-ACC-01 | Student Fee Payment | UC-ACC-01 | UC-ACC-01-student-fee-payment.md |
| FR-ACC-02 | Fee Details Management | UC-ACC-02 | UC-ACC-02-fee-details-management.md |
| FR-ACC-03 | Student Bill History | UC-ACC-03 | UC-ACC-03-student-view-bill-history.md |
| FR-ACC-04 | Faculty Salary Disbursement | UC-ACC-04 | UC-ACC-04-faculty-salary-disbursement.md |

### 2.7 Hostel Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-HOS-01 | Student Hostel Room Allocation | UC-HOS-01 | UC-HOS-01-student-hostel-room-allocation.md |
| FR-HOS-02 | Student Room Swapping Application | UC-HOS-02 | UC-HOS-02-student-room-swapping-application.md |

### 2.8 Alumni and Placement Management

| Requirement ID | Functional Requirement | Use Case ID | Use Case Document |
|---|---|---|---|
| FR-PLC-01 | Organisation Registration | UC-PLC-01 | UC-PLC-01-organisation-registration.md |
| FR-PLC-02 | Alumni Registration | UC-PLC-02 | UC-PLC-02-alumni-registration.md |
| FR-PLC-03 | Alumni Details Modification | UC-PLC-03 | UC-PLC-03-alumni-details-modification.md |
| FR-PLC-04 | Placement Offer Creation | UC-PLC-04 | UC-PLC-04-placement-offer-creation.md |
| FR-PLC-05 | Student Placement Application | UC-PLC-05 | UC-PLC-05-student-placement-application.md |
| FR-PLC-06 | Placement Student Selection | UC-PLC-06 | UC-PLC-06-placement-student-selection.md |
| FR-PLC-07 | Placement History | UC-PLC-07 | UC-PLC-07-placement-history.md |

## 3. Traceability Summary

| Module | Functional Requirements | Use Cases | Status |
|---|---:|---:|---|
| Student Management | 4 | 4 | Documented |
| Course Management | 5 | 5 | Documented |
| Faculty Management | 5 | 5 | Documented |
| Human Resources | 4 | 4 | Documented |
| Administration | 2 | 2 | Documented |
| Accounts | 4 | 4 | Documented |
| Hostel Management | 2 | 2 | Documented |
| Alumni and Placement | 7 | 7 | Documented |
| **Total** | **33** | **33** | **Documented** |

## 4. Future Traceability

The following columns can be extended as the project progresses:

| Traceability Level | Purpose |
|---|---|
| Functional Requirement | Identifies what the system must do |
| Use Case | Describes how an actor interacts with the system |
| Design Component | Identifies the responsible backend module or frontend component |
| API Endpoint | Identifies the REST API implementing the requirement |
| Database Entity | Identifies the database tables supporting the requirement |
| Test Case | Verifies that the requirement works correctly |
| Implementation Status | Tracks development progress |

## 5. Conclusion

The initial traceability matrix maps all 33 functional requirements to their corresponding detailed use-case specifications across eight modules.

This matrix will be extended during architecture refinement, database design, API development, implementation, and testing.

A requirement should not be considered fully implemented until its corresponding functionality has been verified through testing.