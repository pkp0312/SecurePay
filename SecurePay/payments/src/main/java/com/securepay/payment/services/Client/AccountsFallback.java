package com.securepay.payment.services.Client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.securepay.payment.dto.CustomerDto;
import com.securepay.payment.dto.ResponseDto;
import com.securepay.payment.exceptions.PaymentRejectedException;

import jakarta.validation.Valid;

@Component
public class AccountsFallback implements AccountsFeignClient{

    @Override
    public ResponseEntity<CustomerDto> fetch(Long accountNumber) {
            throw new PaymentRejectedException("Error occured in Accounts Feign Client Call");
    }

    @Override
    public ResponseEntity<ResponseDto> create(@Valid CustomerDto customerDto) {
        throw new PaymentRejectedException("Error occured in Accounts Feign Client Call");
    }

}