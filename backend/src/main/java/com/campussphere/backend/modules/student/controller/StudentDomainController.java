
package com.campussphere.backend.modules.student.controller;

import com.campussphere.backend.modules.student.entity.StudentDomain;
import com.campussphere.backend.modules.student.repository.StudentDomainRepository;
import com.campussphere.backend.modules.student.dto.StudentDomainRequest;
import com.campussphere.backend.modules.student.repository.StudentRepository;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/student-domains")
public class StudentDomainController {

    private final StudentDomainRepository studentDomainRepository;
    private final StudentRepository studentRepository;

    public StudentDomainController(
                StudentDomainRepository studentDomainRepository,
                StudentRepository studentRepository) {

        this.studentDomainRepository = studentDomainRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public ResponseEntity<List<StudentDomain>> getAllDomains() {

        List<StudentDomain> domains =
                studentDomainRepository.findAll();

        return ResponseEntity.ok(domains);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDomain> getDomainById(
            @PathVariable Long id) {

        return studentDomainRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StudentDomain> createDomain(
        @Valid @RequestBody StudentDomainRequest request) {

        if (studentDomainRepository.existsByDomainNameIgnoreCase(
                request.domainName().trim())) {

                throw new IllegalArgumentException(
                        "Student domain already exists: "
                                + request.domainName()
                );
        }

        StudentDomain domain = new StudentDomain();

        domain.setDomainName(request.domainName().trim());
        domain.setCapacity(request.capacity());
        domain.setQualification(request.qualification());

        StudentDomain savedDomain =
                studentDomainRepository.save(domain);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedDomain);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<StudentDomain> updateDomain(
        @PathVariable Long id,
        @Valid @RequestBody StudentDomainRequest request) {

        StudentDomain domain = studentDomainRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Student domain not found"
                        ));

        if (studentDomainRepository
                .existsByDomainNameIgnoreCaseAndDomainIdNot(
                        request.domainName().trim(), id)) {

                throw new IllegalArgumentException(
                        "Another student domain already uses this name: "
                                + request.domainName()
                );
        }

        domain.setDomainName(request.domainName().trim());
        domain.setCapacity(request.capacity());
        domain.setQualification(request.qualification());

        StudentDomain updatedDomain =
                studentDomainRepository.save(domain);

        return ResponseEntity.ok(updatedDomain);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDomain(@PathVariable Long id) {

        StudentDomain domain = studentDomainRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student domain not found"
                ));

        if (studentRepository.existsByDomainId(id)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Cannot delete domain because students are assigned to it"
                );
        }

        studentDomainRepository.delete(domain);

        return ResponseEntity.noContent().build();
    }
}
