package com.example.studentservice.service;

import com.example.studentservice.dto.StudentPatchRequest;
import com.example.studentservice.dto.StudentRequest;
import com.example.studentservice.dto.StudentResponse;
import java.util.List;

public interface StudentService {
    List<StudentResponse> getAllStudents();
    StudentResponse getStudentById(Long id);
    StudentResponse createStudent(StudentRequest request);
    StudentResponse replaceStudent(Long id, StudentRequest request);
    StudentResponse patchStudent(Long id, StudentPatchRequest request);
    void deleteStudent(Long id);
}
