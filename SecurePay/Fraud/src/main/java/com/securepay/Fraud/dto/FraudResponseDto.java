package com.securepay.Fraud.dto;

import java.util.UUID;

import com.securepay.Fraud.enums.Decision;

import lombok.Data;

@Data 
public class FraudResponseDto {

    private UUID assessmentId;
    
    private UUID paymentId;

    private int riskScore;

    private Decision decision;

    private String reason;

}
