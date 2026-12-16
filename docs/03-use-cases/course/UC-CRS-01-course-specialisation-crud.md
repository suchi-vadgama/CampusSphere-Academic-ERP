# UC-CRS-01 – Course Specialisation CRUD

**Project:** CampusSphere Academic ERP  
**Module:** Course  
**Use Case ID:** UC-CRS-01  
**Use Case Name:** Course Specialisation CRUD  
**Primary Actor:** Admin Department Employee  
**Source:** Academic ERP Project Usecases.pdf – Section 2.1

## 1. Description

This use case allows an employee of the Admin Department to manage course specialisations.

The system provides functionality to create, view, update and delete course specialisations.

When a particular specialisation is selected, the system displays all courses registered under it.

Examples of specialisations mentioned in the requirements include:
- Theory & Systems
- Data Science

## 2. Preconditions

- The Admin Department Employee must be authorised to access this functionality.

*Authorisation is inferred from the employee-based workflow in the source requirements.*

## 3. Main Success Flow

### A. Create Specialisation

1. Admin Department Employee opens course specialisation management.
2. Employee selects the option to create a specialisation.
3. Employee enters the specialisation details.
4. System saves the new specialisation.

### B. View Specialisations

1. Employee opens the specialisation list.
2. System retrieves the registered specialisations.
3. System displays the available specialisations.

### C. Update Specialisation

1. Employee selects an existing specialisation.
2. System displays its details.
3. Employee modifies the required details.
4. System saves the updated information.

### D. Delete Specialisation

1. Employee selects an existing specialisation.
2. Employee requests deletion.
3. System processes the deletion.

*The original requirements do not specify the deletion behaviour when courses are already associated with a specialisation.*

### E. View Courses Under a Specialisation

1. Employee selects a particular specialisation.
2. System retrieves all courses registered under it.
3. System displays the associated courses.

## 4. Business Rules

- Only the Admin Department Employee is identified as the actor for this functionality.
- Specialisations must support Create, Read, Update and Delete operations.
- Selecting a specialisation must display all courses registered under it.

## 5. Alternative and Exception Flows

**A1 – Specialisation Not Found**

1. Employee attempts to view or update a specialisation.
2. The selected specialisation cannot be found.
3. The requested operation cannot proceed.

*This is an inferred exception.*

**A2 – Specialisation Has Associated Courses**

1. Employee attempts to delete a specialisation.
2. Courses are registered under that specialisation.
3. The system must handle the associated courses appropriately.

*The exact deletion policy is not specified in the original requirements.*

## 6. Postconditions

- The requested specialisation operation is completed successfully.
- The system maintains the specialisation records.
- The courses associated with a selected specialisation can be displayed.

## 7. Open Design Questions

- What information must be stored for each specialisation?
- Can a specialisation be deleted if courses are associated with it?
- What happens to courses if their specialisation is deleted?
- Should specialisation names be unique?
- Should specialisation changes be recorded in an audit history?