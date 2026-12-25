package com.securepay.Fraud.repository;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.securepay.Fraud.entity.FraudAssessment;

@Repository 
public interface FraudDetectionRepository extends JpaRepository<FraudAssessment,UUID>{

    public long countByAccountNumberAndCreatedAtAfter(Long accountNumber,LocalDateTime cutoff);
}
