package com.securepay.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.securepay.payment.enums.PaymentStatus;

import lombok.Data;

@Data 
public class PaymentResponseDto {

    private UUID paymentId;
    private Long accountNumber;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private LocalDateTime createAt;
    private LocalDateTime completedAt; 
}
