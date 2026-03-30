package com.example.payment.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final List<Payment> payments = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }

    public Payment savePayment(Payment payment) {
        if (payment.getId() == null) {
            payment.setId(String.valueOf(idGenerator.getAndIncrement()));
        }
        payments.add(payment);
        return payment;
    }
}