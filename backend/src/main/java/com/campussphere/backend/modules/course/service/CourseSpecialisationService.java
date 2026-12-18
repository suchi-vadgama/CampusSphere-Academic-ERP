package com.campussphere.backend.modules.course.service;

import com.campussphere.backend.modules.course.dto.CourseSpecialisationRequest;
import com.campussphere.backend.modules.course.dto.CourseSpecialisationResponse;
import com.campussphere.backend.modules.course.entity.CourseSpecialisation;
import com.campussphere.backend.modules.course.repository.CourseRepository;
import com.campussphere.backend.modules.course.repository.CourseSpecialisationRepository;
import com.campussphere.backend.modules.course.dto.CourseResponse;
import com.campussphere.backend.modules.course.entity.Course;


import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CourseSpecialisationService {

    private final CourseSpecialisationRepository specialisationRepository;
    private final CourseRepository courseRepository;

    public CourseSpecialisationService(
            CourseSpecialisationRepository specialisationRepository,
            CourseRepository courseRepository) {

        this.specialisationRepository = specialisationRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public List<CourseSpecialisationResponse> getAllSpecialisations() {

        return specialisationRepository
                .findAll(Sort.by(Sort.Direction.ASC, "name"))
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CourseSpecialisationResponse getSpecialisationById(Long id) {

        CourseSpecialisation specialisation =
                findSpecialisation(id);

        return mapToResponse(specialisation);
    }

    @Transactional
    public CourseSpecialisationResponse createSpecialisation(
            CourseSpecialisationRequest request) {

        String name = request.name().trim();

        if (specialisationRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException(
                    "Course specialisation already exists: " + name
            );
        }

        CourseSpecialisation specialisation =
                new CourseSpecialisation();

        specialisation.setName(name);
        specialisation.setDescription(request.description());

        CourseSpecialisation saved =
                specialisationRepository.save(specialisation);

        return mapToResponse(saved);
    }

    @Transactional
    public CourseSpecialisationResponse updateSpecialisation(
            Long id,
            CourseSpecialisationRequest request) {

        CourseSpecialisation specialisation =
                findSpecialisation(id);

        String name = request.name().trim();

        if (specialisationRepository
                .existsByNameIgnoreCaseAndSpecialisationIdNot(name, id)) {

            throw new IllegalArgumentException(
                    "Another course specialisation already uses this name: "
                            + name
            );
        }

        specialisation.setName(name);
        specialisation.setDescription(request.description());

        CourseSpecialisation updated =
                specialisationRepository.saveAndFlush(specialisation);

        return mapToResponse(updated);
    }

    @Transactional
    public void deleteSpecialisation(Long id) {

        CourseSpecialisation specialisation =
                findSpecialisation(id);

        if (courseRepository.existsBySpecialisationId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete specialisation because courses are "
                            + "associated with it"
            );
        }

        specialisationRepository.delete(specialisation);
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getCoursesBySpecialisation(Long id) {

        // Verify that the specialisation exists.
        findSpecialisation(id);

        // Retrieve all associated courses.
        List<Course> courses =
                courseRepository
                        .findBySpecialisationIdOrderByCourseNameAsc(id);

        // Convert entities into response DTOs.
        return courses.stream()
                .map(course -> new CourseResponse(
                        course.getCourseId(),
                        course.getCourseCode(),
                        course.getCourseName(),
                        course.getCredits(),
                        course.getSpecialisationId(),
                        course.getCreatedAt(),
                        course.getUpdatedAt()
                ))
                .toList();
    }

    private CourseSpecialisation findSpecialisation(Long id) {

        return specialisationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course specialisation not found"
                ));
    }

    private CourseSpecialisationResponse mapToResponse(
            CourseSpecialisation specialisation) {

        return new CourseSpecialisationResponse(
                specialisation.getSpecialisationId(),
                specialisation.getName(),
                specialisation.getDescription(),
                specialisation.getCreatedAt(),
                specialisation.getUpdatedAt()
        );
    }
}