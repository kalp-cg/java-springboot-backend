package com.example.demo.service;

import com.example.demo.dto.FeePaymentRequest;
import com.example.demo.dto.FeePaymentResponse;
import java.util.List;

public interface FeePaymentService {

    FeePaymentResponse create(FeePaymentRequest request);

    List<FeePaymentResponse> getAll();

    List<FeePaymentResponse> getByStudent(Long studentId);

    void delete(Long id);
}
