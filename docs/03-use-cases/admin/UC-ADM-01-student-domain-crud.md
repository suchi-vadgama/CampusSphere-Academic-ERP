# UC-ADM-01: Student Domain CRUD

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ADM-01 |
| Use Case Name | Student Domain CRUD |
| Module | Administration |
| Primary Actor | Administrative Department Employee |
| Source Requirement | FR-ADM-01 |
| Priority | High |

## 2. Description

This use case describes how an Administrative Department Employee manages academic domains in the university ERP system.

The employee can add new domains and modify existing domains.

Each domain contains:
- Domain name.
- Capacity.
- Required qualification.

The system also allows the employee to view students belonging to a particular domain.

Examples of academic domains include M.Tech CSE and iM.Tech ECE.

## 3. Preconditions

1. The Administrative Department Employee must be logged in to the ERP system.
2. The employee must be authorized to manage student domains.

*Note: The authorization condition is a workflow assumption based on the specified actor.*

## 4. Main Flow

### A. Add Student Domain

1. The Administrative Department Employee logs in to the ERP system.
2. The employee opens the Administration module.
3. The employee selects Student Domain Management.
4. The system displays the existing academic domains.
5. The employee selects the Add Domain option.
6. The system displays a domain creation form.
7. The employee enters the domain name.
8. The employee enters the domain capacity.
9. The employee enters the required qualification.
10. The employee submits the domain information.
11. The system validates the entered information.
12. The system creates the new domain record.
13. The system displays a successful creation message.

### B. View Student Domains

1. The employee opens Student Domain Management.
2. The system retrieves the registered academic domains.
3. The system displays the list of domains.
4. The employee selects a domain to view its details.
5. The system displays the selected domain information.

### C. Modify Student Domain

1. The employee selects an existing academic domain.
2. The system displays the current domain details.
3. The employee selects the Modify option.
4. The employee updates the required information.
5. The employee submits the modified information.
6. The system validates the changes.
7. The system saves the updated domain details.
8. The system displays a successful update message.

### D. View Students Belonging to a Domain

1. The employee opens the list of academic domains.
2. The employee selects a particular domain.
3. The employee selects the View Students option.
4. The system retrieves students associated with the selected domain.
5. The system displays the list of students belonging to that domain.

## 5. Information Maintained

| Information | Description |
|---|---|
| Domain Name | Name of the academic domain, such as M.Tech CSE |
| Capacity | Maximum capacity defined for the domain |
| Required Qualification | Qualification required for the domain |
| Associated Students | Students belonging to the selected domain |

## 6. Business Rules

1. The system must allow Administrative Department Employees to add academic domains.
2. The system must allow modification of existing academic domains.
3. Every domain must contain a name, capacity and required qualification.
4. The system must allow employees to view students belonging to a selected domain.
5. Examples of domains include M.Tech CSE and iM.Tech ECE.

## 7. Alternative Flows

### A1: No Domains Available

1. The employee opens Student Domain Management.
2. The system finds no registered domains.
3. The system displays an appropriate message.
4. The employee may proceed to add a new domain.

### A2: No Students Belong to the Selected Domain

1. The employee selects an academic domain.
2. The employee requests its associated student list.
3. The system finds no students associated with the domain.
4. The system displays an appropriate message.

## 8. Exception Flows

### E1: Invalid Domain Information

1. The employee submits domain information.
2. The system detects missing or invalid information.
3. The system displays validation errors.
4. The domain is not created or updated.

### E2: Domain Information Retrieval Failure

1. The employee requests the domain list or a particular domain.
2. The system encounters an error while retrieving the information.
3. The system displays an appropriate error message.

### E3: Domain Update Failure

1. The employee submits modified domain information.
2. The system encounters an error while saving the changes.
3. The system displays an appropriate error message.
4. The domain information is not reported as successfully updated.

## 9. Postconditions

### Success

- A new academic domain is created or an existing domain is modified.
- Domain name, capacity and required qualification are maintained.
- Students belonging to a selected domain can be displayed.

### Failure

- The requested domain operation is not reported as successfully completed.
- Existing domain information remains unchanged if an update fails.

## 10. Open Questions

1. Should domain names be unique?
2. Can the capacity of a domain be reduced below its current student count?
3. Should the system support deleting academic domains? The original requirement mentions adding and modifying domains but does not explicitly mention deletion.
4. What format should be used to represent required qualifications?
5. Should the system prevent modifications to a domain that already has registered students?
6. Should domain capacity automatically be checked during student admission?

These questions must be clarified during detailed system design.