package com.securepay.Fraud.riskEvaluator;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.entity.FraudAssessment;
import com.securepay.Fraud.entity.FraudRuleResult;


public interface FraudRule {

    public FraudRuleResult evaluate(FraudRequestDto reqDto,FraudAssessment assess);
}
