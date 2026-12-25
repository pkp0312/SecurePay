package com.securepay.Fraud.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.securepay.Fraud.enums.Decision;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter @Setter @AllArgsConstructor 
@NoArgsConstructor 
public class FraudAssessment {

    @Id 
    @Column(name = "assessment_id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID assessmentId;
    
    @Column(name = "payment_id")
    private UUID paymentId;

    @Column(name = "account_number")
    private Long accountNumber;

    @Column(name = "risk_score")
    private int riskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "decision")
    private Decision decision;
    
    @Column(name = "reason")
    private String reason;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
