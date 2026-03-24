package com.example.demo.service;

import com.example.demo.dto.AttendanceRequest;
import com.example.demo.dto.AttendanceResponse;
import java.util.List;

public interface AttendanceService {

    AttendanceResponse create(AttendanceRequest request);

    List<AttendanceResponse> getAll();

    List<AttendanceResponse> getByEnrollment(Long enrollmentId);

    List<AttendanceResponse> getByStudent(Long studentId);

    void delete(Long id);
}
