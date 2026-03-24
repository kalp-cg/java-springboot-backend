package com.example.demo.service.impl;

import com.example.demo.dto.AttendanceRequest;
import com.example.demo.dto.AttendanceResponse;
import com.example.demo.entity.Attendance;
import com.example.demo.entity.Enrollment;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.AttendanceService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;

    public AttendanceServiceImpl(
        AttendanceRepository attendanceRepository,
        EnrollmentRepository enrollmentRepository,
        StudentRepository studentRepository
    ) {
        this.attendanceRepository = attendanceRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public AttendanceResponse create(AttendanceRequest request) {
        Enrollment enrollment = enrollmentRepository.findById(request.getEnrollmentId())
            .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + request.getEnrollmentId()));

        Attendance attendance = new Attendance();
        attendance.setEnrollment(enrollment);
        attendance.setSessionDate(request.getSessionDate());
        attendance.setStatus(request.getStatus());

        return EntityMapper.toResponse(attendanceRepository.save(attendance));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAll() {
        return attendanceRepository.findAll().stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getByEnrollment(Long enrollmentId) {
        if (!enrollmentRepository.existsById(enrollmentId)) {
            throw new ResourceNotFoundException("Enrollment not found with id: " + enrollmentId);
        }

        return attendanceRepository.findByEnrollmentId(enrollmentId).stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getByStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }

        return attendanceRepository.findByEnrollmentStudentId(studentId).stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    public void delete(Long id) {
        Attendance attendance = attendanceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Attendance not found with id: " + id));
        attendanceRepository.delete(attendance);
    }
}
