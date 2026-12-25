package com.securepay.payment.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data 
public class paymentRequestDto {

    @NotNull 
    private Long accountNumber;

    @NotNull
    @DecimalMin(value = "1.00",message = "Amount Value Must be greater than or equal to 1")
    private BigDecimal amount;

    @NotNull 
    private String currency;

    @NotNull 
    private String merchantReference;

    private String description;

}
