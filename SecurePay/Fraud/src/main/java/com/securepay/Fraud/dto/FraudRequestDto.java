package com.securepay.Fraud.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data 
public class FraudRequestDto {

    @NotNull
    private UUID paymentId;

    @NotNull
    private Long accountNumber;

    @NotNull
    private BigDecimal amount;

    @NotBlank
    private String currency;
}
