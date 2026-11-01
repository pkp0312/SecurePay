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
import org.springframework.web.bind.annotation.RequestMapping;

import com.securepay.payment.constants.PaymentsConstants;
import com.securepay.payment.dto.PaymentResponseDto;
import com.securepay.payment.dto.ResponseDto;
import com.securepay.payment.dto.paymentRequestDto;
import com.securepay.payment.services.PaymentService;

import lombok.AllArgsConstructor;

@Controller 
@RequestMapping(path = "/api/v1",produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor 
public class PaymentController {

    private final PaymentService serviceImpl;
    
    @PostMapping("/payments")
    public ResponseEntity<ResponseDto> create(paymentRequestDto reqDto)
    {
        serviceImpl.create(reqDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(new ResponseDto(PaymentsConstants.STATUS_201,PaymentsConstants.MESSAGE_201));
    }

    @GetMapping("/payments/{paymentId}")
    public ResponseEntity<PaymentResponseDto> fetch(@PathVariable UUID paymentId)
    {
        PaymentResponseDto response = serviceImpl.fetch(paymentId);
        return ResponseEntity.status(HttpStatus.OK)
                             .body(response);
    }

    @GetMapping("/payments/{accountNumer}")
    public ResponseEntity<List<PaymentResponseDto>> fetchByAcc(@PathVariable Long accountNumber)
    {
        List<PaymentResponseDto> list=serviceImpl.fetchByAcc(accountNumber);
        return ResponseEntity.status(HttpStatus.OK)
                             .body(list);
    }   

}
