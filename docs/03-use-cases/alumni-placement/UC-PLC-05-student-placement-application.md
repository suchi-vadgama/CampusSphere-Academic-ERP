# UC-PLC-05: Student Placement Application

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-PLC-05 |
| Use Case Name | Student Placement Application |
| Module | Alumni and Placement Management |
| Primary Actor | Student |
| Related Requirement | FR-PLC-05 |
| Priority | High |

## 2. Description

This use case allows students to view placement offers for which they are eligible and apply for those offers by uploading their CV.

The system determines student eligibility using the student's academic domain, specialisation, grade calculated using course grades up to the application date, and other applicable offer criteria.

When a student applies, the system automatically stores relevant student information, including academic grade and personal details, with the application.

## 3. Preconditions

1. The student must be authenticated.
2. The student must have an existing academic record in CampusSphere.
3. Placement offers must be available in the system.
4. The student's academic domain, specialisation, and course grades must be available for eligibility evaluation.
5. The student must have a CV available for upload.

## 4. Main Flow

1. The student logs in to CampusSphere.
2. The student navigates to the Placement section.
3. The system retrieves the available placement offers.
4. The system evaluates the student's eligibility for each offer using:
   - Academic domain.
   - Academic specialisation.
   - Grade calculated using course grades up to the application date.
   - Other applicable offer criteria.
5. The system displays placement offers for which the student is eligible.
6. The student selects a placement offer.
7. The system displays the selected offer details.
8. The student chooses to apply for the offer.
9. The system requests the student's CV.
10. The student uploads the CV.
11. The student submits the application.
12. The system validates the uploaded CV and application information.
13. The system automatically retrieves the relevant student personal details and academic grade.
14. The system stores the application along with the CV and relevant student information.
15. The system displays a successful application message.

## 5. Business Rules

1. Only authenticated students can apply for placement offers.
2. The system must display only offers for which the student is eligible.
3. Eligibility must be evaluated using the student's academic domain.
4. Eligibility must be evaluated using the student's academic specialisation.
5. The student's grade must be calculated using course grades up to the application date.
6. Other applicable placement offer criteria must also be considered.
7. Students must upload their CV to apply for a placement offer.
8. The system must automatically store relevant student personal details and academic grade with the application.
9. The maximum student intake specified in the placement offer must be considered during the placement workflow. The exact enforcement point requires confirmation during detailed design.

## 6. Alternative Flows

### A1. No Eligible Placement Offers

1. The student opens the Placement section.
2. The system evaluates the student's eligibility.
3. No eligible placement offers are found.
4. The system displays an appropriate message.
5. The student cannot apply for an ineligible offer.

### A2. Student Cancels Application

1. The student selects an eligible placement offer.
2. The student starts the application process.
3. The student cancels before submitting the application.
4. The system discards the unsaved application.
5. No application is created.

### A3. Student Replaces Uploaded CV Before Submission

1. The student uploads a CV.
2. The student chooses to replace the uploaded file before submitting.
3. The student uploads another CV.
4. The system uses the latest uploaded file for the application.

## 7. Exception Flows

### E1. CV Upload Failure

1. The student attempts to upload a CV.
2. The system encounters an upload error.
3. The system displays an appropriate failure message.
4. The student may retry the upload.

### E2. Invalid CV File

1. The student uploads a CV.
2. The system detects that the file does not meet the configured upload requirements.
3. The system displays an appropriate validation message.
4. The student uploads a valid file.

### E3. Academic Information Unavailable

1. The system attempts to evaluate student eligibility.
2. Required academic information is unavailable.
3. The system cannot reliably determine eligibility.
4. The system does not display the offer as eligible until the required information is available.

### E4. Application Submission Failure

1. The student submits the application.
2. The system encounters a database or server error.
3. The system displays an appropriate failure message.
4. The system does not report the application as successfully submitted.

### E5. Offer No Longer Available

1. The student selects an offer that was previously displayed as eligible.
2. The system finds that the offer is no longer available for application.
3. The system informs the student.
4. The application is not submitted.

## 8. Postconditions

### Successful Application

- A placement application is stored in the system.
- The uploaded CV is associated with the application.
- Relevant student personal details are stored with the application.
- The student's academic grade is stored with the application.

### Unsuccessful Application

- The system does not report the application as successfully submitted.
- No incomplete application is treated as a successful submission.

## 9. Open Questions

The following details are not explicitly defined in the original requirements:

1. What grade calculation formula should be used?
2. Which grade scale should be used for placement eligibility?
3. Which CV file formats and maximum file sizes should be accepted?
4. Can a student apply for multiple placement offers?
5. Can a student submit more than one application for the same offer?
6. Can a student withdraw or update an application after submission?
7. How should the system handle an offer when its maximum student intake has been reached?
8. Should the system preserve a snapshot of the student's academic information at application time?
9. Should applications have a submission deadline?

