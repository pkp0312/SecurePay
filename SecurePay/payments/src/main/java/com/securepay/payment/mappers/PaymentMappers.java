package com.securepay.payment.mappers;

import com.securepay.payment.dto.PaymentResponseDto;
import com.securepay.payment.dto.paymentRequestDto;
import com.securepay.payment.entity.Payment;

public class PaymentMappers {

    public static Payment dtoToEntity(paymentRequestDto reqDto,Payment ent)
    {
        ent.setAccountNumber(reqDto.getAccountNumber());
        ent.setAmount(reqDto.getAmount());
        ent.setCurrency(reqDto.getCurrency());
        ent.setMerchantReference(reqDto.getMerchantReference());
        ent.setDescription(reqDto.getDescription());

        return ent;
    }

    public static PaymentResponseDto entityToResponse(Payment payment,PaymentResponseDto responseDto)
    {
        responseDto.setAccountNumber(payment.getAccountNumber());
        responseDto.setPaymentId(payment.getPaymentId());
        responseDto.setAmount(payment.getAmount());
        responseDto.setCurrency(payment.getCurrency());
        responseDto.setStatus(payment.getStatus());
        responseDto.setCreateAt(payment.getCreatedAt());
        responseDto.setCompletedAt(payment.getCompletedAt());
        return responseDto;
    }
}
