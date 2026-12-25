package com.securepay.payment.services.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.securepay.payment.dto.CustomerDto;
import com.securepay.payment.dto.ResponseDto;

import jakarta.validation.Valid;

@FeignClient(name = "accounts",fallback = AccountsFallback.class)
public interface AccountsFeignClient {

    @GetMapping("api/v1/accounts/{accountNumber}")
    public ResponseEntity<CustomerDto> fetch(@PathVariable Long accountNumber);

     @PostMapping("api/v1/accounts")
    public ResponseEntity<ResponseDto> create(@Valid @RequestBody CustomerDto customerDto);

}
