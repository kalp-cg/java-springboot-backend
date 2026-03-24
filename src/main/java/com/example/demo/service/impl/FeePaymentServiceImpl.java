package com.example.demo.service.impl;

import com.example.demo.dto.FeePaymentRequest;
import com.example.demo.dto.FeePaymentResponse;
import com.example.demo.entity.FeePayment;
import com.example.demo.entity.Student;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.FeePaymentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.FeePaymentService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FeePaymentServiceImpl implements FeePaymentService {

    private final FeePaymentRepository feePaymentRepository;
    private final StudentRepository studentRepository;

    public FeePaymentServiceImpl(FeePaymentRepository feePaymentRepository, StudentRepository studentRepository) {
        this.feePaymentRepository = feePaymentRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public FeePaymentResponse create(FeePaymentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.getStudentId()));

        FeePayment payment = new FeePayment();
        payment.setStudent(student);
        payment.setAmount(request.getAmount());
        payment.setPaidOn(request.getPaidOn());
        payment.setMode(request.getMode());
        payment.setStatus(request.getStatus());
        payment.setReferenceNumber(request.getReferenceNumber());

        return EntityMapper.toResponse(feePaymentRepository.save(payment));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeePaymentResponse> getAll() {
        return feePaymentRepository.findAll().stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FeePaymentResponse> getByStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with id: " + studentId);
        }

        return feePaymentRepository.findByStudentId(studentId).stream()
            .map(EntityMapper::toResponse)
            .toList();
    }

    @Override
    public void delete(Long id) {
        FeePayment payment = feePaymentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Fee payment not found with id: " + id));
        feePaymentRepository.delete(payment);
    }
}
