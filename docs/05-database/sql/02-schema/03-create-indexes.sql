
-- CampusSphere Academic ERP
-- Performance indexes
-- Execute while connected to campus_sphere_db

-- Student
CREATE INDEX idx_student_domain
ON student(domain_id);

-- Course
CREATE INDEX idx_course_specialisation
ON course(specialisation_id);

CREATE INDEX idx_course_offering_course
ON course_offering(course_id);

-- Enrollment
CREATE INDEX idx_enrollment_offering
ON student_enrollment(offering_id);

-- Prerequisites
CREATE INDEX idx_prerequisite_course
ON course_prerequisite(prerequisite_course_id);

-- Faculty
CREATE INDEX idx_faculty_assignment_offering
ON faculty_course_assignment(offering_id);

CREATE INDEX idx_student_grade_faculty
ON student_grade(faculty_id);

CREATE INDEX idx_ta_assignment_student
ON course_ta_assignment(student_id);

-- Finance
CREATE INDEX idx_student_bill_student
ON student_bill(student_id);

CREATE INDEX idx_fee_payment_bill
ON fee_payment(bill_id);

CREATE INDEX idx_employee_salary_employee
ON employee_salary(employee_id);

CREATE INDEX idx_salary_disbursement_salary
ON salary_disbursement(salary_id);

-- Hostel
CREATE INDEX idx_room_allocation_student
ON room_allocation(student_id);

CREATE INDEX idx_room_allocation_room
ON room_allocation(room_id);

CREATE INDEX idx_room_swap_request_receiver
ON room_swap_request(receiver_id);

-- Placement
CREATE INDEX idx_placement_application_student
ON placement_application(student_id);

CREATE INDEX idx_placement_application_offer
ON placement_application(offer_id);

-- Alumni
CREATE INDEX idx_qualification_alumni
ON educational_qualification(alumni_id);

CREATE INDEX idx_alumni_employment_alumni
ON alumni_employment(alumni_id);
