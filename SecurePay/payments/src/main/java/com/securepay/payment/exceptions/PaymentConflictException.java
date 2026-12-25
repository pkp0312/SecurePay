package com.securepay.payment.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class PaymentConflictException extends RuntimeException{
    public PaymentConflictException(String reason)
    {
        super(String.format("Payment is Rejected Becuase of : %s", reason));

    }

}
