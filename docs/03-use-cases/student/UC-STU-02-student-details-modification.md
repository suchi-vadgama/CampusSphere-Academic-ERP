# UC-STU-02 – Student Details Modification

**Project:** CampusSphere Academic ERP  
**Module:** Student  
**Use Case ID:** UC-STU-02  
**Use Case Name:** Student Details Modification  
**Primary Actor:** Not specified in original requirements  
**Source:** Academic ERP Project Usecases.pdf – Section 1.2

## 1. Description

This use case allows the modification of an existing student's information, including the student's roll number, photograph and academic domain.

The system must update the referenced tables accordingly when student details are modified.

## 2. Preconditions

- The student record must already exist.
- The system must be able to identify the student whose details are being modified.

*These are inferred prerequisites for modifying an existing record.*

## 3. Main Success Flow

1. The operator opens the student details modification functionality.
2. The system displays the existing student details.
3. The operator selects the student whose information needs to be modified.
4. The system displays the student's current information.
5. The operator modifies the required student details.
6. The operator may modify the student's roll number.
7. The operator may update the student's photograph.
8. The operator may change the student's academic domain using the available domain selection.
9. The system updates the student record.
10. The system updates the referenced tables accordingly.

*Note: The original requirements do not explicitly identify the operator.*

## 4. Business Rules

- All student details must be modifiable.
- The roll number must be modifiable.
- The photograph must be modifiable.
- The academic domain must be modifiable.
- Referenced tables must be updated accordingly.
- Student photographs must not be stored as database BLOBs, consistent with the admission requirement.

## 5. Alternative and Exception Flows

**A1 – Student Record Not Found**

1. The operator attempts to modify a student.
2. The system cannot find the selected student record.
3. The modification cannot proceed.

*This is an inferred exception.*

**A2 – Invalid Roll Number**

1. The operator enters a new roll number.
2. The system detects a duplicate or invalid value.
3. The system should prevent an invalid update.

*Uniqueness is required during admission; exact modification validation rules need further design.*

## 6. Postconditions

- The student's modified details are saved.
- The student's referenced tables are updated accordingly.
- The modified student information is available to the system.

## 7. Open Design Questions

- Which role is allowed to modify student details?
- Should students be allowed to modify their own information?
- What happens to existing academic records if the student's domain changes?
- Should changing a roll number update all foreign-key references automatically?
- Should changes to student information be recorded in an audit history?