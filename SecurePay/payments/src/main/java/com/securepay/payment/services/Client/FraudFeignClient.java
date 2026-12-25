package com.securepay.payment.services.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.securepay.payment.dto.FraudRequestDto;
import com.securepay.payment.dto.FraudResponseDto;

@FeignClient(name = "frauds",fallback = FraudsFallback.class)
public interface FraudFeignClient {

    @PostMapping("api/v1/fraud/assessments")
    public ResponseEntity<FraudResponseDto> assessment(@RequestBody FraudRequestDto reqDto);
    
}
