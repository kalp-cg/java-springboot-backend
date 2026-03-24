package com.example.demo.service.impl;

import com.example.demo.dto.AttendanceResponse;
import com.example.demo.dto.CourseResponse;
import com.example.demo.dto.EnrollmentResponse;
import com.example.demo.dto.FeePaymentResponse;
import com.example.demo.dto.StudentResponse;
import com.example.demo.entity.Attendance;
import com.example.demo.entity.Course;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.FeePayment;
import com.example.demo.entity.Student;

public final class EntityMapper {

    private EntityMapper() {
    }

    public static StudentResponse toResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setRollNo(student.getRollNo());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setPhone(student.getPhone());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setDepartment(student.getDepartment());
        response.setSemester(student.getSemester());
        response.setStatus(student.getStatus());
        response.setCreatedAt(student.getCreatedAt());
        response.setUpdatedAt(student.getUpdatedAt());
        return response;
    }

    public static CourseResponse toResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setCode(course.getCode());
        response.setTitle(course.getTitle());
        response.setCredits(course.getCredits());
        response.setDepartment(course.getDepartment());
        response.setSemester(course.getSemester());
        return response;
    }

    public static EnrollmentResponse toResponse(Enrollment enrollment) {
        EnrollmentResponse response = new EnrollmentResponse();
        response.setId(enrollment.getId());
        response.setStudentId(enrollment.getStudent().getId());
        response.setStudentRollNo(enrollment.getStudent().getRollNo());
        response.setCourseId(enrollment.getCourse().getId());
        response.setCourseCode(enrollment.getCourse().getCode());
        response.setEnrolledOn(enrollment.getEnrolledOn());
        response.setGrade(enrollment.getGrade());
        return response;
    }

    public static AttendanceResponse toResponse(Attendance attendance) {
        AttendanceResponse response = new AttendanceResponse();
        response.setId(attendance.getId());
        response.setEnrollmentId(attendance.getEnrollment().getId());
        response.setStudentId(attendance.getEnrollment().getStudent().getId());
        response.setCourseId(attendance.getEnrollment().getCourse().getId());
        response.setSessionDate(attendance.getSessionDate());
        response.setStatus(attendance.getStatus());
        return response;
    }

    public static FeePaymentResponse toResponse(FeePayment feePayment) {
        FeePaymentResponse response = new FeePaymentResponse();
        response.setId(feePayment.getId());
        response.setStudentId(feePayment.getStudent().getId());
        response.setStudentRollNo(feePayment.getStudent().getRollNo());
        response.setAmount(feePayment.getAmount());
        response.setPaidOn(feePayment.getPaidOn());
        response.setMode(feePayment.getMode());
        response.setStatus(feePayment.getStatus());
        response.setReferenceNumber(feePayment.getReferenceNumber());
        return response;
    }
}
