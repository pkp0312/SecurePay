package com.securepay.payment.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data 
public class paymentRequestDto {

    @NotNull 
    private Long accountNumber;

    @NotNull 
    private BigDecimal amount;

    @NotNull 
    private String currency;

    @NotNull 
    private String merchantReference;

    private String description;

}
