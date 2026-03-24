package com.example.demo.service;

import com.example.demo.dto.EnrollmentGradeRequest;
import com.example.demo.dto.EnrollmentRequest;
import com.example.demo.dto.EnrollmentResponse;
import java.util.List;

public interface EnrollmentService {

    EnrollmentResponse create(EnrollmentRequest request);

    List<EnrollmentResponse> getAll();

    EnrollmentResponse getById(Long id);

    EnrollmentResponse updateGrade(Long id, EnrollmentGradeRequest request);

    List<EnrollmentResponse> getByStudent(Long studentId);

    void delete(Long id);
}
