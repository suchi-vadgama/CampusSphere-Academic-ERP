# UC-ADM-02: Compute Student Specialisation

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ADM-02 |
| Use Case Name | Compute Student Specialisation |
| Module | Administration |
| Primary Actor | Administrative Department Employee |
| Source Requirement | FR-ADM-02 |
| Priority | High |

## 2. Description

This use case describes how an Administrative Department Employee views and computes the specialisations achieved by students.

The system calculates a student's specialisation based on the cumulative credits of the selected courses belonging to a particular specialisation within a domain.

A student is considered to have achieved a specialisation when the cumulative credits of the selected courses in that specialisation exceed 20 credits.

The system also allows the employee to view specialisations of all students and filter students using criteria such as academic domain and specialisation.

## 3. Preconditions

1. The Administrative Department Employee must be logged in to the ERP system.
2. The employee must be authorized to access student specialisation information.
3. Student academic records must be available.
4. Course credit information and course specialisation information must be available.

*Note: Preconditions 2–4 are workflow dependencies inferred from the calculation requirements.*

## 4. Main Flow

### A. View Student Specialisations

1. The Administrative Department Employee logs in to the ERP system.
2. The employee opens the Administration module.
3. The employee selects Compute Student Specialisation.
4. The system retrieves student academic information.
5. The system retrieves the courses selected by each student.
6. The system retrieves the credit values and specialisations associated with those courses.
7. The system calculates the cumulative credits for each specialisation within the student's domain.
8. The system determines whether the cumulative credits exceed 20.
9. The system identifies the specialisations achieved by each student.
10. The system displays the specialisation information for all students.

### B. Filter Students by Domain

1. The employee opens the student specialisation section.
2. The employee selects a particular academic domain.
3. The system retrieves students belonging to that domain.
4. The system displays their specialisation information.

### C. Filter Students by Specialisation

1. The employee opens the student specialisation section.
2. The employee selects a particular specialisation.
3. The system retrieves students associated with the selected specialisation.
4. The system displays the matching student information.

### D. Filter Students Using Other Criteria

1. The employee opens the student specialisation section.
2. The employee selects other available filtering criteria.
3. The system retrieves students matching the selected criteria.
4. The system displays the filtered results.

## 5. Business Rules

1. A student's specialisation must be determined using the courses selected by that student.
2. Course credits must be accumulated separately for each specialisation within a particular domain.
3. A student achieves a specialisation when the cumulative credits of selected courses belonging to that specialisation exceed 20.
4. Exactly 20 credits do not satisfy the specialisation requirement.
5. The system must allow the employee to view specialisations of all students.
6. The system must support filtering students by domain and specialisation, along with other available criteria.

## 6. Calculation Example

Consider a student who has selected the following courses:

| Course | Specialisation | Credits |
|---|---|---:|
| Machine Learning | Data Science | 4 |
| Data Mining | Data Science | 4 |
| Big Data Analytics | Data Science | 4 |
| Deep Learning | Data Science | 4 |
| Data Engineering | Data Science | 4 |
| Computer Networks | Theory & Systems | 4 |

### Data Science Calculation

Total credits:

4 + 4 + 4 + 4 + 4 = 20

Result: Specialisation NOT achieved because the total is not greater than 20.

### Theory & Systems Calculation

Total credits:

4

Result: Specialisation NOT achieved.

If the student selects another Data Science course worth 3 credits, the cumulative Data Science credits become 23.

Result: Data Science specialisation achieved because 23 > 20.

*Note: The course names and credit values above are illustrative examples, not additional requirements from the original specification.*

## 7. Alternative Flows

### A1: No Students Available

1. The employee opens the student specialisation section.
2. The system finds no registered students.
3. The system displays an appropriate message.
4. No student specialisation records are displayed.

### A2: No Specialisation Achieved

1. The system calculates the cumulative credits for a student's selected courses.
2. The system determines that the cumulative credits do not exceed 20 for any specialisation.
3. The system indicates that no specialisation has been achieved for that student.

### A3: No Students Match the Selected Filter

1. The employee applies a domain or specialisation filter.
2. The system finds no matching students.
3. The system displays an appropriate message.

## 8. Exception Flows

### E1: Student Academic Information Retrieval Failure

1. The system attempts to retrieve student academic information.
2. The system encounters an error.
3. The system displays an appropriate error message.
4. Specialisation calculation is not reported as successful.

### E2: Course Credit Information Unavailable

1. The system retrieves the student's selected courses.
2. The system cannot retrieve the required credit information for one or more courses.
3. The system reports that the calculation cannot be completed reliably.
4. The system displays an appropriate error message.

### E3: Specialisation Calculation Failure

1. The system begins calculating cumulative credits.
2. The system encounters an unexpected error.
3. The system displays an appropriate error message.
4. The system does not report an incorrect calculation as successful.

## 9. Postconditions

### Success

- Cumulative credits are calculated separately for each specialisation within a domain.
- Students who satisfy the greater-than-20-credit condition are identified as having achieved the corresponding specialisation.
- The employee can view specialisation information for all students.
- The employee can filter students by domain, specialisation and other available criteria.

### Failure

- The system does not report an unsuccessful calculation as successful.
- The system displays an appropriate error message.

## 10. Open Questions

1. Should the specialisation be calculated using all selected courses or only successfully completed courses?
2. Should courses from different academic semesters be included in the same cumulative calculation?
3. Can a student achieve multiple specialisations within the same domain?
4. Should the calculated specialisation be stored permanently or computed whenever the employee opens the page?
5. What should happen if a student's selected course or course credits are modified later?
6. Should the system display the cumulative credit total along with the achieved specialisation?
7. How should courses associated with multiple specialisations be handled?

These questions must be clarified during detailed system design.