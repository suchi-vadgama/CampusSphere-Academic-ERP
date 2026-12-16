# Business Rules – CampusSphere
## Integrated Academic ERP System

**Document Type:** Business Rules Specification  
**Version:** 1.0  
**Status:** Initial Draft  
**Source:** Original Academic ERP Project Use Cases

---

# 1. Introduction

This document defines the business rules governing the operations of CampusSphere.

Business rules specify the conditions, restrictions, calculations, and validations that must be followed while executing different university operations.

These rules will guide backend business logic, database constraints, and application validation.

# 2. Student Management Rules

### BR-STU-01: Unique Student Roll Number
Every registered student must have a unique roll number.

### BR-STU-02: Domain-Based Roll Number
Student roll numbers must follow the prescribed format based on their academic domain.

Examples:
- IMT20xxxxx
- MS20xxxxx

### BR-STU-03: Course Selection Limit
A student must select a minimum of 4 courses and a maximum of 6 courses.

### BR-STU-04: Course Prerequisite
A student can select a course only if its prerequisite course has already been selected.

### BR-STU-05: Student Timetable
A student's timetable must be generated based on the courses selected by that student.

# 3. Course Management Rules

### BR-CRS-01: Course Capacity
Every course must have a defined enrollment capacity.

The implementation must prevent enrollment beyond the permitted capacity.

### BR-CRS-02: Existing Specialisation
A course must be associated with an existing course specialisation.

### BR-CRS-03: Existing Prerequisite
Course prerequisites must be selected from already existing courses.

### BR-CRS-04: Prerequisite Dependency
When a prerequisite course is updated or deleted, relevant dependent course records must be updated accordingly.

The exact deletion behaviour will be finalized during system design.

### BR-CRS-05: Faculty Schedule Conflict
A faculty member must not be assigned two courses having the same time slot.

### BR-CRS-06: TA Course Eligibility
A faculty member can register a student as a Teaching Assistant only for a course taught by that faculty member.

# 4. Faculty Management Rules

### BR-FAC-01: Unique Faculty Employee ID
Every faculty member must have a unique employee ID.

### BR-FAC-02: Faculty Course Assignment
Faculty members can be assigned courses from the available course records.

### BR-FAC-03: Authorized Grading
Faculty members can grade students enrolled in courses they teach.

### BR-FAC-04: Salary History
Faculty salary disbursements must be maintained as historical records so that salary history and monthly salary slips can be displayed.

# 5. Human Resource Management Rules

### BR-HR-01: Unique Employee ID
Every registered employee must have a unique employee ID.

### BR-HR-02: Department Capacity
An employee can be assigned to a department only when the department has available capacity.

### BR-HR-03: Department Association
Each employee must be associated with a department.

### BR-HR-04: Salary Disbursement Restriction
An accounts employee must not include their own employee record when selecting employees for salary disbursement.

# 6. Administration Rules

### BR-ADM-01: Domain Capacity
Every academic domain must have a defined capacity.

### BR-ADM-02: Domain Qualification
Each academic domain must specify its required qualifications.

### BR-ADM-03: Specialisation Credit Threshold
A student is considered to have a particular specialisation when the cumulative credits of selected courses belonging to that specialisation exceed 20 credits.

**Important:** The original requirement specifies strictly greater than 20 credits, not greater than or equal to 20.

# 7. Accounts and Financial Management Rules

### BR-ACC-01: Multiple Bills
A student may have multiple fee bills.

### BR-ACC-02: Individual Fee Amount
Different students may have different bill amounts.

### BR-ACC-03: Instalment Payments
Students must be allowed to pay their bills through multiple instalments.

### BR-ACC-04: Payment Tracking
Every instalment must be tracked against the corresponding bill's total payment amount.

### BR-ACC-05: Bill History
The system must maintain individual payment records and display the total amount paid and outstanding amount.

### BR-ACC-06: Domain-Based Fee Assignment
Accounts employees must be able to assign a fee to all students belonging to a selected academic domain.

### BR-ACC-07: Faculty Salary Disbursement
Authorized accounts employees must be able to disburse salary to individual faculty members or selected groups of faculty members.

# 8. Hostel Management Rules

### BR-HOS-01: Room Availability
Only available hostel rooms can be allocated to students.

### BR-HOS-02: Room Allocation Status
The system must maintain the allocation status of each hostel room.

### BR-HOS-03: Room Exchange Approval
A room exchange request must be accepted by the other student before the room allocations are swapped.

### BR-HOS-04: Room Exchange Rejection
If the receiving student rejects a room exchange request, the existing room allocations must remain unchanged.

# 9. Alumni and Placement Rules

### BR-PLC-01: Registered Organisation
Alumni employment information and placement offers must reference registered organisations.

### BR-PLC-02: Placement Domain Eligibility
A student's academic domain must satisfy the domain restrictions specified in a placement offer.

### BR-PLC-03: Placement Specialisation Eligibility
A student's specialisation must satisfy the specialisation restrictions specified in a placement offer.

### BR-PLC-04: Minimum Grade Eligibility
A student's calculated grade must satisfy the minimum grade requirement specified in a placement offer, if one is defined.

### BR-PLC-05: Optional Eligibility Restrictions
A placement offer may allow unrestricted domains, specialisations, or minimum grade criteria.

### BR-PLC-06: Placement Intake
Every placement offer must specify a maximum student intake.

### BR-PLC-07: Student Placement Application
Students must submit their CV when applying for a placement offer.

### BR-PLC-08: Placement Selection
Outreach employees must be able to select students for placement offers based on eligibility and application information.

### BR-PLC-09: Placement History
The system must maintain placement information for placed and unplaced students.

# 10. Cross-Module Data Management Rules

### BR-COM-01: Photograph Storage
Student, faculty, and employee photographs must not be stored directly as database BLOBs.

### BR-COM-02: Referential Data Updates
When important records such as student, faculty, or employee details are modified, relevant referenced records must be updated accordingly.

### BR-COM-03: Historical Records
Financial and placement history must remain available for authorized users.

---

# 11. Rules Requiring Further Design Decisions

The original use-case document does not fully specify the following behaviours. These will be finalized before implementation.

| ID | Open design question |
|---|---|
| TBD-01 | Can a student select the same course more than once across semesters? |
| TBD-02 | What happens if a selected prerequisite course is removed? |
| TBD-03 | Can a course be deleted if students are already enrolled? |
| TBD-04 | How should timetable conflicts for students be handled? |
| TBD-05 | What happens if a student has exactly 20 specialisation credits? |
| TBD-06 | Can a fee instalment exceed the outstanding bill amount? |
| TBD-07 | Can a hostel room swap be cancelled after submission? |
| TBD-08 | How is the cumulative student grade calculated for placement eligibility? |
| TBD-09 | How should placement intake limits be enforced when multiple students are selected simultaneously? |
| TBD-10 | What happens to historical records when a student or employee record is modified or deleted? |

# 12. Conclusion

The business rules defined in this document establish the operational constraints of CampusSphere.

They will be translated into backend service validations, database constraints, transaction logic, and automated test cases during implementation.

Unspecified rules will be finalized during system design rather than implemented using arbitrary assumptions.