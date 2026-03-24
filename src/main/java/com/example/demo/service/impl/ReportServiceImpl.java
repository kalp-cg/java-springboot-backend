package com.example.demo.service.impl;

import com.example.demo.dto.DashboardResponse;
import com.example.demo.entity.PaymentStatus;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.FeePaymentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.ReportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AttendanceRepository attendanceRepository;
    private final FeePaymentRepository feePaymentRepository;

    public ReportServiceImpl(
        StudentRepository studentRepository,
        CourseRepository courseRepository,
        EnrollmentRepository enrollmentRepository,
        AttendanceRepository attendanceRepository,
        FeePaymentRepository feePaymentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.attendanceRepository = attendanceRepository;
        this.feePaymentRepository = feePaymentRepository;
    }

    @Override
    public DashboardResponse dashboard() {
        DashboardResponse response = new DashboardResponse();
        response.setTotalStudents(studentRepository.count());
        response.setTotalCourses(courseRepository.count());
        response.setTotalEnrollments(enrollmentRepository.count());
        response.setTotalAttendanceRecords(attendanceRepository.count());
        response.setTotalFeeCollected(feePaymentRepository.totalByStatus(PaymentStatus.SUCCESS));
        return response;
    }
}
