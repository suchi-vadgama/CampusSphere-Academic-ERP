package com.campussphere.backend.modules.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_domain")
public class StudentDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "domain_id")
    private Long domainId;

    @Column(name = "domain_name", nullable = false)
    private String domainName;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "qualification")
    private String qualification;

    public Long getDomainId() {
        return domainId;
    }

    public String getDomainName() {
        return domainName;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getQualification() {
        return qualification;
    }

    public void setDomainName(String domainName) {
        this.domainName = domainName;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}