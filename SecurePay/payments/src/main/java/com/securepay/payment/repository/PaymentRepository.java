package com.securepay.payment.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.securepay.payment.entity.Payment;

@Repository 
public interface PaymentRepository extends JpaRepository<Payment,UUID> {
    
    public Optional<List<Payment>> findByAccountNumber(Long accountNumber);

    public Optional<Payment> findByIdempotencyKey(String idempotencyKey);
    
}
