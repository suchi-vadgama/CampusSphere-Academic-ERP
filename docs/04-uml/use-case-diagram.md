# UML Use Case Diagram – CampusSphere

**Document ID:** UML-002  
**Project:** CampusSphere Academic ERP  
**Diagram Type:** System Use Case Overview  
**Source:** Academic ERP Project Usecases.pdf

## 1. Purpose

This document identifies the actors who interact with CampusSphere and the major use cases supported by the system.

The use cases are derived from the original Academic ERP requirements.

## 2. Actors

1. Student
2. Faculty
3. Admin Department Employee
4. Accounts Department Employee
5. Estate Department Employee
6. Outreach Department Employee
7. Alumni
8. Employee

## 3. Actor Responsibilities

- Student: course selection, timetable, fee payment, hostel room swapping and placement application.
- Faculty: grading, TA registration, timetable and salary history.
- Admin Department Employee: course specialisation, course management and student domain management.
- Accounts Department Employee: fee management and salary disbursement.
- Estate Department Employee: hostel room allocation.
- Outreach Department Employee: organisation and placement management.
- Alumni: alumni registration and profile updates.
- Employee: viewing salary history.

## 4. Unspecified Actors

The original requirements do not explicitly identify the actor for:
- Department CRUD.
- Employee CRUD.
- Course timetable viewing.

These actors will be confirmed during detailed use-case analysis.

## 5. Diagram Source


```mermaid
flowchart LR

    Student["Student"]
    Faculty["Faculty"]
    AdminEmp["Admin Department Employee"]
    AccountsEmp["Accounts Department Employee"]
    EstateEmp["Estate Department Employee"]
    OutreachEmp["Outreach Department Employee"]
    Alumni["Alumni"]
    Employee["Employee"]
    TBD["Actor not specified in source"]

    subgraph ST["1. Student"]
        ST1(["1.1 Student Admission"])
        ST2(["1.2 Student Details Modify"])
        ST3(["1.3 Student Course Selection"])
        ST4(["1.4 Student Timetable"])
    end

    subgraph CO["2. Course"]
        CO1(["2.1 Course Specialisation CRUD"])
        CO2(["2.2 Course Creation"])
        CO3(["2.3 Course Update/Delete"])
        CO4(["2.4 Course TA Registration"])
        CO5(["2.5 Course Timetable"])
    end

    subgraph FA["3. Faculty"]
        FA1(["3.1 Faculty Registration"])
        FA2(["3.2 Faculty Details Modify"])
        FA3(["3.3 Faculty Grade Students"])
        FA4(["3.4 Faculty Display Timetable"])
        FA5(["3.5 Faculty View Salary History"])
    end

    subgraph HR["4. Human Resources"]
        HR1(["4.1 Department CRUD"])
        HR2(["4.2 Employee CRUD"])
        HR3(["4.3 Employee View Salary History"])
        HR4(["4.4 Employee Disburse Salary"])
    end

    subgraph AD["5. Admin"]
        AD1(["5.1 Student Domain CRUD"])
        AD2(["5.2 Compute Student Specialisation"])
    end

    subgraph AC["6. Accounts"]
        AC1(["6.1 Student Fee Payment"])
        AC2(["6.2 CRUD Fee Details"])
        AC3(["6.3 Student View Bill History"])
        AC4(["6.4 Faculty Disburse Salary"])
    end

    subgraph HO["7. Hostel"]
        HO1(["7.1 Student Hostel Room Allocation"])
        HO2(["7.2 Student Room Swapping"])
    end

    subgraph PL["8. Alumni and Placement"]
        PL1(["8.1 Organisation Registration"])
        PL2(["8.2 Alumni Registration"])
        PL3(["8.3 Alumni Details Update"])
        PL4(["8.4 Placement Add Offer"])
        PL5(["8.5 Placement Student Application"])
        PL6(["8.6 Placement Student Selection"])
        PL7(["8.7 Placement History"])
    end

    Student --> ST1
    Student --> ST2
    Student --> ST3
    Student --> ST4
    Student --> AC1
    Student --> AC3
    Student --> HO2
    Student --> PL5

    Faculty --> CO4
    Faculty --> FA1
    Faculty --> FA2
    Faculty --> FA3
    Faculty --> FA4
    Faculty --> FA5

    AdminEmp --> CO1
    AdminEmp --> CO2
    AdminEmp --> CO3
    AdminEmp --> AD1
    AdminEmp --> AD2

    AccountsEmp --> HR4
    AccountsEmp --> AC2
    AccountsEmp --> AC4

    EstateEmp --> HO1

    OutreachEmp --> PL1
    OutreachEmp --> PL4
    OutreachEmp --> PL6
    OutreachEmp --> PL7

    Alumni --> PL2
    Alumni --> PL3

    Employee --> HR3

    TBD --> HR1
    TBD --> HR2
    TBD --> CO5
```
