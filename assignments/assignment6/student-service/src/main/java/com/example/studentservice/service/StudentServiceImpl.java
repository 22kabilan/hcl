package com.example.studentservice.service;

import com.example.studentservice.dto.StudentPatchRequest;
import com.example.studentservice.dto.StudentRequest;
import com.example.studentservice.dto.StudentResponse;
import com.example.studentservice.entity.Student;
import com.example.studentservice.exception.DuplicateResourceException;
import com.example.studentservice.exception.ResourceNotFoundException;
import com.example.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        return toResponse(findStudent(id));
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email())) {
            throw new DuplicateResourceException("Student already exists with email: " + request.email());
        }
        Student student = new Student(
                request.firstName().trim(),
                request.lastName().trim(),
                request.email().trim().toLowerCase(),
                request.department().trim(),
                request.gpa(),
                request.enrollmentDate()
        );
        return toResponse(repository.save(student));
    }

    @Override
    public StudentResponse replaceStudent(Long id, StudentRequest request) {
        Student student = findStudent(id);
        if (repository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Email already in use by another student: " + request.email());
        }
        student.setFirstName(request.firstName().trim());
        student.setLastName(request.lastName().trim());
        student.setEmail(request.email().trim().toLowerCase());
        student.setDepartment(request.department().trim());
        student.setGpa(request.gpa());
        student.setEnrollmentDate(request.enrollmentDate());
        return toResponse(repository.save(student));
    }

    @Override
    public StudentResponse patchStudent(Long id, StudentPatchRequest request) {
        Student student = findStudent(id);

        if (request.firstName() != null && !request.firstName().isBlank()) {
            student.setFirstName(request.firstName().trim());
        }
        if (request.lastName() != null && !request.lastName().isBlank()) {
            student.setLastName(request.lastName().trim());
        }
        if (request.email() != null && !request.email().isBlank()) {
            if (repository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
                throw new DuplicateResourceException("Email already in use by another student: " + request.email());
            }
            student.setEmail(request.email().trim().toLowerCase());
        }
        if (request.department() != null && !request.department().isBlank()) {
            student.setDepartment(request.department().trim());
        }
        if (request.gpa() != null) {
            student.setGpa(request.gpa());
        }
        if (request.enrollmentDate() != null) {
            student.setEnrollmentDate(request.enrollmentDate());
        }
        return toResponse(repository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = findStudent(id);
        repository.delete(student);
    }

    private Student findStudent(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private StudentResponse toResponse(Student s) {
        return new StudentResponse(
                s.getId(),
                s.getFirstName(),
                s.getLastName(),
                s.getEmail(),
                s.getDepartment(),
                s.getGpa(),
                s.getEnrollmentDate()
        );
    }
}
