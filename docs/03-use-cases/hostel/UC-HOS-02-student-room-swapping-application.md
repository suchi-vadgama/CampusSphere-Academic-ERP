# UC-HOS-02: Student Room Swapping Application

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HOS-02 |
| Use Case Name | Student Room Swapping Application |
| Module | Hostel Management |
| Primary Actor | Student |
| Secondary Actor | Another Student (Receiving Student) |
| Goal | To allow students to request an exchange of hostel rooms and complete the exchange if the receiving student accepts the request. |
| Priority | Medium |

## 2. Description

This use case describes how students can request to exchange their currently allocated hostel rooms with another student.

The system must allow a student to send a room exchange request to another student. When the receiving student logs in, the system must display the received request and provide options to accept or reject it.

If the receiving student accepts the request, the system must swap the room allocation details between both students and update the relevant records accordingly.

**Example:**

Suppose:

- Student A is allocated Room 101.
- Student B is allocated Room 205.

Student A wants to exchange rooms with Student B.

1. Student A sends a room exchange request to Student B.
2. Student B logs in and receives the request.
3. Student B accepts the request.
4. The system swaps their room allocations.

After the exchange:

| Student | Previous Room | New Room |
|---|---|---|
| Student A | 101 | 205 |
| Student B | 205 | 101 |

## 3. Preconditions

1. Both students must have registered accounts in the Academic ERP system.
2. Both students must be logged in when performing their respective actions.
3. Both students must have existing hostel room allocations.
4. The student initiating the request must be able to identify the intended receiving student.

## 4. Main Flow

1. Student A logs in to the Academic ERP system.
2. Student A navigates to the Hostel Room Swapping section.
3. Student A selects the option to request a room exchange.
4. The system displays the available student selection interface.
5. Student A selects Student B as the receiving student.
6. Student A submits the room exchange request.
7. The system records the request and associates it with both students.
8. Student B logs in to the Academic ERP system.
9. The system displays the received room exchange request.
10. Student B reviews the request.
11. Student B selects the Accept option.
12. The system swaps the room allocation details of Student A and Student B.
13. The system updates the relevant room allocation records.
14. The system displays a confirmation message indicating that the room exchange was completed.

## 5. Business Rules

1. A student must be logged in to submit a room exchange request.
2. The receiving student must be able to view the received request after logging in.
3. The receiving student must have the option to accept or reject the request.
4. If the receiving student accepts the request, the system must swap the room allocation details of both students.
5. The relevant records must be updated after a successful room exchange.
6. The room exchange must not be completed unless the receiving student accepts the request.

## 6. Alternative Flows

### 6.1 Receiving Student Accepts the Request

1. Student B logs in.
2. The system displays the room exchange request from Student A.
3. Student B reviews the request.
4. Student B selects Accept.
5. The system swaps the room allocation details.
6. The system updates the relevant records.
7. The system displays a success message.

### 6.2 Receiving Student Rejects the Request

1. Student B logs in.
2. The system displays the room exchange request from Student A.
3. Student B reviews the request.
4. Student B selects Reject.
5. The system records the rejection or otherwise marks the request as rejected.
6. No room allocation details are changed.

## 7. Exception Flows

1. **Receiving Student Not Found:** If the selected receiving student does not exist, the system displays an appropriate error message.
2. **Room Allocation Not Found:** If either student's room allocation cannot be found, the system cannot complete the exchange.
3. **Request Processing Failure:** If the system fails to record the room exchange request, it informs the initiating student.
4. **Room Exchange Update Failure:** If the system fails to update the room allocation records, it must avoid leaving the two students with inconsistent allocation details.
5. **Request No Longer Valid:** If either student's allocation changes before the request is accepted, the system should validate the current allocations before completing the exchange.

## 8. Postconditions

### On Successful Room Exchange

1. Student A is allocated the room previously assigned to Student B.
2. Student B is allocated the room previously assigned to Student A.
3. The relevant room allocation records are updated.
4. The system reflects the new room assignments.

### On Rejected Request

1. The request is marked as rejected.
2. Both students retain their existing room allocations.
3. No room allocation records are changed.

## 9. Open Questions

The following details are not specified in the original requirement and need clarification during system design:

1. Can a student have multiple pending room exchange requests at the same time?
2. Can a student cancel a room exchange request before the receiving student responds?
3. Should a request automatically expire after a certain period?
4. Can students exchange rooms only within the same hostel or across different hostels?
5. Should the Estate Department Employee approve a room exchange after both students agree?
6. What should happen if one student's room allocation changes while a request is pending?
7. Should the system maintain a complete history of accepted and rejected room exchange requests?
8. Should students receive notifications when a room exchange request is submitted, accepted, or rejected?

These questions will remain open until the corresponding business requirements are confirmed.