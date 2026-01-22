package com.streaming.streaming_platform.repository;

import com.streaming.streaming_platform.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {
    List<Payment> findByStatus(String status);
    List<Payment> findByUserId(Long userId);
}
