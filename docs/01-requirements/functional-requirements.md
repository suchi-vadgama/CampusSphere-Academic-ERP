# Functional Requirements Specification (FRS)
## CampusSphere – Integrated Academic ERP System

**Document Type:** Functional Requirements Specification  
**Version:** 1.0  
**Status:** Initial Draft  
**Source:** Original Academic ERP Project Use Cases

---

# 1. Introduction

This document describes the functional requirements of CampusSphere, an integrated University ERP system.

It defines the functionalities that the system must provide to its different users, including students, faculty members, administrative employees, HR employees, accounts employees, estate employees, and outreach department employees.

The requirements are organized into eight functional modules.

# 2. Student Management Module

## FR-STU-01: Student Admission

**Actor:** Administrative Department Employee

The system shall allow the administrative department employee to register a new student by collecting student details, photograph, and academic domain.

- The photograph must not be stored directly as a database BLOB.
- The student domain must be selected from available domains.
- The system shall generate a unique roll number based on the selected domain.
- Roll numbers shall follow the prescribed domain-specific pattern, such as IMT20xxxxx or MS20xxxxx.

## FR-STU-02: Student Details Modification

**Actor:** Administrative Department Employee

The system shall allow authorized employees to modify student information, including:

- Personal details.
- Roll number.
- Photograph.
- Academic domain.

Any changes to student information must be reflected in the relevant referenced records and tables.

## FR-STU-03: Student Course Selection

**Actor:** Student

The system shall display available courses along with their associated professors and prerequisites.

- Students shall be allowed to select a minimum of four and a maximum of six courses.
- A student shall only be allowed to select a course if its prerequisite course has already been selected.
- The system shall maintain the student's course selections.

## FR-STU-04: Student Timetable

**Actor:** Student

The system shall display an individual student's timetable based on the courses selected by that student.

The timetable shall include:

- Course details.
- Faculty information.
- Room number.
- Course specialisation.

---

# 3. Course Management Module

## FR-CRS-01: Course Specialisation Management

**Actor:** Administrative Department Employee

The system shall support CRUD operations for course specialisations.

Examples include:

- Theory & Systems.
- Data Science.

Upon selecting a specialisation, the system shall display all courses registered under it.

## FR-CRS-02: Course Creation

**Actor:** Administrative Department Employee

The system shall allow authorized administrative employees to create new courses.

The course information shall include:

- Course details.
- Credits.
- Capacity.
- Schedule.
- Specialisation.
- Prerequisites.

Specialisations shall be selected from existing specialisations, and prerequisites shall be selected from already existing courses.

## FR-CRS-03: Course Update and Deletion

**Actor:** Administrative Department Employee

The system shall display registered courses and allow authorized employees to update or delete them.

When a prerequisite course is updated or deleted, the corresponding changes must be propagated to all relevant dependent records.

## FR-CRS-04: Course TA Registration

**Actor:** Faculty Member

The system shall allow faculty members to register a student as a Teaching Assistant (TA).

- Faculty members shall select a student.
- The TA shall be allocated to a particular course.
- The course must be selected from the courses taught by that faculty member.

## FR-CRS-05: Course Timetable

**Actor:** Student / Faculty / Administrative User

The system shall display the timetable of a selected academic domain, such as M.Tech CSE or iM.Tech ECE.

The timetable shall display the faculty associated with every course.

Upon selecting a course, the system shall display the list of enrolled students.

---

# 4. Faculty Management Module

## FR-FAC-01: Faculty Registration

**Actor:** Administrative Department Employee

The system shall allow faculty registration by collecting faculty information, photograph, and assigned courses.

- Faculty photographs shall not be stored as database BLOBs.
- Faculty members shall be assigned unique employee IDs.
- Courses shall be selected from available courses.
- The system shall prevent assigning two courses to a faculty member if they have the same time slot.

## FR-FAC-02: Faculty Details Modification

**Actor:** Administrative Department Employee

The system shall allow modification of faculty information, including:

- Personal details.
- Employee ID.
- Photograph.
- Assigned courses.

