package com.securepay.payment.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.FORBIDDEN)
public class PaymentRejectedException extends RuntimeException{
    public PaymentRejectedException(String reason)
    {
        super(String.format("Payment is Rejected Becuase of : %s", reason));

    }

}
