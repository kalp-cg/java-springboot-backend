package com.example.demo.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private long totalStudents;
    private long totalCourses;
    private long totalEnrollments;
    private long totalAttendanceRecords;
    private BigDecimal totalFeeCollected;

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getTotalEnrollments() {
        return totalEnrollments;
    }

    public void setTotalEnrollments(long totalEnrollments) {
        this.totalEnrollments = totalEnrollments;
    }

    public long getTotalAttendanceRecords() {
        return totalAttendanceRecords;
    }

    public void setTotalAttendanceRecords(long totalAttendanceRecords) {
        this.totalAttendanceRecords = totalAttendanceRecords;
    }

    public BigDecimal getTotalFeeCollected() {
        return totalFeeCollected;
    }

    public void setTotalFeeCollected(BigDecimal totalFeeCollected) {
        this.totalFeeCollected = totalFeeCollected;
    }
}
