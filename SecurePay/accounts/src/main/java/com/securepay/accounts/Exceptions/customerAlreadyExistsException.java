package com.securepay.accounts.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class customerAlreadyExistsException extends RuntimeException{
    public customerAlreadyExistsException(String message)
    {
        super(message);
    }
}
