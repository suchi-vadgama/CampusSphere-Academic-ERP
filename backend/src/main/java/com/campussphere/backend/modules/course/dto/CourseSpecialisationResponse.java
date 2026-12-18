package com.campussphere.backend.modules.course.dto;

import java.time.LocalDateTime;

public record CourseSpecialisationResponse(
        Long specialisationId,
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}