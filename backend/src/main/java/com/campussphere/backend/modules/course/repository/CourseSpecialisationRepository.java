package com.campussphere.backend.modules.course.repository;

import com.campussphere.backend.modules.course.entity.CourseSpecialisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseSpecialisationRepository
        extends JpaRepository<CourseSpecialisation, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndSpecialisationIdNot(
            String name,
            Long specialisationId
    );
}