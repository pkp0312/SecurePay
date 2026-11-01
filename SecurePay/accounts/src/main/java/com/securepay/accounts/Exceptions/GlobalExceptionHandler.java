package com.securepay.accounts.Exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.securepay.accounts.dto.ErrorResponseDto;


@ControllerAdvice
public class GlobalExceptionHandler{



    @ExceptionHandler(customerAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> customerAlreadyExists(customerAlreadyExistsException exc,WebRequest webRequest)
    {
        ErrorResponseDto error=new ErrorResponseDto(
            webRequest.getDescription(false), 
            HttpStatus.BAD_REQUEST,
            exc.getMessage(),
            LocalDateTime.now() 
        ); 

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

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
