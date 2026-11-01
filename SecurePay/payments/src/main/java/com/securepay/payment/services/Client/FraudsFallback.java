package com.securepay.payment.services.Client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.securepay.payment.dto.FraudRequestDto;
import com.securepay.payment.dto.FraudResponseDto;

@Component 
public class FraudsFallback implements FraudFeignClient {

    @Override
    public ResponseEntity<FraudResponseDto> assessment(FraudRequestDto reqDto) {
        return null;
    }

}
