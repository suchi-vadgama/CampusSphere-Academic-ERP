
package com.campussphere.backend.modules.course.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "course_offering")
public class CourseOffering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "offering_id")
    private Long offeringId;

    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @Column(name = "academic_year", nullable = false, length = 9)
    private String academicYear;

    @Column(name = "semester", nullable = false, length = 20)
    private String semester;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "schedule", columnDefinition = "TEXT")
    private String schedule;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getOfferingId() {
        return offeringId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public String getSemester() {
        return semester;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
}
