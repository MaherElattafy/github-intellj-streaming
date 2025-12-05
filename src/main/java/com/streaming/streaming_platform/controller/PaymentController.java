package com.streaming.streaming_platform.controller;

import com.streaming.streaming_platform.model.Payment;
import com.streaming.streaming_platform.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    @PostMapping("/pay")
    public ResponseEntity<Payment> makePayment(@RequestBody Payment payment){
        Payment save= paymentService.createPayment(payment);
        return ResponseEntity.ok(save);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Payment>getPayment(@PathVariable Long id){
        Payment payment= paymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }
}
