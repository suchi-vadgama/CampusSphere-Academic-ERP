# UC-PLC-07: Placement History

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-07 |
| Use Case Name | Placement History |
| Module | Alumni and Placement Management |
| Primary Actor | Outreach Department Employee |
| Related Requirement | FR-PLC-07 |
| Priority | High |

## 2. Description

This use case allows an Outreach Department Employee to view the placement history of placed and unplaced students.

The system provides filtering options based on organisation, placement year, academic domain, and other available criteria.

When the employee selects an organisation, the system displays its placement history and alumni who are currently working at that organisation.

## 3. Preconditions

1. The Outreach Department Employee must be authenticated.
2. The employee must have permission to view placement history.
3. Placement records must be available in the system.
4. Organisation and academic domain records must be available for filtering where applicable.
5. Alumni employment information must be available for displaying alumni currently working at an organisation.

## 4. Main Flow

1. The Outreach Department Employee logs in to CampusSphere.
2. The employee navigates to the Placement History section.
3. The system retrieves available placement records.
4. The system displays the placement history of placed and unplaced students.
5. The employee selects one or more filters, such as:
   - Organisation.
   - Placement year.
   - Academic domain.
   - Other available criteria.
6. The employee submits the filter criteria.
7. The system retrieves matching placement records.
8. The system displays the filtered placement history.
9. The employee selects an organisation.
10. The system retrieves the placement history associated with that organisation.
11. The system also retrieves alumni currently working at the selected organisation.
12. The system displays the organisation's placement history and its currently working alumni.

## 5. Business Rules

1. Only authorized Outreach Department Employees can view placement history.
2. The system must display information about both placed and unplaced students.
3. Placement history must support filtering by organisation.
4. Placement history must support filtering by placement year.
5. Placement history must support filtering by academic domain.
6. Other available criteria may also be used for filtering.
7. Selecting an organisation must display its placement history.
8. Selecting an organisation must also display alumni currently working at that organisation.

## 6. Alternative Flows

### A1. No Placement Records Available

1. The employee opens the Placement History section.
2. The system finds no placement records.
3. The system displays an appropriate message.
4. The employee may return to the section later.

### A2. No Records Match the Filters

1. The employee applies filters.
2. The system finds no matching placement records.
3. The system displays an empty result message.
4. The employee may change or clear the filters.

### A3. No Alumni Currently Working at the Selected Organisation

1. The employee selects an organisation.
2. The system retrieves its placement history.
3. No alumni are currently recorded as working at that organisation.
4. The system displays the placement history and indicates that no currently working alumni records are available.

### A4. Employee Changes Filter Criteria

1. The employee applies a set of filters.
2. The system displays the matching placement history.
3. The employee changes or clears the filters.
4. The system retrieves and displays the updated results.

## 7. Exception Flows

### E1. Unauthorized Access

1. A user attempts to access the Placement History section.
2. The system determines that the user does not have the required permission.
3. The system denies access.
4. No placement history is displayed.

### E2. Organisation Not Found

1. The employee selects or searches for an organisation.
2. The system cannot find the selected organisation.
3. The system displays an appropriate message.
4. The employee may select another organisation.

### E3. Placement Information Unavailable

1. The employee requests placement history.
2. The system encounters an error while retrieving placement information.
3. The system displays an appropriate failure message.
4. The requested information is not reported as successfully retrieved.

### E4. Database Operation Failure

1. The employee applies filters or selects an organisation.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not display incomplete information as a successful result.

## 8. Postconditions

### Successful Retrieval

- Placement history of placed and unplaced students is displayed.
- Filtered placement records are displayed according to the selected criteria.
- Selecting an organisation displays its placement history.
- Alumni currently working at the selected organisation are displayed.

### Unsuccessful Retrieval

- The system does not report the retrieval as successful.
- No existing placement records are modified.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. How should the system define and identify a placed student?
2. How should students with no placement record be represented in placement history?
3. Should placement history include the date of selection or joining date?
4. Can a student have multiple placement records across different organisations?
5. How should placement year be determined: selection year or joining year?
6. Should the system maintain historical changes to placement status?
7. How should the system identify alumni who are currently working at an organisation?
8. Should the placement history support exporting or downloading reports?