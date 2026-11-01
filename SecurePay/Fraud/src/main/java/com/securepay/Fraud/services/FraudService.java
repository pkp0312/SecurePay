package com.securepay.Fraud.services;


import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.dto.FraudResponseDto;

public interface FraudService {
    
    public FraudResponseDto assessmentScore(FraudRequestDto reqDto);

}
