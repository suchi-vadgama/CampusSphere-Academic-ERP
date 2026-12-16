# UC-PLC-04: Placement Offer Creation

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-04 |
| Use Case Name | Placement Offer Creation |
| Module | Alumni and Placement Management |
| Primary Actor | Outreach Department Employee |
| Related Requirement | FR-PLC-04 |
| Priority | High |

## 2. Description

This use case allows an Outreach Department Employee to create placement offers for registered organisations.

While creating an offer, the employee specifies the organisation, eligible academic domains, eligible specialisations, minimum grade, and maximum student intake.

The system supports selecting multiple academic domains and specialisations. These eligibility criteria can also be left unrestricted. The minimum grade criterion may likewise be left unrestricted.

The created placement offer will be used to determine which students are eligible to apply.

## 3. Preconditions

1. The Outreach Department Employee must be authenticated.
2. The employee must have permission to create placement offers.
3. The organisation must already exist in the registered organisation records.
4. Academic domains must be available in the system.
5. Course specialisations must be available in the system.

## 4. Main Flow

1. The Outreach Department Employee logs in to CampusSphere.
2. The employee navigates to the Placement Management section.
3. The employee selects the option to create a placement offer.
4. The system displays the placement offer creation form.
5. The employee selects an organisation from the existing registered organisations.
6. The employee selects one or more eligible academic domains.
7. The employee selects one or more eligible specialisations.
8. The employee enters the minimum grade requirement, if applicable.
9. The employee enters the maximum student intake.
10. The employee reviews the placement offer information.
11. The employee submits the form.
12. The system validates the submitted information.
13. The system saves the placement offer.
14. The system displays a successful offer creation message.

## 5. Business Rules

1. Only authorized Outreach Department Employees can create placement offers.
2. Every placement offer must be associated with an existing organisation.
3. A placement offer can specify multiple eligible academic domains.
4. A placement offer can specify multiple eligible specialisations.
5. Academic domain eligibility can be left unrestricted.
6. Specialisation eligibility can be left unrestricted.
7. Minimum grade criteria can be left unrestricted.
8. Maximum student intake must be specified for the placement offer.
9. The system must retain the eligibility criteria associated with each placement offer so they can be used during student eligibility evaluation.

## 6. Alternative Flows

### A1. Unrestricted Academic Domain

1. The employee reaches the academic domain selection section.
2. The employee chooses not to restrict the offer by academic domain.
3. The system records the domain criterion as unrestricted.
4. The employee continues creating the offer.

### A2. Unrestricted Specialisation

1. The employee reaches the specialisation selection section.
2. The employee chooses not to restrict the offer by specialisation.
3. The system records the specialisation criterion as unrestricted.
4. The employee continues creating the offer.

### A3. Unrestricted Minimum Grade

1. The employee reaches the minimum grade section.
2. The employee chooses not to specify a minimum grade.
3. The system records the minimum grade criterion as unrestricted.
4. The employee continues creating the offer.

### A4. Multiple Eligibility Criteria

1. The employee selects the academic domain section.
2. The employee selects multiple eligible academic domains.
3. The employee selects multiple eligible specialisations.
4. The system records all selected criteria.
5. The employee continues creating the offer.

### A5. Offer Creation Cancelled

1. The employee starts creating a placement offer.
2. The employee cancels the operation before submission.
3. The system discards the unsaved offer information.
4. No new placement offer is created.

## 7. Exception Flows

### E1. Invalid Offer Information

1. The employee submits the placement offer form.
2. The system detects missing or invalid information.
3. The system displays validation errors.
4. The employee corrects the information and submits again.

### E2. Organisation Not Found

1. The employee opens the organisation selection list.
2. The required organisation is not available.
3. The system informs the employee that the organisation is unavailable.
4. The employee must select an existing registered organisation.

### E3. Invalid Maximum Intake

1. The employee enters the maximum student intake.
2. The system detects an invalid value.
3. The system displays an appropriate validation message.
4. The employee enters a valid value.

### E4. Database Operation Failure

1. The employee submits the placement offer.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not report the offer as successfully created.

## 8. Postconditions

### Successful Creation

- A new placement offer is stored in the system.
- The offer is associated with the selected organisation.
- The selected academic domains and specialisations are stored, or their criteria are recorded as unrestricted.
- The minimum grade requirement is stored, or recorded as unrestricted.
- The maximum student intake is stored.

### Unsuccessful Creation

- No new placement offer is reported as successfully created.
- Existing organisation and academic records remain unchanged.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. What exact format and scale should be used for minimum grade (percentage, CGPA, or another scale)?
2. Should maximum student intake accept only positive integers?
3. Can an organisation have multiple placement offers for the same academic year?
4. Should placement offers have application opening and closing dates?
5. Can an employee modify or deactivate an already created placement offer?
6. How should the system handle an organisation that becomes inactive after an offer is created?
7. If both domain and specialisation criteria are specified, should a student need to satisfy both criteria? This should be confirmed during eligibility-rule design.

