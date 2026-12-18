package com.campussphere.backend.modules.course.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record CourseUpdateRequest(

        @NotBlank(message = "Course code is required")
        @Size(max = 30, message = "Course code cannot exceed 30 characters")
        String courseCode,

        @NotBlank(message = "Course name is required")
        @Size(max = 150, message = "Course name cannot exceed 150 characters")
        String courseName,

        @NotNull(message = "Credits are required")
        @Positive(message = "Credits must be greater than zero")
        Integer credits,

        @NotNull(message = "Specialisation ID is required")
        @Positive(message = "Specialisation ID must be positive")
        Long specialisationId,

        @NotBlank(message = "Academic year is required")
        @Pattern(
                regexp = "^\\d{4}-\\d{4}$",
                message = "Academic year must follow YYYY-YYYY format"
        )
        String academicYear,

        @NotBlank(message = "Semester is required")
        @Pattern(
                regexp = "^(ODD|EVEN)$",
                flags = Pattern.Flag.CASE_INSENSITIVE,
                message = "Semester must be ODD or EVEN"
        )
        String semester,

        @NotNull(message = "Capacity is required")
        @Positive(message = "Capacity must be greater than zero")
        Integer capacity,

        String schedule,

        List<@NotNull @Positive Long> prerequisiteCourseIds
) {}