package com.securepay.payment.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.securepay.payment.dto.FraudRequestDto;
import com.securepay.payment.dto.PaymentResponseDto;
import com.securepay.payment.dto.paymentRequestDto;
import com.securepay.payment.entity.Payment;
import com.securepay.payment.enums.AccountStatus;
import com.securepay.payment.enums.Decision;
import com.securepay.payment.enums.PaymentStatus;
import com.securepay.payment.exceptions.PaymentRejectedException;
import com.securepay.payment.exceptions.ResourceNotFoundException;
import com.securepay.payment.mappers.PaymentMappers;
import com.securepay.payment.repository.PaymentRepository;
import com.securepay.payment.services.Client.AccountsFeignClient;
import com.securepay.payment.services.Client.FraudFeignClient;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class PaymentServImpl implements PaymentService {

    private final PaymentRepository payRepo;
    private final AccountsFeignClient accFeign;
    private final FraudFeignClient fraudFeign;


    @Override
    public void create(paymentRequestDto requestDto) {
        Payment payment=new Payment();
        payment = PaymentMappers.dtoToEntity(requestDto, payment);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setStatus(PaymentStatus.PENDING);
        AccountStatus status = accFeign.fetch(requestDto.getAccountNumber()).getBody().getAccountDto().getStatus();
        if(status != AccountStatus.ACTIVE)
            throw new PaymentRejectedException("Account provided is not Active");

        FraudRequestDto frReqDto = new FraudRequestDto();
        frReqDto.setAccountNumber(requestDto.getAccountNumber());
        frReqDto.setAmount(requestDto.getAmount());
        frReqDto.setCurrency(requestDto.getCurrency());
        frReqDto.setPaymentId(payment.getPaymentId());

        Decision dec=fraudFeign.assessment(frReqDto).getBody().getDecision();

        if(dec != Decision.APPROVE)
        {
            payment.setStatus(PaymentStatus.DECLINED);
            payRepo.save(payment);
            throw new PaymentRejectedException("The Payment Has High Fraud Probability,hence Rejected");
        }
        if(requestDto.getAmount().compareTo(new BigDecimal(0))<0)
        {
            payment.setStatus(PaymentStatus.DECLINED);
            payRepo.save(payment);   
            throw new PaymentRejectedException("Amount is Less than or Equals to Zero");
        }
        payment.setStatus(PaymentStatus.APPROVED);
        payRepo.save(payment);
    }
    @Override
    public PaymentResponseDto fetch(UUID paymentId) {
        Optional<Payment> optPayment=payRepo.findById(paymentId);
        if(optPayment == null)
            throw new ResourceNotFoundException("Payment", "Payment Id",paymentId.toString());
        Payment payment = optPayment.get();    
        return PaymentMappers.entityToResponse(payment,new PaymentResponseDto());
    }
    @Override
    public List<PaymentResponseDto> fetchByAcc(Long accountNumber) {
        Optional<List<Payment>> list=payRepo.findByAccountNumber(accountNumber);
        List<Payment> payList=list.get();
        List<PaymentResponseDto> response=new ArrayList<PaymentResponseDto>();
        for(Payment pay:payList)
        {
            response.add(PaymentMappers.entityToResponse(pay,new PaymentResponseDto()));
        }

        return response;
        
    }

}
