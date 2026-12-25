package com.securepay.payment.dto;

import java.util.UUID;

import com.securepay.payment.enums.Decision;

import lombok.Data;

@Data 
public class FraudResponseDto {

    private UUID assessmentId;

    private UUID paymentId;

    private int riskScore;

    private Decision decision;

    private String reason;

}
