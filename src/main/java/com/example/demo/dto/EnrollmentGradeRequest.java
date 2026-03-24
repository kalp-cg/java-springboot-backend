package com.example.demo.dto;

import com.example.demo.entity.Grade;
import jakarta.validation.constraints.NotNull;

public class EnrollmentGradeRequest {

    @NotNull
    private Grade grade;

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}
