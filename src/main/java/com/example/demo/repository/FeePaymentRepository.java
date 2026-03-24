package com.example.demo.repository;

import com.example.demo.entity.FeePayment;
import com.example.demo.entity.PaymentStatus;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {

    List<FeePayment> findByStudentId(Long studentId);

    @Query("select coalesce(sum(f.amount), 0) from FeePayment f where f.status = ?1")
    BigDecimal totalByStatus(PaymentStatus paymentStatus);
}
