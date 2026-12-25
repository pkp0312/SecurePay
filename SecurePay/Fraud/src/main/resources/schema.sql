CREATE TABLE IF NOT EXISTS fraud_assessments (
    assessment_id UUID PRIMARY KEY,

    payment_id UUID NOT NULL,

    account_id INT NOT NULL,

    risk_score DECIMAL(5,2) NOT NULL,

    decision VARCHAR(30) NOT NULL,

    reason VARCHAR(255),

    created_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS fraud_rule_result (
    id INT PRIMARY KEY,

    assessment_id UUID NOT NULL ,

    rule_code VARCHAR(20) NOT NULL,

    triggered VARCHAR(20) NOT NULL,

    score_contribution INT NOT NULL,

    description VARCHAR(255)
);