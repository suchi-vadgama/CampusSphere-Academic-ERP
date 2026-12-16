# UC-STU-01 – Student Admission

**Project:** CampusSphere Academic ERP  
**Module:** Student  
**Use Case ID:** UC-STU-01  
**Use Case Name:** Student Admission  
**Primary Actor:** Not specified in original requirements  
**Source:** Academic ERP Project Usecases.pdf – Section 1.1

## 1. Description

This use case allows a new student to be registered in the Academic ERP system.

The system collects the student's details, photograph and academic domain. Based on the selected domain, the system automatically assigns a unique roll number.

## 2. Preconditions

- The system must have available academic domains for selection.

*Note: This is an inferred system prerequisite. The original requirements do not explicitly list preconditions.*

## 3. Main Success Flow

1. The admission operator opens the student admission functionality.
2. The system requests the student's details.
3. The operator enters the required student information.
4. The operator provides the student's photograph.
5. The operator selects the student's academic domain from a dropdown list.
6. The system identifies the selected domain.
7. The system generates a unique roll number based on the selected domain.
8. The system registers the student with the provided details and generated roll number.

*Note: "Admission operator" is a placeholder for the actor, which must be confirmed because the original requirements do not identify who performs admission.*

## 4. Business Rules

- Student details must be collected during admission.
- A student photograph must be collected.
- The photograph must not be stored as a BLOB in the database.
- The student domain must be selected from a dropdown list.
- A unique roll number must be automatically assigned.
- The roll number format must follow the selected domain's pattern.

## 5. Roll Number Examples

| Academic Domain | Example Pattern |
|---|---|
| iM.Tech CSE | IMT20xxxxx |
| M.Tech ECE | MS20xxxxx |

The exact sequence-generation and uniqueness rules require further design decisions.

## 6. Alternative and Exception Flows

**A1 – Domain Not Selected**

1. The admission operator attempts to register a student without selecting a domain.
2. The system should prevent registration until a domain is selected.

*This validation is inferred from the requirement that a domain must be selected.*

**A2 – Roll Number Conflict**

1. The system generates a roll number.
2. The generated roll number conflicts with an existing student record.
3. The system must ensure that the assigned roll number remains unique.

*The exact retry or sequence-generation mechanism is not specified in the original requirements.*

## 7. Postconditions

- A student record is registered.
- A unique roll number is assigned.
- The student is associated with the selected academic domain.
- The photograph is handled without storing it as a database BLOB.

## 8. Open Design Questions

- Which role is responsible for student admission?
- Which student details are mandatory?
- How is the roll number sequence generated?
- Where will student photographs be stored?
- Can the same student be admitted again after withdrawal or graduation?