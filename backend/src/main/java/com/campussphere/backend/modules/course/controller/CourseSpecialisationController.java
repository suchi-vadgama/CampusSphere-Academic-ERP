package com.campussphere.backend.modules.course.controller;

import com.campussphere.backend.modules.course.dto.CourseResponse;
import com.campussphere.backend.modules.course.dto.CourseSpecialisationRequest;
import com.campussphere.backend.modules.course.dto.CourseSpecialisationResponse;
import com.campussphere.backend.modules.course.service.CourseSpecialisationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course-specialisations")
public class CourseSpecialisationController {

    private final CourseSpecialisationService specialisationService;

    public CourseSpecialisationController(
            CourseSpecialisationService specialisationService) {

        this.specialisationService = specialisationService;
    }

    @GetMapping
    public ResponseEntity<List<CourseSpecialisationResponse>>
    getAllSpecialisations() {

        return ResponseEntity.ok(
                specialisationService.getAllSpecialisations()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseSpecialisationResponse>
    getSpecialisationById(@PathVariable Long id) {

        return ResponseEntity.ok(
                specialisationService.getSpecialisationById(id)
        );
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<List<CourseResponse>> getCoursesBySpecialisation(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                specialisationService.getCoursesBySpecialisation(id)
        );
    }

    @PostMapping
    public ResponseEntity<CourseSpecialisationResponse>
    createSpecialisation(
            @Valid @RequestBody CourseSpecialisationRequest request) {

        CourseSpecialisationResponse response =
                specialisationService.createSpecialisation(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseSpecialisationResponse>
    updateSpecialisation(
            @PathVariable Long id,
            @Valid @RequestBody CourseSpecialisationRequest request) {

        return ResponseEntity.ok(
                specialisationService.updateSpecialisation(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialisation(
            @PathVariable Long id) {

        specialisationService.deleteSpecialisation(id);

        return ResponseEntity.noContent().build();
    }
}