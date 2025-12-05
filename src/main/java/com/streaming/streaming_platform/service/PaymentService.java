package com.streaming.streaming_platform.service;

import com.streaming.streaming_platform.model.Payment;
import com.streaming.streaming_platform.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {
    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository){
        this.paymentRepository=paymentRepository;
    }
    public Payment createPayment(Payment payment){
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus("success");
        return paymentRepository.save(payment);
    }
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));

    }

}
