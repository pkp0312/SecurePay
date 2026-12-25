package com.securepay.payment.dto;

import java.math.BigDecimal;

import com.securepay.payment.enums.AccountStatus;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class AccountsDto {
   
    // @NotEmpty(message = "Account Number should be valid and not Empty")
    // @Pattern(regexp = "(^$|[0-9]{10})" , message = "Account number must be of size 10")
    private Long accountNumber;

    // @NotEmpty(message = "Account Type should not be Empty")
    private String accountType;

    private BigDecimal balance;

    @NotEmpty(message = "Branch Address should not be Empty")
    private String branchAddress;

    @NotEmpty(message = "Account Status should not be Empty")
    private AccountStatus status;
}