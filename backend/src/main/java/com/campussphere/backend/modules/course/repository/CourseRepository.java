
package com.campussphere.backend.modules.course.repository;

import com.campussphere.backend.modules.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    boolean existsByCourseCodeIgnoreCase(String courseCode);

    boolean existsBySpecialisationId(Long specialisationId);

    List<Course> findBySpecialisationIdOrderByCourseNameAsc(
            Long specialisationId
    );
}