Changes shall be reflected in relevant referenced records and tables.

## FR-FAC-03: Faculty Grading

**Actor:** Faculty Member

The system shall allow faculty members to grade students enrolled in the courses they teach.

- Faculty members shall log in.
- They shall select one of their assigned courses.
- The system shall display enrolled students.
- Faculty members shall be able to grade an individual student or a group of students.

## FR-FAC-04: Faculty Timetable

**Actor:** Faculty Member

The system shall display the timetable of all courses taught by the logged-in faculty member.

The timetable shall include:

- Course information.
- Specialisation.
- Room number.

Upon selecting a course, the faculty member shall be able to view the enrolled students.

## FR-FAC-05: Faculty Salary History

**Actor:** Faculty Member

The system shall allow faculty members to:

- View their salary details.
- View salary disbursement history.
- Download the salary slip for a selected month.

---

# 5. Human Resource Management Module

## FR-HR-01: Department Management

**Actor:** Authorized Employee

The system shall support CRUD operations for university departments.

Examples include:

- Administration.
- Accounts.
- Other university departments.

Each department shall have a defined employee capacity.

Upon selecting a department, the system shall display all employees associated with that department.

## FR-HR-02: Employee Management

**Actor:** HR / Authorized Employee

The system shall allow employee registration and modification.

During registration, the system shall collect:

- Employee details.
- Photograph.
- Department assignment.

Additional requirements:

- Employee photographs shall not be stored as BLOBs.
- Unique employee IDs shall be assigned.
- Department capacity shall be checked before assigning employees.
- Authorized employees shall be able to modify employee information, employee IDs, photographs, and department assignments.

## FR-HR-03: Employee Salary History

**Actor:** Employee

The system shall allow employees to:

- View their salary.
- View salary disbursement history.
- Download salary slips for selected months.

## FR-HR-04: Employee Salary Disbursement

**Actor:** Accounts Department Employee

The system shall allow authorized accounts employees to modify employee salary details and disburse salaries.

The system shall support:

- Salary disbursement for an individual employee.
- Salary disbursement for a selected group of employees.

The logged-in employee must not be included in the salary disbursement selection.

---

# 6. Administration Module

## FR-ADM-01: Student Domain Management

**Actor:** Administrative Department Employee

The system shall allow authorized employees to create and modify academic domains.

Each domain shall contain:

- Domain name.
- Capacity.
- Required qualifications.

The system shall also allow employees to view students belonging to a selected domain.

## FR-ADM-02: Student Specialisation Calculation

**Actor:** Administrative Department Employee

The system shall calculate the specialisation of students based on the courses they have selected.

A student shall be considered to have a specialisation within a particular domain when the cumulative credits of selected courses belonging to that specialisation exceed 20 credits.

The system shall allow employees to view:

- Specialisations of all students.
- Students filtered by domain.
- Students filtered by specialisation.
- Students filtered using other available criteria.

---

# 7. Accounts and Financial Management Module

## FR-ACC-01: Student Fee Payment

**Actor:** Student

The system shall allow students to log in and view their outstanding bills.

- Students may have different bill amounts.
- A student may have multiple bills.
- Students shall be able to pay bills in multiple instalments.
- Each instalment shall be tracked against the total bill amount.

## FR-ACC-02: Fee Details Management

**Actor:** Accounts Department Employee

The system shall provide CRUD operations for student fee records.

Authorized employees shall be able to:

- Create fee records for individual students.
- Modify existing fee details.
- Delete fee details.
- Assign fees to all students belonging to a selected academic domain.

## FR-ACC-03: Student Bill History

**Actor:** Student

The system shall allow students to view their outstanding bills and previously paid bills.

The system shall display:

- Individual instalment payments.
- Total amount paid.
- Outstanding amount.
- Previous bill records.

Students shall also be able to download fee receipts.

## FR-ACC-04: Faculty Salary Disbursement

**Actor:** Accounts Department Employee

The system shall allow authorized accounts employees to modify faculty salary details and disburse salaries.

