
package com.campussphere.backend.modules.course.service;

import com.campussphere.backend.modules.course.dto.CourseCreateRequest;
import com.campussphere.backend.modules.course.dto.CourseCreatedResponse;
import com.campussphere.backend.modules.course.dto.CourseResponse;
import com.campussphere.backend.modules.course.entity.Course;
import com.campussphere.backend.modules.course.entity.CourseOffering;
import com.campussphere.backend.modules.course.entity.CoursePrerequisite;
import com.campussphere.backend.modules.course.entity.CourseSpecialisation;
import com.campussphere.backend.modules.course.dto.CourseUpdateRequest;

import com.campussphere.backend.modules.course.repository.CourseRepository;
import com.campussphere.backend.modules.course.repository.CourseOfferingRepository;
import com.campussphere.backend.modules.course.repository.CoursePrerequisiteRepository;
import com.campussphere.backend.modules.course.repository.CourseSpecialisationRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Comparator;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseOfferingRepository offeringRepository;
    private final CoursePrerequisiteRepository prerequisiteRepository;
    private final CourseSpecialisationRepository specialisationRepository;

    public CourseService(
            CourseRepository courseRepository,
            CourseOfferingRepository offeringRepository,
            CoursePrerequisiteRepository prerequisiteRepository,
            CourseSpecialisationRepository specialisationRepository) {

        this.courseRepository = courseRepository;
        this.offeringRepository = offeringRepository;
        this.prerequisiteRepository = prerequisiteRepository;
        this.specialisationRepository = specialisationRepository;
    }

    @Transactional
    public CourseCreatedResponse createCourse(CourseCreateRequest request) {

        // 1. Normalize input
        String courseCode = request.courseCode().trim().toUpperCase();
        String courseName = request.courseName().trim();

        String academicYear = request.academicYear().trim();
        String semester = request.semester().trim().toUpperCase();

        // 2. Validate academic year
        String[] years = academicYear.split("-");

        int startYear = Integer.parseInt(years[0]);
        int endYear = Integer.parseInt(years[1]);

        if (endYear != startYear + 1) {
            throw new IllegalArgumentException(
                    "Academic year must contain consecutive years, e.g. 2026-2027"
            );
        }

        // 3. Validate course code uniqueness
        if (courseRepository.existsByCourseCodeIgnoreCase(courseCode)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Course code already exists: " + courseCode
            );
        }

        // 4. Validate specialisation
        CourseSpecialisation specialisation =
                specialisationRepository.findById(request.specialisationId())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Course specialisation not found"
                        ));

        // 5. Validate prerequisite IDs
        List<Long> prerequisiteIds =
                request.prerequisiteCourseIds() == null
                        ? List.of()
                        : request.prerequisiteCourseIds();

        Set<Long> uniquePrerequisiteIds =
                new HashSet<>(prerequisiteIds);

        if (uniquePrerequisiteIds.size() != prerequisiteIds.size()) {
            throw new IllegalArgumentException(
                    "Duplicate prerequisite course IDs are not allowed"
            );
        }

        if (!prerequisiteIds.isEmpty()) {

            long existingCount =
                    courseRepository.findAllById(uniquePrerequisiteIds)
                            .size();

            if (existingCount != uniquePrerequisiteIds.size()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "One or more prerequisite courses do not exist"
                );
            }
        }

        // 6. Create permanent course
        Course course = new Course();

        course.setCourseCode(courseCode);
        course.setCourseName(courseName);
        course.setCredits(request.credits());
        course.setSpecialisationId(specialisation.getSpecialisationId());

        Course savedCourse =
                courseRepository.saveAndFlush(course);

        // 7. Create semester-specific offering
        CourseOffering offering = new CourseOffering();

        offering.setCourseId(savedCourse.getCourseId());
        offering.setAcademicYear(academicYear);
        offering.setSemester(semester);
        offering.setCapacity(request.capacity());
        offering.setSchedule(request.schedule());

        CourseOffering savedOffering =
                offeringRepository.saveAndFlush(offering);

        // 8. Save prerequisite relationships
        List<CoursePrerequisite> prerequisites = new ArrayList<>();

        for (Long prerequisiteId : prerequisiteIds) {
            prerequisites.add(
                    new CoursePrerequisite(
                            savedCourse.getCourseId(),
                            prerequisiteId
                    )
            );
        }

        if (!prerequisites.isEmpty()) {
            prerequisiteRepository.saveAll(prerequisites);
            prerequisiteRepository.flush();
        }

        // 9. Return response
        return new CourseCreatedResponse(
                savedCourse.getCourseId(),
                savedCourse.getCourseCode(),
                savedCourse.getCourseName(),
                savedCourse.getCredits(),
                savedCourse.getSpecialisationId(),

                savedOffering.getOfferingId(),
                academicYear,
                semester,
                request.capacity(),
                request.schedule(),

                new ArrayList<>(uniquePrerequisiteIds),

                savedCourse.getCreatedAt(),
                savedCourse.getUpdatedAt()
        );
    }

    @Transactional(readOnly = true)
        public List<CourseResponse> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Course::getCourseId))
                .map(this::mapToCourseResponse)
                .toList();
        }

        @Transactional(readOnly = true)
        public CourseResponse getCourseById(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found with ID: " + courseId
                ));

        return mapToCourseResponse(course);
        }

        private CourseResponse mapToCourseResponse(Course course) {

        return new CourseResponse(
                course.getCourseId(),
                course.getCourseCode(),
                course.getCourseName(),
                course.getCredits(),
                course.getSpecialisationId(),
                course.getCreatedAt(),
                course.getUpdatedAt()
        );
        }
}
