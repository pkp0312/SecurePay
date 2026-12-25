package com.securepay.accounts.entity;

import java.math.BigDecimal;

import com.securepay.accounts.enums.AccountStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity 
@AllArgsConstructor @NoArgsConstructor 
@Getter @Setter @ToString 
public class Account extends BaseEntity{

    @Column(name="customer_id")
    private Long customerId;

    @Id
    @Column(name="account_number")
    private Long accountNumber;

    @Column(name="account_type")
    private String accountType;

    @Column(name="balance")
    private BigDecimal balance;

    @Column(name="branch_address")
    private String branchAddress;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private AccountStatus status;
    // @Column(name="communication_sw")
    // private boolean communicationSw;

}