The system shall support salary disbursement for:

- An individual faculty member.
- A selected group of faculty members.

---

# 8. Hostel Management Module

## FR-HOS-01: Student Hostel Room Allocation

**Actor:** Estate Department Employee

The system shall allow estate employees to view all hostel rooms and their allocation status.

The system shall display:

- Room details.
- Allocated student information.
- Room availability.

Authorized employees shall be able to:

- Allocate available rooms to students.
- Modify existing room allocations.
- Filter rooms by availability.
- Filter rooms by floor and other available criteria.

## FR-HOS-02: Student Room Swapping Application

**Actor:** Student

The system shall allow students to request a room exchange with another student.

The workflow shall include:

1. A student submits a room exchange request.
2. The other student receives the request after logging in.
3. The receiving student can accept or reject the request.
4. If accepted, the system shall swap the room allocation details and update the relevant records.

---

# 9. Alumni and Placement Management Module

## FR-PLC-01: Organisation Registration

**Actor:** Outreach Department Employee

The system shall allow outreach employees to register organisations.

Organisation information shall include:

- Organisation details.
- HR contact information.
- Address.

The system shall support viewing, searching, modification, and deletion of organisation records.

## FR-PLC-02: Alumni Registration

**Actor:** Alumni / Authorized User

The system shall allow alumni registration by searching for an alumnus using graduation year and name.

Additional information shall include:

- Contact details.
- Further educational qualifications.
- Organisations previously worked for or currently working for.
- Positions held in those organisations.

Organisations shall be selected from the existing organisation records.

## FR-PLC-03: Alumni Details Modification

**Actor:** Alumni

The system shall allow alumni to log in and modify their information.

Alumni shall be able to:

- Update contact information.
- Update educational qualifications.
- Add organisations.
- Modify organisation details.
- Delete organisation associations.

Organisations shall be selected from available registered organisations.

## FR-PLC-04: Placement Offer Creation

**Actor:** Outreach Department Employee

The system shall allow outreach employees to create placement offers.

Offer information shall include:

- Organisation.
- Eligible academic domains.
- Eligible specialisations.
- Minimum grade.
- Maximum student intake.

The system shall support selecting multiple domains and specialisations or leaving these criteria unrestricted.

Minimum grade criteria may also be left unrestricted.

## FR-PLC-05: Student Placement Application

**Actor:** Student

The system shall display placement offers for which a student is eligible.

Eligibility shall be determined using:

- Student academic domain.
- Student specialisation.
- Grade calculated using course grades up to the application date.
- Other applicable offer criteria.

Students shall be able to apply for eligible offers by uploading their CV.

The system shall automatically store relevant student information, including academic grade and personal details, with the application.

## FR-PLC-06: Placement Student Selection

**Actor:** Outreach Department Employee

The system shall allow outreach employees to view placement offers and associated student information.

The system shall display:

- Eligible students.
- Students who have applied.
- Student grades.
- Specialisations.
- Academic domains.

Employees shall be able to filter students using these criteria and select students for particular placement offers.

## FR-PLC-07: Placement History

**Actor:** Outreach Department Employee

The system shall allow outreach employees to view the placement history of placed and unplaced students.

The information shall be filterable by:

- Organisation.
- Placement year.
- Academic domain.
- Other available criteria.

Upon selecting an organisation, the system shall display placement history and alumni currently working at that organisation.

---

# 10. Functional Requirement Summary

| Module | Requirement Count |
|---|---:|
| Student Management | 4 |
| Course Management | 5 |
| Faculty Management | 5 |
| Human Resources | 4 |
| Administration | 2 |
| Accounts | 4 |
| Hostel Management | 2 |
| Alumni and Placement | 7 |
| **Total** | **33** |

---

# 11. Requirement Traceability

Every functional requirement has a unique identifier.

These identifiers will be reused in:

- Detailed use-case specifications.
- API endpoint documentation.
- Database design references.
- Implementation tracking.
- Test cases.

This will help maintain traceability between the original requirements and their implementation.