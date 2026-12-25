package com.securepay.payment.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.securepay.payment.dto.ErrorResponseDto;

@ControllerAdvice
public class GlobalExceptionHandler{




    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> resourceNotFound(ResourceNotFoundException exc,WebRequest webRequest)
    {
        ErrorResponseDto error=new ErrorResponseDto(
            webRequest.getDescription(false), 
            HttpStatus.NOT_FOUND,
            exc.getMessage(),
            LocalDateTime.now() 
        ); 

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(PaymentRejectedException.class)
    public ResponseEntity<ErrorResponseDto> paymentRejected(PaymentRejectedException exc,WebRequest webRequest)
    {
        ErrorResponseDto error=new ErrorResponseDto(
            webRequest.getDescription(false), 
            HttpStatus.FORBIDDEN,
            exc.getMessage(),
            LocalDateTime.now() 
        ); 

        return new ResponseEntity<>(error,HttpStatus.FORBIDDEN);

    }

    @ExceptionHandler(PaymentConflictException.class)
    public ResponseEntity<ErrorResponseDto> paymentConflict(PaymentConflictException exc,WebRequest webRequest)
    {
        ErrorResponseDto error=new ErrorResponseDto(
            webRequest.getDescription(false), 
            HttpStatus.CONFLICT,
            exc.getMessage(),
            LocalDateTime.now() 
        ); 

        return new ResponseEntity<>(error,HttpStatus.CONFLICT);

    }
     @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> ValidationException(MethodArgumentNotValidException exc)
    {
        
        Map<String,String> errors = new HashMap<>();
        
        //Spring gives us this exception object → exc
//        Inside that object is a LOT of validation info.which fields failed
//                                                       what message failed
//                                                       how many errors occurred
//        Below we extract each field info and add them to the HashMap and will pass this hashMap to Response Entity,It will create a Json object.  
        exc.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage())); 
        
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
         
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> globalException(Exception exc,WebRequest webRequest)
    {
        ErrorResponseDto error=new ErrorResponseDto(
            webRequest.getDescription(false), 
            HttpStatus.INTERNAL_SERVER_ERROR,
            exc.getMessage(),
            LocalDateTime.now() 
        ); 

        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
