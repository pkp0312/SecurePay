package com.securepay.accounts.dto;

import java.math.BigDecimal;

import com.securepay.accounts.enums.AccountStatus;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
// import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountsDto {
   
    // @NotEmpty(message = "Account Number should be valid and not Empty")
    // @Pattern(regexp = "(^$|[0-9]{10})" , message = "Account number must be of size 10")
    private Long accountNumber;

    // @NotEmpty(message = "Account Type should not be Empty")
    private String accountType;

    @NotNull
    private BigDecimal balance;
    
    @NotEmpty(message = "Branch Address should not be Empty")
    private String branchAddress;

    private AccountStatus status;
}