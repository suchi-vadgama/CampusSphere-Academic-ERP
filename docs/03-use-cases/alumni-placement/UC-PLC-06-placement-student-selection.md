# UC-PLC-06: Placement Student Selection

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-06 |
| Use Case Name | Placement Student Selection |
| Module | Alumni and Placement Management |
| Primary Actor | Outreach Department Employee |
| Related Requirement | FR-PLC-06 |
| Priority | High |

## 2. Description

This use case allows an Outreach Department Employee to view placement offers and their associated student information.

The system displays eligible students and students who have applied for particular placement offers. The employee can view student grades, academic specialisations, and academic domains.

The employee can filter students using these criteria and select students for particular placement offers.

## 3. Preconditions

1. The Outreach Department Employee must be authenticated.
2. The employee must have permission to manage placement selections.
3. Placement offers must exist in the system.
4. Student academic information must be available for evaluation.
5. Student placement applications must be available where applicable.

## 4. Main Flow

1. The Outreach Department Employee logs in to CampusSphere.
2. The employee navigates to the Placement Management section.
3. The employee selects a placement offer.
4. The system retrieves the selected offer information.
5. The system displays students associated with the placement offer.
6. The system displays eligible students and students who have applied.
7. The system displays relevant student information, including:
   - Student grade.
   - Academic specialisation.
   - Academic domain.
8. The employee reviews the displayed student information.
9. The employee applies filters based on grade, specialisation, or academic domain.
10. The system displays students matching the selected filters.
11. The employee selects one or more students for the placement offer.
12. The employee confirms the selection.
13. The system records the selected students against the placement offer.
14. The system displays a successful selection message.

## 5. Business Rules

1. Only authorized Outreach Department Employees can perform placement student selection.
2. The system must display eligible students associated with a placement offer.
3. The system must display students who have applied for the placement offer.
4. Student information must include academic grade, specialisation, and academic domain.
5. The employee must be able to filter students using grade, specialisation, and academic domain.
6. The employee must be able to select students for particular placement offers.
7. The maximum student intake defined in the placement offer must be considered when selecting students. The exact enforcement behaviour must be confirmed during detailed design.

## 6. Alternative Flows

### A1. No Students Available

1. The employee selects a placement offer.
2. The system finds no eligible or associated students.
3. The system displays an appropriate message.
4. The employee may select another placement offer.

### A2. No Students Match the Filters

1. The employee applies filters using grade, specialisation, or academic domain.
2. The system finds no matching students.
3. The system displays an empty result message.
4. The employee may change or clear the filters.

### A3. Employee Cancels Selection

1. The employee selects students for a placement offer.
2. The employee cancels before confirming the selection.
3. The system discards the unconfirmed selection.
4. No new selection is recorded.

## 7. Exception Flows

### E1. Unauthorized Access

1. An employee attempts to access placement selection.
2. The system determines that the employee does not have the required permission.
3. The system denies access.
4. No placement selection is performed.

### E2. Student Information Unavailable

1. The system attempts to retrieve student information.
2. Required academic information is unavailable.
3. The system displays an appropriate error or unavailable-information message.
4. The affected student information cannot be reliably used for selection.

### E3. Placement Offer No Longer Available

1. The employee opens a placement offer.
2. The system determines that the offer is no longer available for selection.
3. The system informs the employee.
4. The employee cannot proceed with selection for that offer.

### E4. Maximum Intake Reached

1. The employee attempts to select students for an offer.
2. The system determines that the maximum student intake has been reached.
3. The system prevents any selection that would exceed the configured intake.
4. The system displays an appropriate message.

### E5. Selection Save Failure

1. The employee confirms the selected students.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not report the selection as successfully saved.

## 8. Postconditions

### Successful Selection

- Selected students are recorded against the relevant placement offer.
- The placement selection information is available for future placement history and reporting.

### Unsuccessful Selection

- The system does not report the selection as successful.
- Existing placement selection records remain unchanged.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. Does selecting a student mean shortlisting the student or confirming final placement?
2. Can an employee select students who have not submitted an application?
3. Can the employee select multiple students at once?
4. Can a selected student be deselected later?
5. Can a student be selected for multiple organisations?
6. How should the system handle multiple employees selecting students for the same offer simultaneously?
7. Should the system maintain a history of selection and deselection activities?
8. How should the maximum student intake be enforced when multiple employees make selections concurrently?