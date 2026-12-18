package com.campussphere.backend.modules.course.repository;

import com.campussphere.backend.modules.course.entity.CourseOffering;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseOfferingRepository
        extends JpaRepository<CourseOffering, Long> {

    boolean existsByCourseIdAndAcademicYearAndSemester(
            Long courseId,
            String academicYear,
            String semester
    );

    Optional<CourseOffering> findByCourseId(Long courseId);
}