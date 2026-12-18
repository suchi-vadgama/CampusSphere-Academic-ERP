package com.campussphere.backend.modules.course.repository;

import com.campussphere.backend.modules.course.entity.CoursePrerequisite;
import com.campussphere.backend.modules.course.entity.CoursePrerequisiteId;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoursePrerequisiteRepository
        extends JpaRepository<CoursePrerequisite, CoursePrerequisiteId> {

    boolean existsById_PrerequisiteCourseId(Long prerequisiteCourseId);

    List<CoursePrerequisite> findById_CourseId(Long courseId);
}