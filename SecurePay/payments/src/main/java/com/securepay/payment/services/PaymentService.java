package com.securepay.payment.services;

import java.util.List;
import java.util.UUID;

import com.securepay.payment.dto.PaymentResponseDto;
import com.securepay.payment.dto.paymentRequestDto;

public interface PaymentService {
    
    public void create(paymentRequestDto requestDto);

    public PaymentResponseDto fetch(UUID paymentId);

    public List<PaymentResponseDto> fetchByAcc(Long accountNumber);
}
