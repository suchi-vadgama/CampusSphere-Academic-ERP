
package com.campussphere.backend.modules.course.dto;

import java.time.LocalDateTime;
import java.util.List;

public record CourseCreatedResponse(

        Long courseId,
        String courseCode,
        String courseName,
        Integer credits,
        Long specialisationId,

        Long offeringId,
        String academicYear,
        String semester,
        Integer capacity,
        String schedule,

        List<Long> prerequisiteCourseIds,

        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {}
