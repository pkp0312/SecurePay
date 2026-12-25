package com.securepay.Fraud.riskEvaluator;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.entity.FraudAssessment;
import com.securepay.Fraud.entity.FraudRuleResult;

@Component
public class HighAmountRule implements FraudRule{

    @Override
    public FraudRuleResult evaluate(FraudRequestDto reqDto,FraudAssessment asses) {
        FraudRuleResult res = new FraudRuleResult();
        BigDecimal amt = reqDto.getAmount();
        BigDecimal limit = new BigDecimal("50000");
        res.setAssessmentId(asses.getAssessmentId());
        if(amt.compareTo(limit)>0)
        {
            res.setDescription("Amount is Larger than the Transaction Limit");
            res.setRuleCode("HIGHAMT");
            res.setScoreContribution(40);
            res.setTriggered(true);
        }
        else
        {
             res.setDescription("Amount is Less than the Transaction Limit");
            res.setRuleCode("HIGHAMT");
            res.setScoreContribution(40);
            res.setTriggered(false);
        }
        return res;
        
    }

}
