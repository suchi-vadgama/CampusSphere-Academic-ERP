package com.campussphere.backend.modules.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CourseSpecialisationRequest(

        @NotBlank(message = "Specialisation name is required")
        @Size(max = 120, message = "Name cannot exceed 120 characters")
        String name,

        String description
) {}