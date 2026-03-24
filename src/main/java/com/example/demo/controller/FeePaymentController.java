package com.example.demo.controller;

import com.example.demo.dto.FeePaymentRequest;
import com.example.demo.dto.FeePaymentResponse;
import com.example.demo.service.FeePaymentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fees")
public class FeePaymentController {

    private final FeePaymentService feePaymentService;

    public FeePaymentController(FeePaymentService feePaymentService) {
        this.feePaymentService = feePaymentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FeePaymentResponse create(@Valid @RequestBody FeePaymentRequest request) {
        return feePaymentService.create(request);
    }

    @GetMapping
    public List<FeePaymentResponse> getAll(@RequestParam(required = false) Long studentId) {
        if (studentId != null) {
            return feePaymentService.getByStudent(studentId);
        }
        return feePaymentService.getAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        feePaymentService.delete(id);
    }
}
