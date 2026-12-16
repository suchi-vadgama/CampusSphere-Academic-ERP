# UC-ACC-03: Student View Bill History

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ACC-03 |
| Use Case Name | Student View Bill History |
| Module | Accounts |
| Primary Actor | Student |
| Goal | To allow students to view outstanding bills, previously paid bills, individual instalments, total payments, and download fee receipts. |
| Priority | High |

## 2. Description

This use case describes how a student can view their fee payment history through the Academic ERP system.

The student should be able to view:

- Bills that are currently due.
- Bills that have already been paid.
- Each instalment paid against a bill.
- The total amount paid.
- The outstanding amount.
- An option to download the fee receipt.

If a student pays a bill in multiple instalments, the system must display each payment separately rather than showing only the combined amount.

**Example:**

Suppose a student's fee bill is ₹10,000 and the student pays it in three instalments.

| Payment | Amount |
|---|---:|
| First instalment | ₹4,000 |
| Second instalment | ₹3,000 |
| Third instalment | ₹3,000 |
| **Total paid** | **₹10,000** |
| **Outstanding amount** | **₹0** |

The student should be able to see all three instalments separately, along with the total amount paid and the remaining balance.

## 3. Preconditions

1. The student must be registered in the Academic ERP system.
2. The student must be logged in.
3. Fee bills must exist for the student.
4. Payment records must exist if the student wants to view previous instalments.

## 4. Main Flow

1. The student logs in to the Academic ERP system.
2. The student navigates to the Bill History section.
3. The system retrieves all fee bills associated with the logged-in student.
4. The system displays the student's outstanding bills and previously paid bills.
5. The student selects a particular bill to view its details.
6. The system displays:
   - Total bill amount.
   - Individual instalment payments.
   - Total amount paid.
   - Outstanding amount.
7. The student reviews the payment history.
8. The student selects the option to download a fee receipt.
9. The system generates or retrieves the corresponding fee receipt.
10. The student downloads the receipt.

## 5. Business Rules

1. Only the logged-in student should be able to access their own bill history.
2. The system must display outstanding bills.
3. The system must display previously paid bills.
4. Each instalment payment must be displayed separately.
5. The system must display the total amount paid against each bill.
6. The system must display the outstanding amount against each bill.
7. The system must provide an option to download a fee receipt.
8. Payment history must be associated with the correct student and fee bill.

The outstanding amount is calculated as:

**Outstanding Amount = Total Bill Amount − Total Amount Paid**

## 6. Alternative Flows

### 6.1 Student Has Multiple Bills

1. The student opens the Bill History section.
2. The system retrieves all bills associated with the student.
3. The system displays the available bills.
4. The student selects a particular bill.
5. The system displays the payment history for that bill.

### 6.2 Student Has Paid a Bill in Multiple Instalments

1. The student selects a bill.
2. The system retrieves all successful instalment records associated with that bill.
3. The system displays each instalment separately.
4. The system displays the total amount paid.
5. The system displays the remaining outstanding amount.

### 6.3 Student Downloads a Fee Receipt

1. The student selects a bill or payment record.
2. The student chooses the download receipt option.
3. The system retrieves or generates the corresponding receipt.
4. The student downloads the receipt.

## 7. Exception Flows

1. **No Bills Available:** If the student has no fee bills, the system displays an appropriate message.
2. **No Payment History Available:** If no instalments have been recorded, the system displays that no payment history is available.
3. **Receipt Not Available:** If the requested receipt cannot be generated or retrieved, the system displays an appropriate error message.
4. **Unauthorized Access:** If a student attempts to access another student's bill history, the system denies access.
5. **Data Retrieval Failure:** If the system cannot retrieve bill or payment details, it displays an error message.

## 8. Postconditions

### On Successful Bill History Viewing

1. The student's outstanding and previously paid bills are displayed.
2. Individual instalment records are visible.
3. The total amount paid and outstanding amount are displayed.
4. No financial records are modified.

### On Successful Receipt Download

1. The requested fee receipt is available to the student.
2. The corresponding bill and payment records remain unchanged.

## 9. Open Questions

The following details are not specified in the original requirement and need clarification during system design:

1. Should a separate receipt be generated for every instalment, or only one receipt for the complete bill?
2. What format should downloaded receipts use, such as PDF?
3. Should receipts contain a unique receipt number?
4. Should students be able to filter bill history by academic year or semester?
5. How should reversed or refunded payments appear in the history?
6. Should students be able to download receipts for individual instalments as well as the complete bill?

These questions will remain open until the corresponding business requirements are confirmed.