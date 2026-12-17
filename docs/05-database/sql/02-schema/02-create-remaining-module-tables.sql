
-- CampusSphere Academic ERP
-- Remaining module tables
-- Execute while connected to campus_sphere_db

-- 1. Student Bills
CREATE TABLE student_bill (
    bill_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES student(student_id),
    total_amount NUMERIC(12,2) NOT NULL CHECK (total_amount >= 0),
    outstanding_amount NUMERIC(12,2) NOT NULL,
    bill_date DATE NOT NULL DEFAULT CURRENT_DATE,
    due_date DATE,
    status VARCHAR(30) NOT NULL
        CHECK (status IN ('UNPAID', 'PARTIALLY_PAID', 'PAID')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CHECK (outstanding_amount >= 0 AND outstanding_amount <= total_amount)
);

-- 2. Fee Payments
CREATE TABLE fee_payment (
    payment_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    bill_id BIGINT NOT NULL REFERENCES student_bill(bill_id),
    amount NUMERIC(12,2) NOT NULL CHECK (amount > 0),
    payment_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    payment_reference VARCHAR(100) UNIQUE,
    status VARCHAR(30) NOT NULL
        CHECK (status IN ('SUCCESS', 'FAILED', 'PENDING'))
);

-- 3. Employee Salary
CREATE TABLE employee_salary (
    salary_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    employee_id BIGINT NOT NULL REFERENCES employee(employee_id),
    salary_amount NUMERIC(12,2) NOT NULL CHECK (salary_amount >= 0),
    effective_from DATE NOT NULL,
    effective_to DATE,
    CHECK (effective_to IS NULL OR effective_to >= effective_from)
);

-- 4. Salary Disbursement
CREATE TABLE salary_disbursement (
    disbursement_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    salary_id BIGINT NOT NULL REFERENCES employee_salary(salary_id),
    amount NUMERIC(12,2) NOT NULL CHECK (amount > 0),
    disbursement_date DATE NOT NULL DEFAULT CURRENT_DATE,
    payment_period VARCHAR(7) NOT NULL,
    payment_reference VARCHAR(100) UNIQUE,
    status VARCHAR(30) NOT NULL
        CHECK (status IN ('PENDING', 'SUCCESS', 'FAILED'))
);

-- 5. Hostel
CREATE TABLE hostel (
    hostel_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    hostel_name VARCHAR(120) NOT NULL
);

-- 6. Hostel Rooms
CREATE TABLE hostel_room (
    room_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    hostel_id BIGINT NOT NULL REFERENCES hostel(hostel_id),
    room_number VARCHAR(30) NOT NULL,
    floor INTEGER NOT NULL,
    capacity INTEGER NOT NULL CHECK (capacity > 0),
    UNIQUE (hostel_id, room_number)
);

-- 7. Room Allocation
CREATE TABLE room_allocation (
    allocation_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES student(student_id),
    room_id BIGINT NOT NULL REFERENCES hostel_room(room_id),
    allocation_date DATE NOT NULL DEFAULT CURRENT_DATE,
    allocation_end_date DATE,
    status VARCHAR(30) NOT NULL
        CHECK (status IN ('ACTIVE', 'ENDED')),
    CHECK (
        allocation_end_date IS NULL
        OR allocation_end_date >= allocation_date
    )
);

-- 8. Room Swap Requests
CREATE TABLE room_swap_request (
    request_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    requester_id BIGINT NOT NULL REFERENCES student(student_id),
    receiver_id BIGINT NOT NULL REFERENCES student(student_id),
    status VARCHAR(30) NOT NULL
        CHECK (status IN ('PENDING', 'ACCEPTED', 'REJECTED', 'CANCELLED')),
    request_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    response_date TIMESTAMP,
    CHECK (requester_id <> receiver_id)
);

-- 9. Organisation
CREATE TABLE organisation (
    organisation_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    organisation_name VARCHAR(150) NOT NULL,
    hr_contact VARCHAR(150),
    address TEXT
);

-- 10. Placement Offer
CREATE TABLE placement_offer (
    offer_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    organisation_id BIGINT NOT NULL REFERENCES organisation(organisation_id),
    minimum_grade NUMERIC(5,2),
    maximum_intake INTEGER NOT NULL CHECK (maximum_intake > 0),
    application_deadline DATE,
    CHECK (minimum_grade IS NULL OR minimum_grade >= 0)
);

-- 11. Placement Offer Domain
CREATE TABLE placement_offer_domain (
    offer_id BIGINT NOT NULL REFERENCES placement_offer(offer_id),
    domain_id BIGINT NOT NULL REFERENCES student_domain(domain_id),
    PRIMARY KEY (offer_id, domain_id)
);

-- 12. Placement Offer Specialisation
CREATE TABLE placement_offer_specialisation (
    offer_id BIGINT NOT NULL REFERENCES placement_offer(offer_id),
    specialisation_id BIGINT NOT NULL
        REFERENCES course_specialisation(specialisation_id),
    PRIMARY KEY (offer_id, specialisation_id)
);

-- 13. Placement Application
CREATE TABLE placement_application (
    application_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES student(student_id),
    offer_id BIGINT NOT NULL REFERENCES placement_offer(offer_id),
    cv_path TEXT NOT NULL,
    grade_snapshot NUMERIC(5,2),
    application_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(30) NOT NULL,
    UNIQUE (student_id, offer_id)
);

-- 14. Placement Selection
CREATE TABLE placement_selection (
    selection_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    application_id BIGINT NOT NULL UNIQUE
        REFERENCES placement_application(application_id),
    selected_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    selection_status VARCHAR(30) NOT NULL
);

-- 15. Alumni Profile
CREATE TABLE alumni_profile (
    alumni_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id BIGINT UNIQUE REFERENCES student(student_id),
    graduation_year INTEGER NOT NULL,
    contact_email VARCHAR(150),
    contact_phone VARCHAR(20)
);

-- 16. Educational Qualification
CREATE TABLE educational_qualification (
    qualification_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alumni_id BIGINT NOT NULL REFERENCES alumni_profile(alumni_id),
    qualification_name VARCHAR(150) NOT NULL,
    institution_name VARCHAR(150),
    completion_year INTEGER
);

-- 17. Alumni Employment
CREATE TABLE alumni_employment (
    employment_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    alumni_id BIGINT NOT NULL REFERENCES alumni_profile(alumni_id),
    organisation_id BIGINT NOT NULL REFERENCES organisation(organisation_id),
    position_title VARCHAR(150) NOT NULL,
    start_date DATE,
    end_date DATE,
    CHECK (end_date IS NULL OR start_date IS NULL OR end_date >= start_date)
);
