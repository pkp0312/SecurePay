CREATE TABLE payments (
    payment_id UUID PRIMARY KEY,

    -- idempotency_key VARCHAR(100) NOT NULL UNIQUE,

    account_number int NOT NULL,

    -- payment_method_id int NOT NULL,

    amount DECIMAL(19,4) NOT NULL,

    currency VARCHAR(3) NOT NULL,

    status VARCHAR(30) NOT NULL,

    description VARCHAR(255),

    merchant_reference VARCHAR(100) NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    completed_at TIMESTAMP
);