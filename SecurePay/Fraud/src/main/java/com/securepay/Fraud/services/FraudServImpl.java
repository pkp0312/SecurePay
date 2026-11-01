package com.securepay.Fraud.services;

import org.springframework.stereotype.Service;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.dto.FraudResponseDto;
import com.securepay.Fraud.enums.Decision;
import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class FraudServImpl implements FraudService {

    @Override
    public FraudResponseDto assessmentScore(FraudRequestDto reqDto) {
        FraudResponseDto response = new FraudResponseDto();
        response.setDecision(Decision.APPROVE);
        response.setPaymentId(reqDto.getPaymentId());
        response.setReason("You can Go Ahead with the Transaction");
        response.setRiskScore(25);

        return response;
    }

}
