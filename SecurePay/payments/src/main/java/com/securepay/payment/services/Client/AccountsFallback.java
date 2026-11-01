package com.securepay.payment.services.Client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.securepay.payment.dto.CustomerDto;

@Component
public class AccountsFallback implements AccountsFeignClient{

    @Override
    public ResponseEntity<CustomerDto> fetch(Long accountNumber) {
            return null;
    }

}