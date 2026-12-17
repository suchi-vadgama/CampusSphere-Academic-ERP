# DB-009: Alumni and Placement Database Design

## 1. Purpose

This document describes the proposed database design for Alumni and Placement management in CampusSphere.

It covers:

- Organisation registration and management.
- Placement offer creation.
- Eligibility criteria based on domain, specialisation and minimum grade.
- Student placement applications.
- Student selection for placement offers.
- Alumni registration and profile updates.
- Alumni education and employment history.
- Placement history reporting.

## 2. Requirement References

- UC-PLC-01: Organisation Registration
- UC-PLC-02: Alumni Registration
- UC-PLC-03: Alumni Details Modification
- UC-PLC-04: Placement Offer Creation
- UC-PLC-05: Student Placement Application
- UC-PLC-06: Placement Student Selection
- UC-PLC-07: Placement History

## 3. Proposed Entities

### 3.1 ORGANISATION

Stores information about registered organisations.

| Attribute | Description |
|---|---|
| organisation_id (PK) | Unique organisation identifier |
| organisation_name | Name of the organisation |
| hr_contact_name | HR contact person's name |
| hr_contact_email | HR contact email |
| address | Organisation address |
| created_at | Record creation timestamp |

An organisation can create multiple placement offers.

### 3.2 PLACEMENT_OFFER

Stores placement opportunities created by Outreach employees.

| Attribute | Description |
|---|---|
| offer_id (PK) | Unique placement offer identifier |
| organisation_id (FK) | References ORGANISATION |
| offer_title | Placement offer title |
| minimum_grade | Minimum grade required |
| maximum_intake | Maximum number of students that can be selected |
| created_at | Offer creation timestamp |

The source requirements allow an offer to have multiple eligibility domains and specialisations, or empty criteria.

### 3.3 PLACEMENT_OFFER_DOMAIN

Connects placement offers with eligible student domains.

| Attribute | Description |
|---|---|
| offer_id (PK, FK) | References PLACEMENT_OFFER |
| domain_id (PK, FK) | References STUDENT_DOMAIN |

This junction table supports multiple domains for one offer.

### 3.4 PLACEMENT_OFFER_SPECIALISATION

Connects placement offers with eligible specialisations.

| Attribute | Description |
|---|---|
| offer_id (PK, FK) | References PLACEMENT_OFFER |
| specialisation_id (PK, FK) | References COURSE_SPECIALISATION |

This junction table supports multiple specialisations for one offer.

### 3.5 PLACEMENT_APPLICATION

Stores student applications for placement offers.

| Attribute | Description |
|---|---|
| application_id (PK) | Unique application identifier |
| offer_id (FK) | References PLACEMENT_OFFER |
| student_id (FK) | References STUDENT |
| cv_path | Uploaded CV file path or URL |
| application_date | Date of application |
| application_status | Application status |
| student_grade_snapshot | Grade stored at application time, if required by the design |

The source requirement states that personal details and grade are stored automatically when a student applies.

### 3.6 PLACEMENT_SELECTION

Records the selection of students for placement offers.

| Attribute | Description |
|---|---|
| selection_id (PK) | Unique selection identifier |
| application_id (FK) | References PLACEMENT_APPLICATION |
| selected_at | Selection timestamp |
| selection_status | Selection status |

This design connects a selection to an application so that the selected student and corresponding offer can be identified.

### 3.7 ALUMNI_PROFILE

Stores information specific to an alumnus.

| Attribute | Description |
|---|---|
| alumni_id (PK) | Unique alumni profile identifier |
| student_id (FK) | References STUDENT, where applicable |
| graduation_year | Year of graduation |
| contact_email | Alumni contact email |
| contact_phone | Alumni contact number |

The relationship between an alumni profile and the original student record should be finalized according to the institution's identity and record-retention policy.

### 3.8 EDUCATIONAL_QUALIFICATION

Stores additional educational qualifications of alumni.

| Attribute | Description |
|---|---|
| qualification_id (PK) | Unique qualification identifier |
| alumni_id (FK) | References ALUMNI_PROFILE |
| qualification_name | Name of qualification |
| institution_name | Institution providing the qualification |
| completion_year | Year of completion |

An alumnus can have multiple educational qualifications.

### 3.9 ALUMNI_EMPLOYMENT

Stores employment history for alumni.

| Attribute | Description |
|---|---|
| employment_id (PK) | Unique employment record identifier |
| alumni_id (FK) | References ALUMNI_PROFILE |
| organisation_id (FK) | References ORGANISATION |
| position_title | Job title or position |
| start_date | Employment start date |
| end_date | Employment end date; nullable for current employment |

An alumnus can have multiple employment records.

## 4. Relationships

