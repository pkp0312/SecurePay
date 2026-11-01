package com.securepay.payment.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.Data;

@Data 
public class FraudRequestDto {

    private UUID paymentId;

    private Long accountNumber;

    private BigDecimal amount;

    private String currency;
}
