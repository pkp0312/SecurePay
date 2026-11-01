CREATE TABLE IF NOT EXISTS fraud_assessments (
    assessment_id UUID PRIMARY KEY,

    payment_id UUID NOT NULL,

    account_id INT NOT NULL,

    risk_score DECIMAL(5,2) NOT NULL,

    decision VARCHAR(30) NOT NULL,

    reason VARCHAR(255),

    created_at TIMESTAMP NOT NULL
);