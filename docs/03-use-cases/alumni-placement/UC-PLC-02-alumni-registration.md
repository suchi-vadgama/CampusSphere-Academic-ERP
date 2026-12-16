# UC-PLC-02: Alumni Registration

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-02 |
| Use Case Name | Alumni Registration |
| Module | Alumni and Placement Management |
| Primary Actor | Alumni / Authorized User |
| Related Requirement | FR-PLC-02 |
| Priority | High |

## 2. Description

This use case allows an alumnus to register in CampusSphere by searching for their existing student record using their graduation year and name.

After locating the alumnus record, the system allows the user to provide additional information, including contact details, further educational qualifications, organisations previously worked for or currently working for, and positions held in those organisations.

Organisations must be selected from the existing registered organisation records.

## 3. Preconditions

1. The alumnus must have an existing student record in CampusSphere.
2. The relevant organisation records must already be registered if the alumnus wants to associate them with their profile.
3. The CampusSphere system must be available.

## 4. Main Flow

1. The Alumni / Authorized User opens the Alumni Registration section.
2. The system displays a search form.
3. The user enters the alumnus's graduation year and name.
4. The user submits the search request.
5. The system searches for matching alumnus records.
6. The system displays the matching records.
7. The user selects the correct alumnus record.
8. The system displays the registration form.
9. The user enters contact details.
10. The user enters further educational qualifications.
11. The user selects organisations from the existing organisation records.
12. The user enters the positions held in those organisations.
13. The user submits the registration information.
14. The system validates the submitted information.
15. The system saves the additional alumni information.
16. The system displays a successful registration message.

## 5. Business Rules

1. Alumni registration must begin by searching for an alumnus using graduation year and name.
2. The alumnus must be associated with an existing student record.
3. Contact details must be recorded as part of the additional alumni information.
4. Further educational qualifications must be recorded when provided.
5. Alumni must be able to associate organisations they previously worked for or currently work for.
6. Organisations must be selected from existing registered organisation records.
7. The position held in each associated organisation must be recorded.

## 6. Alternative Flows

### A1. Multiple Matching Alumni Records

1. The user searches using graduation year and name.
2. The system finds multiple matching records.
3. The system displays all matching records.
4. The user identifies and selects the correct alumnus.
5. The registration process continues.

### A2. No Additional Educational Qualification

1. The user reaches the educational qualification section.
2. The user has no further educational qualification to add.
3. The user continues with the remaining registration information.

### A3. No Organisation Information to Add

1. The user reaches the organisation information section.
2. The user has no organisation to associate with the profile.
3. The user continues with the remaining registration information.

## 7. Exception Flows

### E1. Alumni Record Not Found

1. The user searches using graduation year and name.
2. The system cannot find a matching student record.
3. The system displays an appropriate message.
4. The registration cannot proceed until the correct existing alumnus record is identified.

### E2. Invalid Registration Information

1. The user submits the registration form.
2. The system detects invalid or incomplete information.
3. The system displays validation errors.
4. The user corrects the information and submits again.

### E3. Organisation Not Available

1. The user attempts to associate an organisation with the alumni profile.
2. The required organisation is not available in the registered organisation list.
3. The user cannot select that organisation.
4. The organisation must first be registered through Organisation Registration.

### E4. Registration Save Failure

1. The user submits the registration information.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not report the registration as successful.

## 8. Postconditions

### Successful Registration

- The alumnus is associated with the existing student record.
- Additional contact information is stored.
- Further educational qualifications are stored when provided.
- Organisation and position information is associated with the alumni profile when provided.

### Unsuccessful Registration

- The system does not report the registration as successful.
- The existing student record remains unchanged.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. What should happen if multiple alumni have the same name and graduation year?
2. Which fields are mandatory for alumni registration?
3. Should alumni registration require verification or approval by an authorized employee?
4. Can an alumnus associate multiple organisations with the profile?
5. Should each organisation association include employment start and end dates?
6. How should the system distinguish between a previous organisation and a currently active organisation?
7. How should duplicate alumni registrations be prevented?
8. What should happen if an alumnus cannot find their existing student record?