| Relationship | Cardinality |
|---|---|
| ORGANISATION to PLACEMENT_OFFER | One-to-Many |
| PLACEMENT_OFFER to PLACEMENT_OFFER_DOMAIN | One-to-Many |
| STUDENT_DOMAIN to PLACEMENT_OFFER_DOMAIN | One-to-Many |
| PLACEMENT_OFFER to PLACEMENT_OFFER_SPECIALISATION | One-to-Many |
| COURSE_SPECIALISATION to PLACEMENT_OFFER_SPECIALISATION | One-to-Many |
| PLACEMENT_OFFER to PLACEMENT_APPLICATION | One-to-Many |
| STUDENT to PLACEMENT_APPLICATION | One-to-Many |
| PLACEMENT_APPLICATION to PLACEMENT_SELECTION | One-to-Zero-or-One, proposed |
| STUDENT to ALUMNI_PROFILE | One-to-Zero-or-One, proposed |
| ALUMNI_PROFILE to EDUCATIONAL_QUALIFICATION | One-to-Many |
| ALUMNI_PROFILE to ALUMNI_EMPLOYMENT | One-to-Many |
| ORGANISATION to ALUMNI_EMPLOYMENT | One-to-Many |

## 5. Organisation Registration Workflow

1. Outreach employee logs in.
2. Employee enters organisation details.
3. Employee enters HR contact information and address.
4. System validates the information.
5. System stores the organisation record.
6. Employee can view, search, modify or delete organisation records as permitted by the use case.

## 6. Placement Offer Creation Workflow

1. Outreach employee logs in.
2. Employee selects an organisation.
3. Employee enters offer details.
4. Employee specifies maximum intake and minimum grade.
5. Employee selects one or more eligible domains, specialisations, or leaves these criteria empty.
6. System stores the offer and its eligibility mappings.

## 7. Student Placement Application Workflow

1. Student logs in.
2. System displays eligible placement offers.
3. Eligibility is evaluated using the student's domain, specialisation and computed grade against the offer criteria.
4. Student selects an offer.
5. Student uploads a CV.
6. System stores the application.
7. Student personal details and grade are stored automatically as required by the use case.

## 8. Placement Student Selection Workflow

1. Outreach employee logs in.
2. Employee views placement offers.
3. Employee selects an offer.
4. System displays eligible and applied students.
5. Employee filters students by grade, specialisation and domain.
6. Employee selects students for the offer.
7. System records the selections.

The system should validate the maximum intake before confirming selections.

## 9. Alumni Registration and Update Workflow

1. Alumni registration begins using graduation year and name search.
2. Alumni contact details are recorded.
3. Further education details can be stored.
4. Organisation and position information can be recorded.
5. Alumni can log in and update contact details, qualifications and employment information.

## 10. Business Rules

- An organisation can have multiple placement offers.
- A placement offer can be associated with multiple domains and specialisations.
- Domain and specialisation eligibility criteria may be empty.
- Students can apply to placement offers for which they are eligible.
- A CV must be associated with the relevant placement application.
- Student personal details and grade are stored automatically during application.
- Outreach employees select students for placement offers.
- The maximum intake specified for an offer must be respected.
- Alumni can have multiple educational qualifications.
- Alumni can have multiple employment records.
- Current employment can be represented by a null end date.

## 11. Important Database Constraints

Proposed constraints and validations:

- Primary keys for all entities.
- Foreign keys connecting offers to organisations and applications to students and offers.
- Composite primary keys for offer-domain and offer-specialisation mappings.
- Prevent duplicate applications by the same student for the same offer, if only one application is permitted.
- Validate minimum grade against the institution's grade scale.
- Validate selected student count against maximum intake.
- Validate employment date ranges.
- Ensure an alumni profile does not duplicate another profile for the same student, if student identity is reused.

## 12. Open Design Questions

| ID | Question |
|---|---|
| TBD-PLC-01 | What exactly does the grade field represent: GPA, CGPA, percentage or another value? |
| TBD-PLC-02 | If domain and specialisation criteria are both specified, must a student satisfy both? |
| TBD-PLC-03 | If eligibility criteria are empty, does the offer become open to all students? |
| TBD-PLC-04 | Can a student apply more than once to the same offer? |
| TBD-PLC-05 | Can a selected student withdraw from an offer? |
| TBD-PLC-06 | Can an offer's eligibility criteria be changed after applications have been received? |
| TBD-PLC-07 | Does maximum intake count selected students or only finally confirmed placements? |
| TBD-PLC-08 | Can alumni register without an existing student record? |
| TBD-PLC-09 | How should an alumnus's existing student details be linked to the alumni profile? |
| TBD-PLC-10 | Should placement history retain a snapshot of the organisation and offer details? |
| TBD-PLC-11 | Can an alumnus have multiple current employment records? |

These questions must be resolved before finalizing the schema.

## 13. Design Status

**Status:** Proposed database design.

The entities and workflows are based on the Alumni and Placement use cases. Additional eligibility, selection and alumni identity rules remain subject to the open design questions above.