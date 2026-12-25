package com.securepay.payment.services.Client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.securepay.payment.dto.FraudRequestDto;
import com.securepay.payment.dto.FraudResponseDto;
import com.securepay.payment.exceptions.PaymentRejectedException;

@Component 
public class FraudsFallback implements FraudFeignClient {

    @Override
    public ResponseEntity<FraudResponseDto> assessment(FraudRequestDto reqDto) {
        throw new PaymentRejectedException("Error Occured in Fraud Feign Client");
    }

}
