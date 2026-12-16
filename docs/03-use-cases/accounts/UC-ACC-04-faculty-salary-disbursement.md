# UC-ACC-04: Faculty Salary Disbursement

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ACC-04 |
| Use Case Name | Faculty Salary Disbursement |
| Module | Accounts |
| Primary Actor | Accounts Department Employee |
| Goal | To allow an Accounts Department Employee to modify faculty salary details and disburse salaries to an individual faculty member or a selected group of faculty members. |
| Priority | High |

## 2. Description

This use case describes how an Accounts Department Employee manages faculty salary details and disburses salaries through the Academic ERP system.

The employee must be able to modify salary details and initiate salary disbursement.

The system must support two types of salary disbursement:

1. Disbursement to a single faculty member.
2. Disbursement to a selected group of faculty members.

**Example:**

Suppose the Accounts Department needs to disburse salaries to three faculty members.

The employee selects the three faculty members and initiates the salary disbursement. The system processes the salary disbursement for the selected faculty members.

The original requirement does not specify the salary calculation formula, payment method, or external banking integration. These details will be considered during system design.

## 3. Preconditions

1. The Accounts Department Employee must have a registered account.
2. The employee must be logged in.
3. The employee must have authorization to manage faculty salary details and disburse salaries.
4. Faculty records must exist in the system.
5. Salary details must be available for the faculty members selected for disbursement.

## 4. Main Flow

### 4.1 Modify Faculty Salary Details

1. The Accounts Department Employee logs in.
2. The employee navigates to the Faculty Salary Management section.
3. The system displays the available faculty records.
4. The employee selects a faculty member.
5. The system displays the existing salary details.
6. The employee modifies the required salary information.
7. The employee submits the updated information.
8. The system validates the entered details.
9. The system saves the updated salary information.
10. The system displays a confirmation message.

### 4.2 Disburse Salary to a Single Faculty Member

1. The Accounts Department Employee opens the Salary Disbursement section.
2. The employee selects the single-faculty disbursement option.
3. The system displays the available faculty members.
4. The employee selects one faculty member.
5. The system retrieves the faculty member's salary details.
6. The employee reviews the salary information.
7. The employee initiates salary disbursement.
8. The system processes the disbursement.
9. The system records the disbursement result.
10. The system displays the result to the employee.

### 4.3 Disburse Salary to Multiple Faculty Members

1. The Accounts Department Employee opens the Salary Disbursement section.
2. The employee selects the group disbursement option.
3. The system displays the available faculty members.
4. The employee selects multiple faculty members.
5. The system retrieves salary details for the selected faculty members.
6. The employee reviews the selected faculty members and their salary information.
7. The employee initiates group salary disbursement.
8. The system processes salary disbursement for the selected faculty members.
9. The system records the disbursement results.
10. The system displays the results to the employee.

## 5. Business Rules

1. Only an authorized Accounts Department Employee can modify faculty salary details and disburse faculty salaries.
2. The system must support modifying faculty salary details.
3. The system must support salary disbursement to an individual faculty member.
4. The system must support salary disbursement to a selected group of faculty members.
5. The selected faculty members must have valid faculty records in the system.
6. Salary disbursement results must be recorded so that they can be associated with the relevant faculty member.

## 6. Alternative Flows

### 6.1 Employee Selects a Single Faculty Member

1. The employee chooses single-faculty disbursement.
2. The system displays available faculty members.
3. The employee selects one faculty member.
4. The system retrieves the selected faculty member's salary details.
5. The employee proceeds with disbursement.

### 6.2 Employee Selects Multiple Faculty Members

1. The employee chooses group salary disbursement.
2. The system displays available faculty members.
3. The employee selects multiple faculty members.
4. The system retrieves salary details for each selected faculty member.
5. The employee reviews the selection.
6. The employee proceeds with group disbursement.

### 6.3 Employee Cancels Disbursement

1. The employee selects one or more faculty members.
2. The employee decides not to proceed with salary disbursement.
3. The employee cancels the operation.
4. No salary disbursement should be initiated.

## 7. Exception Flows

1. **Faculty Not Found:** If the selected faculty member does not exist, the system displays an appropriate error message.
2. **Invalid Salary Details:** If the salary details are invalid, the system prevents the modification or disbursement from proceeding.
3. **No Faculty Selected:** If the employee attempts group disbursement without selecting any faculty members, the system displays a validation message.
4. **Disbursement Failure:** If salary disbursement fails, the system must not record it as a successful disbursement.
5. **Database Operation Failure:** If the system cannot save salary modifications or disbursement records, it displays an appropriate error message.

## 8. Postconditions

### On Successful Salary Modification

1. The faculty member's salary details are updated.
2. The updated salary information is available for subsequent operations.

### On Successful Salary Disbursement

1. The salary disbursement result is recorded.
2. The result is associated with the relevant faculty member or members.
3. The disbursement information can be used for salary history.

### On Unsuccessful Disbursement

1. The unsuccessful operation must not be recorded as a successful salary disbursement.
2. The employee is informed about the failure.

## 9. Open Questions

The following details are not specified in the original requirement and need clarification during system design:

1. What salary information should be maintained for each faculty member?
2. Should salary disbursement happen monthly or according to another schedule?
3. Should the system integrate with a bank or external payment service?
4. How should successful and failed salary disbursements be verified?
5. Should the employee be able to retry a failed salary disbursement?
6. How should duplicate salary disbursement attempts be prevented?
7. Should group disbursement be processed as one transaction or as separate transactions for each faculty member?
8. Should the system generate salary slips automatically after successful disbursement?

These questions will remain open until the corresponding business requirements are confirmed.