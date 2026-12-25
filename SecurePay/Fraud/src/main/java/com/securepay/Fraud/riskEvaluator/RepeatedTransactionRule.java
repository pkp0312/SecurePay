package com.securepay.Fraud.riskEvaluator;

import java.time.LocalDateTime;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.entity.FraudAssessment;
import com.securepay.Fraud.entity.FraudRuleResult;
import com.securepay.Fraud.repository.FraudDetectionRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class RepeatedTransactionRule implements FraudRule {

    private final FraudDetectionRepository fraudRepo;
    @Override
    public FraudRuleResult evaluate(FraudRequestDto reqDto, FraudAssessment assess) {
        FraudRuleResult res = new FraudRuleResult();
        res.setAssessmentId(assess.getAssessmentId());
        res.setDescription("Too many Transactions with Excessive Amount");
        res.setRuleCode("TRANREP");
        res.setScoreContribution(40);


        // BigDecimal amt = reqDto.getAmount();
        long accNum = reqDto.getAccountNumber();
        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(2);
        long count = fraudRepo.countByAccountNumberAndCreatedAtAfter(accNum,cutoff);
        if(count > 3)
        {
            res.setTriggered(true);
        }
        else
        {
            res.setTriggered(false);
        }

        return res;

                
        
    }

}
