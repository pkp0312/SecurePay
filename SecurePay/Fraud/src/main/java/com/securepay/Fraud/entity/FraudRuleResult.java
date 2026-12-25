package com.securepay.Fraud.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter@AllArgsConstructor
@NoArgsConstructor
public class FraudRuleResult {
    @Column(name="id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "assessment_id")
    private UUID assessmentId;

    @Column(name = "rule_code")
    private String ruleCode;

    @Column(name = "triggered")
    private boolean triggered;

    @Column(name = "score_contribution")
    private long scoreContribution;

    @Column(name = "description")
    private String description;
}
