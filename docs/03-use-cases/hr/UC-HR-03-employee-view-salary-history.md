# UC-HR-03: Employee View Salary History

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HR-03 |
| Use Case Name | Employee View Salary History |
| Module | Human Resource Management |
| Primary Actor | Employee |
| Source Requirement | FR-HR-03 |
| Priority | High |

## 2. Description

This use case describes how an employee views their salary information and salary disbursement history.

The employee must log in to the ERP system before accessing salary information.

The system displays the employee's salary details and previous salary disbursements.

The employee can also select a particular month and download the corresponding salary slip.

## 3. Preconditions

1. The employee must be logged in to the ERP system.
2. The employee must have access to their salary information.
3. Salary records must be available in the system to display historical payments.

*Note: The availability of salary records is a workflow assumption.*

## 4. Main Flow

1. The employee logs in to the ERP system.
2. The system authenticates the employee.
3. The employee navigates to the Human Resource Management module.
4. The employee selects the View Salary History option.
5. The system identifies the logged-in employee.
6. The system retrieves the employee's salary details.
7. The system displays the salary information.
8. The system retrieves the employee's salary disbursement history.
9. The system displays previous salary disbursement records.
10. The employee selects a particular month.
11. The system retrieves the salary slip for the selected month.
12. The employee selects the Download Salary Slip option.
13. The system generates or retrieves the salary slip.
14. The system allows the employee to download the document.

## 5. Information Displayed

| Information | Description |
|---|---|
| Salary Details | Salary information of the logged-in employee |
| Disbursement History | Records of previous salary payments |
| Selected Month | Month for which the employee requests the salary slip |
| Salary Slip | Downloadable salary document for the selected month |

*Note: The exact salary components to be displayed are not specified in the original requirements.*

## 6. Business Rules

1. The employee must log in before accessing salary information.
2. The system must display the employee's salary details.
3. The system must display the history of salary disbursements.
4. The employee must be able to download the salary slip for a particular month.
5. An employee must only access their own salary information through this use case.

*Note: Rule 5 is an access-control assumption based on the personal nature of the requested salary information.*

## 7. Alternative Flows

### A1: No Salary History Available

1. The employee opens the salary history section.
2. The system finds no previous salary disbursement records.
3. The system displays an appropriate message.
4. No historical records are displayed.

### A2: Salary Slip Not Available

1. The employee selects a particular month.
2. The system finds no salary slip for the selected month.
3. The system displays an appropriate message.
4. No document is downloaded.

## 8. Exception Flows

### E1: Salary Information Retrieval Failure

1. The employee opens the salary history section.
2. The system encounters an error while retrieving salary information.
3. The system displays an appropriate error message.

### E2: Salary Slip Download Failure

1. The employee requests a salary slip.
2. The system encounters an error while generating or retrieving the document.
3. The system displays an appropriate error message.
4. The system does not report the download as successful.

### E3: Unauthorized Salary Information Access

1. A user attempts to access salary information without valid authorization.
2. The system rejects the request.
3. The system prevents access to the requested salary information.

## 9. Postconditions

### Success

- The employee's salary details are displayed.
- Salary disbursement history is displayed.
- The salary slip for the selected month is available for download.

### Failure

- The requested salary information or salary slip is not reported as successfully retrieved.
- The system displays an appropriate error message.

## 10. Open Questions

1. Which salary components should be displayed?
2. Should salary slips be generated in PDF format?
3. Should employees be able to download salary slips for multiple months?
4. How long should historical salary records be retained?
5. Should pending salary payments be displayed separately from completed disbursements?
6. Should employees be able to view their annual salary summary?

These questions must be clarified during detailed system design.