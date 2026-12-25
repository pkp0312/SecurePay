package com.securepay.payment.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

// import com.securepay.payment.constants.PaymentsConstants;
import com.securepay.payment.dto.PaymentResponseDto;
// import com.securepay.payment.dto.ResponseDto;
import com.securepay.payment.dto.paymentRequestDto;
import com.securepay.payment.services.PaymentService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Controller 
@RequestMapping(path = "/api/v1",produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor 
public class PaymentController {

    private final PaymentService serviceImpl;
    
    @PostMapping("/payments")
    public ResponseEntity<PaymentResponseDto> create(@RequestHeader("idempotency-key") String idempKey,@Valid @RequestBody paymentRequestDto reqDto)
    {
        PaymentResponseDto response = serviceImpl.create(reqDto,idempKey);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(response);
    }

    @GetMapping("/payments/{paymentId}")
    public ResponseEntity<PaymentResponseDto> fetch(@PathVariable UUID paymentId)
    {
        PaymentResponseDto response = serviceImpl.fetch(paymentId);
        return ResponseEntity.status(HttpStatus.OK)
                             .body(response);
    }

    @GetMapping("/payments/account/{accountNumber}")
    public ResponseEntity<List<PaymentResponseDto>> fetchByAcc(@PathVariable Long accountNumber)
    {
        List<PaymentResponseDto> list=serviceImpl.fetchByAcc(accountNumber);
        return ResponseEntity.status(HttpStatus.OK)
                             .body(list);
    }   

}
