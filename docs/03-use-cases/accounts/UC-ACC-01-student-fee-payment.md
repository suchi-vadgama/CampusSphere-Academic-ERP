# UC-ACC-01: Student Fee Payment

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-ACC-01 |
| Use Case Name | Student Fee Payment |
| Module | Accounts |
| Primary Actor | Student |
| Goal | To allow a student to view pending fee bills, pay fees in multiple instalments, and track payments against the total bill amount. |
| Priority | High |

## 2. Description

This use case describes how a student can view their fee bills and make payments.

A student may have multiple fee bills, and the amount of each bill may differ between students. The system should display the bills due for the logged-in student.

The student can pay a bill in multiple instalments instead of paying the entire amount at once. The system must track each instalment and update the remaining amount.

**Example:**

Suppose a student's fee bill is ₹10,000.

| Payment | Amount |
|---|---:|
| First instalment | ₹4,000 |
| Second instalment | ₹3,000 |
| Third instalment | ₹3,000 |
| **Total paid** | **₹10,000** |

After the first instalment, the remaining amount is ₹6,000. After the second instalment, it becomes ₹3,000. Once the final instalment is paid, the outstanding balance becomes ₹0.

## 3. Preconditions

1. The student must be registered in the Academic ERP system.
2. The student must be logged in.
3. Fee bills must have been created and associated with the student.
4. The student must have at least one bill available to view or pay.

## 4. Main Flow

1. The student logs in to the Academic ERP system.
2. The student navigates to the Fee Payment section.
3. The system retrieves the fee bills associated with the logged-in student.
4. The system displays the available bills and their payment details.
5. The student selects a bill they want to pay.
6. The system displays the total bill amount, amount already paid, and outstanding balance.
7. The student enters the amount they want to pay as an instalment.
8. The system validates the entered amount.
9. The payment is processed according to the configured payment process.
10. The system records the instalment against the selected bill.
11. The system updates the total amount paid and outstanding balance.
12. The system displays the updated payment details to the student.

## 5. Business Rules

1. A student may have multiple fee bills.
2. Different students may have different fee amounts.
3. A student must be able to pay a bill in multiple instalments.
4. Each instalment must be tracked separately against its corresponding bill.
5. The system must maintain the total bill amount, total amount paid, and outstanding balance.
6. The outstanding balance must be calculated as:

   **Outstanding Balance = Total Bill Amount − Total Amount Paid**

7. Once the entire bill amount has been paid, the outstanding balance becomes zero.
8. Payments must be associated with the correct student and fee bill.

## 6. Alternative Flows

### 6.1 Student Has Multiple Bills

1. The system displays all fee bills associated with the student.
2. The student selects one particular bill.
3. The system displays the payment details for that bill.
4. The student proceeds with the payment process.

### 6.2 Student Pays the Entire Outstanding Amount

1. The student selects a pending bill.
2. The system displays the outstanding balance.
3. The student enters the entire outstanding amount.
4. The system processes and records the payment.
5. The outstanding balance becomes zero.

### 6.3 Student Pays a Partial Amount

1. The student selects a pending bill.
2. The student enters an amount smaller than the outstanding balance.
3. The system processes and records the instalment.
4. The system updates the outstanding balance.
5. The bill remains partially paid until the full amount is received.

## 7. Exception Flows

1. **No Fee Bills Available:** If the student has no fee bills, the system displays an appropriate message.
2. **Invalid Payment Amount:** If the entered amount is invalid, the system displays an error message.
3. **Payment Failure:** If payment processing fails, the system must not treat the unsuccessful payment as a completed instalment.
4. **Payment Recording Failure:** If the payment cannot be recorded, the system must avoid updating the bill as successfully paid.

## 8. Postconditions

### On Successful Payment

1. The payment instalment is recorded against the selected fee bill.
2. The total amount paid is updated.
3. The outstanding balance is recalculated.
4. The student can view the updated bill status.

### On Unsuccessful Payment

1. No successful payment instalment should be recorded.
2. The outstanding balance should remain unchanged.
3. The student is informed that the payment was unsuccessful.

## 9. Open Questions

The following details are not specified in the original requirement and need to be decided during design:

1. Which payment methods should be supported?
2. Should the system integrate with an external payment gateway?
3. How will payment confirmation or verification be handled?
4. Should there be a minimum permitted instalment amount?
5. What should happen if a student attempts to pay more than the outstanding balance?
6. How should duplicate or simultaneous payment attempts be handled?
7. Should failed payments be retained in a separate transaction history?
8. What is the process for refunds or payment reversals?

These questions will remain open until the corresponding business requirements are confirmed.