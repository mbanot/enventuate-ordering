package com.enventuate.payment.api;

import com.enventuate.payment.domain.Payment;
import com.enventuate.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentRepository paymentRepository;

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {
        payment.setStatus("PENDING");
        return paymentRepository.save(payment);
    }

    @GetMapping("/{orderId}")
    public Optional<Payment> getByOrderId(@PathVariable Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    @GetMapping
    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }
} 