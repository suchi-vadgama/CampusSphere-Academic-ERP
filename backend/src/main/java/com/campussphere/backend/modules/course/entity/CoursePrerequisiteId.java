
package com.campussphere.backend.modules.course.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CoursePrerequisiteId implements Serializable {

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "prerequisite_course_id")
    private Long prerequisiteCourseId;

    public CoursePrerequisiteId() {
    }

    public CoursePrerequisiteId(
            Long courseId,
            Long prerequisiteCourseId) {
        this.courseId = courseId;
        this.prerequisiteCourseId = prerequisiteCourseId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public Long getPrerequisiteCourseId() {
        return prerequisiteCourseId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;

        if (!(object instanceof CoursePrerequisiteId that)) {
            return false;
        }

        return Objects.equals(courseId, that.courseId)
                && Objects.equals(
                        prerequisiteCourseId,
                        that.prerequisiteCourseId
                );
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId, prerequisiteCourseId);
    }
}
