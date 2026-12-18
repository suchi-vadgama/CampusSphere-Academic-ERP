
package com.campussphere.backend.modules.course.controller;

import com.campussphere.backend.modules.course.dto.CourseCreateRequest;
import com.campussphere.backend.modules.course.dto.CourseCreatedResponse;
import com.campussphere.backend.modules.course.service.CourseService;
import com.campussphere.backend.modules.course.dto.CourseResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {

        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @PostMapping
    public ResponseEntity<CourseCreatedResponse> createCourse(
            @Valid @RequestBody CourseCreateRequest request) {

        CourseCreatedResponse response =
                courseService.createCourse(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
