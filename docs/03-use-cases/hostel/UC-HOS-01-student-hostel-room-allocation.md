# UC-HOS-01: Student Hostel Room Allocation

## 1. Use Case Information

| Field | Details |
|---|---|
| Use Case ID | UC-HOS-01 |
| Use Case Name | Student Hostel Room Allocation |
| Module | Hostel Management |
| Primary Actor | Estate Department Employee |
| Goal | To allow an Estate Department Employee to view hostel rooms, check room availability, allocate available rooms to students, and modify existing room allocations. |
| Priority | High |

## 2. Description

This use case describes how an Estate Department Employee manages student hostel room allocations.

The employee can view all hostel rooms along with their allocation status. The system must display whether a room is available or already allocated and, if allocated, show the student to whom it is assigned.

The employee can:
- View all hostel rooms.
- View the student currently occupying a room.
- Identify available rooms.
- Allocate an available room to a student.
- Modify an existing room allocation.
- Filter rooms by availability, floor, and other criteria.

**Example:**

Suppose a hostel has the following rooms:

| Room Number | Floor | Allocation Status | Student |
|---|---|---|---|
| 101 | 1 | Allocated | Student A |
| 102 | 1 | Available | — |
| 201 | 2 | Allocated | Student B |
| 202 | 2 | Available | — |

If Student C needs a hostel room, the employee can filter for available rooms and allocate Room 102 to Student C.

## 3. Preconditions

1. The Estate Department Employee must have a registered account.
2. The employee must be logged in.
3. The employee must have authorization to manage hostel room allocations.
4. Hostel room records must exist in the system.
5. Student records must exist in the system for room allocation.

## 4. Main Flow

### 4.1 View All Hostel Rooms

1. The Estate Department Employee logs in.
2. The employee navigates to the Hostel Room Allocation section.
3. The system retrieves all hostel room records.
4. The system displays the room details.
5. For each room, the system displays:
   - Room number or identifier.
   - Floor information.
   - Allocation status.
   - Student information if the room is allocated.

### 4.2 Allocate an Available Room to a Student

1. The employee opens the Hostel Room Allocation section.
2. The employee identifies an available room.
3. The employee selects the room.
4. The employee searches for and selects the student who needs the room.
5. The system displays the selected room and student information.
6. The employee confirms the allocation.
7. The system validates that the room is available.
8. The system records the room allocation.
9. The system updates the room's allocation status.
10. The system displays a success message.

### 4.3 Modify an Existing Room Allocation

1. The employee opens the Hostel Room Allocation section.
2. The employee searches for or selects an existing room allocation.
3. The system displays the current room and student information.
4. The employee selects the option to modify the allocation.
5. The employee selects the required student or available room details.
6. The employee confirms the modification.
7. The system validates the requested allocation.
8. The system updates the existing allocation.
9. The system displays a confirmation message.

## 5. Business Rules

1. Only an authorized Estate Department Employee can manage hostel room allocations.
2. The system must display all hostel rooms.
3. The system must indicate whether each room is available or allocated.
4. If a room is allocated, the system must display the student associated with it.
5. Only available rooms can be allocated to a student.
6. The system must allow modification of existing room allocations.
7. The system must support filtering rooms by availability.
8. The system must support filtering rooms by floor and other available criteria.
9. The system must maintain the correct association between a room and its allocated student.

## 6. Alternative Flows

### 6.1 Employee Filters Rooms by Availability

1. The employee opens the hostel room list.
2. The employee selects the availability filter.
3. The system retrieves rooms matching the selected availability status.
4. The system displays the filtered room list.

### 6.2 Employee Filters Rooms by Floor

1. The employee opens the hostel room list.
2. The employee selects a particular floor.
3. The system retrieves rooms belonging to that floor.
4. The system displays the matching rooms and their allocation status.

### 6.3 No Available Rooms

1. The employee searches for available rooms.
2. The system finds no rooms matching the availability criteria.
3. The system displays an appropriate message.
4. No allocation is performed.

## 7. Exception Flows

1. **Room Not Found:** If the selected room does not exist, the system displays an error message.
2. **Student Not Found:** If the selected student does not exist, the system prevents the allocation.
3. **Room Already Allocated:** If another allocation has already been made for the selected room, the system prevents a duplicate allocation.
4. **Invalid Modification:** If the requested modification cannot be completed, the system displays an appropriate error message.
5. **Database Operation Failure:** If the system cannot save or update the allocation, it displays an error message and does not report the operation as successful.

## 8. Postconditions

### On Successful Room Allocation

1. The selected room is associated with the selected student.
2. The room's allocation status is updated to allocated.
3. The room list displays the updated allocation information.

### On Successful Allocation Modification

1. The existing room allocation is updated.
2. The relevant room and student associations reflect the new allocation.
3. The room availability information is updated accordingly.

### On Successful Room Viewing

1. The room list is displayed with allocation details.
2. No allocation records are modified.

## 9. Open Questions

The following details are not specified in the original requirement and need clarification during system design:

1. Can a student have only one active hostel room allocation at a time?
2. Can multiple students share the same room?
3. What student eligibility conditions must be checked before room allocation?
4. Should room capacity be maintained, or is each room intended for a single student?
5. When modifying an allocation, should the previous room automatically become available?
6. Should the system maintain historical room allocation records?
7. What additional filters should be supported apart from availability and floor?
8. Should room allocation require confirmation from the student?

These questions will remain open until the corresponding business requirements are confirmed.