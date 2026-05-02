package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Custom query methods
    List<Payment> findByStatus(String status);

    List<Payment> findByName(String name);
}
