
package com.campussphere.backend.modules.student.service;

import com.campussphere.backend.modules.student.dto.StudentCreateRequest;
import com.campussphere.backend.modules.student.dto.StudentResponse;
import com.campussphere.backend.modules.student.entity.Student;
import com.campussphere.backend.modules.student.repository.StudentRepository;
import com.campussphere.backend.modules.student.dto.StudentUpdateRequest;
import com.campussphere.backend.modules.student.repository.StudentDomainRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final StudentDomainRepository studentDomainRepository;

    public StudentService(StudentRepository studentRepository, StudentDomainRepository studentDomainRepository) {
        this.studentRepository = studentRepository;
        this.studentDomainRepository = studentDomainRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Page<StudentResponse> getAllStudents(Pageable pageable) {

        return studentRepository.findAll(pageable)
                .map(student -> new StudentResponse(
                        student.getStudentId(),
                        student.getRollNumber(),
                        student.getName(),
                        student.getEmail(),
                        student.getContactNumber(),
                        student.getPhotographPath(),
                        student.getDomainId()
                ));
    }

    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.findById(studentId);
    }

    public Optional<Student> getStudentByRollNumber(String rollNumber) {
        return studentRepository.findByRollNumber(rollNumber);
    }

    public boolean studentExistsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    public boolean studentExistsByRollNumber(String rollNumber) {
        return studentRepository.existsByRollNumber(rollNumber);
    }

    public StudentResponse createStudent(StudentCreateRequest request) {
        validateDomain(request.domainId());

        if (studentRepository.existsByRollNumber(request.rollNumber())) {
            throw new IllegalArgumentException("Roll number already exists");
        }

        if (studentRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Student student = new Student();

        student.setRollNumber(request.rollNumber());
        student.setName(request.name());
        student.setEmail(request.email());
        student.setContactNumber(request.contactNumber());
        student.setPhotographPath(request.photographPath());
        student.setDomainId(request.domainId());

        Student savedStudent = studentRepository.save(student);

        return new StudentResponse(
                savedStudent.getStudentId(),
                savedStudent.getRollNumber(),
                savedStudent.getName(),
                savedStudent.getEmail(),
                savedStudent.getContactNumber(),
                savedStudent.getPhotographPath(),
                savedStudent.getDomainId()
        );
    }

    public StudentResponse updateStudent(
        Long studentId,
        StudentUpdateRequest request) {

        validateDomain(request.domainId());

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                    new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Student not found"));

        if (!student.getEmail().equals(request.email())
                && studentRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        student.setName(request.name());
        student.setEmail(request.email());
        student.setContactNumber(request.contactNumber());
        student.setPhotographPath(request.photographPath());
        student.setDomainId(request.domainId());

        Student updatedStudent = studentRepository.save(student);

        return new StudentResponse(
                updatedStudent.getStudentId(),
                updatedStudent.getRollNumber(),
                updatedStudent.getName(),
                updatedStudent.getEmail(),
                updatedStudent.getContactNumber(),
                updatedStudent.getPhotographPath(),
                updatedStudent.getDomainId()
        );
    }

    public void deleteStudent(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Student not found"
                        ));

        studentRepository.delete(student);
    }

    private void validateDomain(Long domainId) {

        if (!studentDomainRepository.existsById(domainId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid domainId: domain does not exist"
            );
        }
    }
}
