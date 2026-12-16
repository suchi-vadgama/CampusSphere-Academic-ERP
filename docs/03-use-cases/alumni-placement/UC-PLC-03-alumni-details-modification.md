# UC-PLC-03: Alumni Details Modification

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-03 |
| Use Case Name | Alumni Details Modification |
| Module | Alumni and Placement Management |
| Primary Actor | Alumni |
| Related Requirement | FR-PLC-03 |
| Priority | High |

## 2. Description

This use case allows registered alumni to log in to CampusSphere and modify their existing alumni information.

Alumni can update their contact information and educational qualifications. They can also add organisations, modify organisation details, and delete organisation associations.

Organisations must be selected from the available registered organisation records.

## 3. Preconditions

1. The alumnus must have an existing alumni record in CampusSphere.
2. The alumnus must be authenticated.
3. The CampusSphere system must be available.
4. Registered organisation records must be available for selection when adding an organisation association.

## 4. Main Flow

1. The alumnus logs in to CampusSphere.
2. The alumnus navigates to the Alumni Profile section.
3. The system retrieves and displays the alumnus's existing information.
4. The alumnus selects the option to modify their profile.
5. The system displays the editable alumni information.

### A. Update Contact Information

6. The alumnus modifies their contact information.
7. The alumnus submits the changes.
8. The system validates and saves the updated contact information.

### B. Update Educational Qualifications

9. The alumnus opens the educational qualification section.
10. The alumnus adds or modifies educational qualification information.
11. The alumnus submits the changes.
12. The system validates and saves the updated information.

### C. Add an Organisation

13. The alumnus opens the organisation information section.
14. The alumnus selects an organisation from the available registered organisation records.
15. The alumnus enters the position held in that organisation.
16. The alumnus submits the information.
17. The system saves the organisation association.

### D. Modify an Organisation Association

18. The alumnus selects an existing organisation association.
19. The system displays its current information.
20. The alumnus modifies the required details.
21. The alumnus submits the changes.
22. The system validates and saves the updated association.

### E. Delete an Organisation Association

23. The alumnus selects an existing organisation association.
24. The alumnus chooses the delete option.
25. The system requests confirmation.
26. The alumnus confirms the deletion.
27. The system deletes the organisation association.

28. The system displays the updated alumni profile.

## 5. Business Rules

1. Only authenticated alumni can modify their own information.
2. Alumni can update their contact information.
3. Alumni can update their educational qualifications.
4. Alumni can add organisation associations.
5. Alumni can modify existing organisation associations.
6. Alumni can delete organisation associations.
7. Organisations must be selected from available registered organisation records.
8. Modifying or deleting an organisation association must not automatically delete the organisation's master record.

## 6. Alternative Flows

### A1. No Changes Made

1. The alumnus opens their profile.
2. The alumnus does not modify any information.
3. The alumnus leaves the profile section.
4. The existing information remains unchanged.

### A2. Organisation Not Found

1. The alumnus searches for an organisation in the available list.
2. The required organisation is not found.
3. The system informs the alumnus that the organisation is unavailable.
4. The alumnus may continue without adding that organisation.

### A3. Modification Cancelled

1. The alumnus starts modifying profile information.
2. The alumnus cancels the operation before saving.
3. The system discards unsaved changes.
4. Existing information remains unchanged.

### A4. Organisation Deletion Cancelled

1. The alumnus selects an organisation association for deletion.
2. The system requests confirmation.
3. The alumnus cancels the operation.
4. The association remains unchanged.

## 7. Exception Flows

### E1. Authentication Failure

1. The alumnus attempts to access the profile.
2. The system cannot authenticate the user.
3. The system denies access to the profile.
4. The alumnus must authenticate successfully before continuing.

### E2. Invalid Information

1. The alumnus submits modified information.
2. The system detects invalid or incomplete information.
3. The system displays validation errors.
4. The alumnus corrects the information and submits again.

### E3. Database Operation Failure

1. The alumnus submits profile modifications.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not report the changes as successfully saved.

## 8. Postconditions

### Successful Modification

- Updated contact information is stored.
- Updated educational qualifications are stored.
- Added organisation associations are stored.
- Modified organisation associations contain the updated information.
- Deleted organisation associations are removed from the alumni profile.

### Unsuccessful Modification

- The system does not report the operation as successful.
- Previously saved alumni information remains unchanged.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. Which contact information fields can alumni modify?
2. What fields should be captured for further educational qualifications?
3. Should an organisation association include employment start and end dates?
4. How should the system distinguish between previous and current employment?
5. Should alumni be allowed to modify the position held in an organisation?
6. Should changes to alumni information require approval?
7. Should the system maintain a history of previous alumni profile information?