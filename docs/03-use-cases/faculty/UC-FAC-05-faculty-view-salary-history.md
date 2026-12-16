# UC-FAC-05: Faculty View Salary History

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-FAC-05 |
| Use Case Name | Faculty View Salary History |
| Module | Faculty Management |
| Primary Actor | Faculty Member |
| Source Requirement | FR-FAC-05 |
| Priority | High |

## 2. Description

This use case describes how a faculty member views their salary information and salary disbursement history.

The faculty member can view their salary details, check previous salary disbursements and download the salary slip for a particular month.

## 3. Preconditions

1. The faculty member must be logged in to the ERP system.
2. Salary information must be available for the faculty member.

*Note: The availability of salary records is a workflow assumption.*

## 4. Main Flow

1. The faculty member logs in to the ERP system.
2. The system authenticates the faculty member.
3. The faculty member navigates to the Faculty Management module.
4. The faculty member selects the View Salary History option.
5. The system retrieves the faculty member's salary information.
6. The system displays the salary details.
7. The system retrieves the salary disbursement history.
8. The system displays the previous salary disbursement records.
9. The faculty member selects a particular month.
10. The system retrieves the salary slip for the selected month.
11. The faculty member selects the Download Salary Slip option.
12. The system generates or retrieves the salary slip.
13. The system allows the faculty member to download the salary slip.

## 5. Information Displayed

| Information | Description |
|---|---|
| Salary Details | Salary information of the logged-in faculty member |
| Disbursement History | Records of previous salary payments |
| Selected Month | Month for which the salary slip is requested |
| Salary Slip | Downloadable salary document for the selected month |

## 6. Business Rules

1. Only the logged-in faculty member can access their own salary information through this use case.
2. The system must display the faculty member's salary details.
3. The system must display salary disbursement history.
4. The faculty member must be able to download the salary slip for a particular month.

## 7. Alternative Flows

### A1: No Salary History Available

1. The faculty member opens the salary history section.
2. The system finds no salary disbursement records.
3. The system displays an appropriate message.
4. No previous salary history is displayed.

### A2: No Salary Slip Available for Selected Month

1. The faculty member selects a particular month.
2. The system finds no salary slip for that month.
3. The system displays an appropriate message.
4. No salary slip is downloaded.

## 8. Exception Flows

### E1: Salary Information Retrieval Failure

1. The faculty member opens the salary history section.
2. The system encounters an error while retrieving salary information.
3. The system displays an appropriate error message.

### E2: Salary Slip Download Failure

1. The faculty member requests a salary slip.
2. The system encounters an error while generating or retrieving the document.
3. The system displays an appropriate error message.
4. The salary slip is not reported as successfully downloaded.

## 9. Postconditions

### Success

- The faculty member's salary details are displayed.
- Salary disbursement history is displayed.
- The salary slip for the selected month is available for download.

### Failure

- The requested salary information or document is not reported as successfully retrieved.
- The system displays an appropriate error message.

## 10. Open Questions

1. What salary components should be displayed?
2. Should the salary slip be generated as a PDF?
3. Should faculty members be able to download salary slips for multiple months?
4. How long should historical salary records be retained?
5. Should the system display pending salary payments separately from completed disbursements?

These questions must be clarified during detailed system design.