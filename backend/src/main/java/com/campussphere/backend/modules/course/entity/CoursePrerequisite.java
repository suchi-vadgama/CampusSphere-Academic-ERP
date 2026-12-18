
package com.campussphere.backend.modules.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_prerequisite")
public class CoursePrerequisite {

    @EmbeddedId
    private CoursePrerequisiteId id;

    public CoursePrerequisite() {
    }

    public CoursePrerequisite(
            Long courseId,
            Long prerequisiteCourseId) {

        this.id = new CoursePrerequisiteId(
                courseId,
                prerequisiteCourseId
        );
    }

    public CoursePrerequisiteId getId() {
        return id;
    }
}
