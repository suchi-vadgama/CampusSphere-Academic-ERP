package com.campussphere.backend.modules.course.dto;

import java.time.LocalDateTime;

public record CourseResponse(
        Long courseId,
        String courseCode,
        String courseName,
        Integer credits,
        Long specialisationId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}