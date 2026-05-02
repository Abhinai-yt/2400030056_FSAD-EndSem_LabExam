package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Add Payment (POST operation)
    public Payment addPayment(Payment payment) {
        if (payment.getPaymentId() == null) {
            throw new IllegalArgumentException("Payment ID must not be null");
        }
        return paymentRepository.save(payment);
    }

    // Get all Payments (GET operation)
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get Payment by ID (GET operation)
    public Optional<Payment> getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId);
    }

    // Get Payments by Status (GET operation)
    public List<Payment> getPaymentsByStatus(String status) {
        return paymentRepository.findByStatus(status);
    }

    // Get Payments by Name (GET operation)
    public List<Payment> getPaymentsByName(String name) {
        return paymentRepository.findByName(name);
    }

    // Update Payment
    public Payment updatePayment(Long paymentId, Payment paymentDetails) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + paymentId));

        payment.setName(paymentDetails.getName());
        payment.setDate(paymentDetails.getDate());
        payment.setStatus(paymentDetails.getStatus());
        payment.setAmount(paymentDetails.getAmount());
        payment.setPaymentMethod(paymentDetails.getPaymentMethod());
        payment.setDescription(paymentDetails.getDescription());

        return paymentRepository.save(payment);
    }

    // Delete Payment
    public void deletePayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + paymentId));
        paymentRepository.delete(payment);
    }
}
