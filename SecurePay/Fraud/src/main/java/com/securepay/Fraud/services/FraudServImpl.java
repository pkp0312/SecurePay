package com.securepay.Fraud.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.dto.FraudResponseDto;
import com.securepay.Fraud.entity.FraudAssessment;
import com.securepay.Fraud.entity.FraudRuleResult;
import com.securepay.Fraud.enums.Decision;
import com.securepay.Fraud.repository.FraudDetectionRepository;
import com.securepay.Fraud.riskEvaluator.FraudRule;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class FraudServImpl implements FraudService {

    private List<FraudRule> fraudRules;
    private FraudDetectionRepository fraudRepo;
    @Override
    public FraudResponseDto assessmentScore(FraudRequestDto reqDto) {


        FraudAssessment asses = new FraudAssessment();
        asses.setAccountNumber(reqDto.getAccountNumber());
        asses.setPaymentId(reqDto.getPaymentId());

        int riskScore = 0;
        List<FraudRuleResult> results = new ArrayList<>();
        for(FraudRule rule:fraudRules)
        {
            FraudRuleResult result = rule.evaluate(reqDto, asses);
            results.add(result);
            if(result.isTriggered())
                riskScore += result.getScoreContribution();
        }

        if(riskScore >= 70)
        {
            asses.setDecision(Decision.DECLINE);
            asses.setRiskScore(riskScore);
            asses.setReason("Risk Score is Higher than 70  ");
            asses.setCreatedAt(LocalDateTime.now());
        }
        else if(riskScore >=30)
        {
            asses.setDecision(Decision.REVIEW);
            asses.setRiskScore(riskScore);
            asses.setReason("Risk Score is Higher than 30");
            asses.setCreatedAt(LocalDateTime.now());
        }
        else
        {
            asses.setDecision(Decision.APPROVE);
            asses.setRiskScore(riskScore);
            asses.setReason("No High risks found");
            asses.setCreatedAt(LocalDateTime.now());
        }

        asses = fraudRepo.save(asses);
 
        FraudResponseDto response = new FraudResponseDto();
        response.setDecision(asses.getDecision());
        response.setPaymentId(asses.getPaymentId());
        response.setReason(asses.getReason());
        response.setRiskScore(asses.getRiskScore());
        return response;


    }

}
