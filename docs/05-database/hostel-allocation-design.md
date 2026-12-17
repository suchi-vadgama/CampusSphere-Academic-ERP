# DB-007: Hostel Room Allocation and Room Swapping Design

## 1. Purpose

This document describes the proposed database design for hostel room allocation and room swapping in CampusSphere.

It covers:
- Hostel and room information.
- Allocation of rooms to students.
- Modification of existing room allocations.
- Student room swap requests.
- Acceptance or rejection of swap requests.
- Updating room allocations after an accepted swap.

## 2. Requirement References

- UC-HOS-01: Student Hostel Room Allocation
- UC-HOS-02: Student Room Swapping Application

## 3. Proposed Entities

### 3.1 HOSTEL

Stores information about each hostel.

| Attribute | Description |
|---|---|
| hostel_id (PK) | Unique hostel identifier |
| hostel_name | Name of the hostel |
| location | Hostel location |
| created_at | Record creation timestamp |

### 3.2 HOSTEL_ROOM

Stores individual rooms belonging to a hostel.

| Attribute | Description |
|---|---|
| room_id (PK) | Unique room identifier |
| hostel_id (FK) | References HOSTEL |
| room_number | Room number |
| floor_number | Floor on which the room is located |
| capacity | Maximum number of students allowed |
| created_at | Record creation timestamp |

A hostel can contain multiple rooms. Each room belongs to one hostel.

### 3.3 ROOM_ALLOCATION

Stores room allocation records for students.

| Attribute | Description |
|---|---|
| allocation_id (PK) | Unique allocation identifier |
| student_id (FK) | References STUDENT |
| room_id (FK) | References HOSTEL_ROOM |
| allocation_start_date | Date from which allocation is effective |
| allocation_end_date | Date allocation ends; nullable for current allocation |
| allocation_status | Current or historical allocation status |
| created_at | Record creation timestamp |
| updated_at | Last modification timestamp |

**Important:** A student may have multiple historical allocation records, but should not have multiple active room allocations at the same time.

### 3.4 ROOM_SWAP_REQUEST

Stores room exchange requests between students.

| Attribute | Description |
|---|---|
| swap_request_id (PK) | Unique request identifier |
| requester_student_id (FK) | Student initiating the request |
| receiver_student_id (FK) | Student receiving the request |
| requester_allocation_id (FK) | Requester's current room allocation |
| receiver_allocation_id (FK) | Receiver's current room allocation |
| request_status | Pending, Accepted or Rejected |
| requested_at | Date and time of request |
| responded_at | Date and time of recipient's response |

The allocation references identify the two room allocations involved in the requested exchange.

## 4. Relationships

| Relationship | Cardinality |
|---|---|
| HOSTEL to HOSTEL_ROOM | One-to-Many |
| STUDENT to ROOM_ALLOCATION | One-to-Many over time |
| HOSTEL_ROOM to ROOM_ALLOCATION | One-to-Many over time |
| STUDENT to ROOM_SWAP_REQUEST as requester | One-to-Many |
| STUDENT to ROOM_SWAP_REQUEST as receiver | One-to-Many |
| ROOM_ALLOCATION to ROOM_SWAP_REQUEST | One-to-Many over time |

## 5. Room Allocation Workflow

1. Estate employee logs in.
2. Employee views the available hostel rooms and existing allocations.
3. Employee filters rooms using details such as availability and floor.
4. Employee selects a student and an available room.
5. System validates room capacity and existing active allocations.
6. System creates the room allocation record.
7. The allocation becomes active.

When an existing allocation is modified, the previous allocation should be retained as historical information, and the new allocation should be recorded.

## 6. Room Swapping Workflow

1. Student A logs in.
2. Student A selects Student B and requests a room exchange.
3. System records the request with status `PENDING`.
4. Student B receives the request when logging in.
5. Student B can accept or reject the request.
6. If rejected, the request status becomes `REJECTED`.
7. If accepted:
   - System validates that both referenced allocations are still active.
   - System exchanges the room assignments.
   - System updates the allocation records within a database transaction.
   - The request status becomes `ACCEPTED`.

The exchange must be atomic: either both room assignments are updated successfully, or neither is changed.

## 7. Business Rules

- Every room must belong to a hostel.
- A room must not exceed its configured capacity.
- A student should have only one active room allocation at a time.
- Only an available room should be assigned through the normal allocation workflow.
- A swap request must identify two different students.
- Both students must have valid active room allocations when the swap is processed.
- A rejected request must not change either student's room allocation.
- An accepted request must exchange both room assignments consistently.
- Historical allocation information should be preserved.

## 8. Important Database Constraints

Proposed constraints and validations:

- Primary keys for all four entities.
- Foreign keys connecting rooms to hostels, allocations to students and rooms, and swap requests to students and allocations.
- Positive room capacity.
- Unique room number within a hostel.
- Prevent more than one active allocation for the same student.
- Validate that requester and receiver are different students.
- Validate that both allocation records belong to the students referenced by the swap request.

Some rules, particularly capacity and concurrent allocation checks, require transactional application-level validation in addition to database constraints.

## 9. Open Design Questions

| ID | Question |
|---|---|
| TBD-HOS-01 | Can a room accommodate multiple students, or is one room assigned to only one student? |
| TBD-HOS-02 | Can a student have more than one pending swap request? |
| TBD-HOS-03 | Can a student cancel a pending swap request? |
| TBD-HOS-04 | Can students swap rooms across different hostels? |
| TBD-HOS-05 | What should happen if one student's allocation changes while a swap request is pending? |
| TBD-HOS-06 | Does the room swap require any additional approval beyond the receiving student's acceptance? |

These questions must be resolved before finalizing database constraints and implementation details.

## 10. Design Status

**Status:** Proposed database design.

The entities and workflows are based on the hostel use cases. Additional constraints and workflow details remain subject to the open design questions above.