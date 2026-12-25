package com.securepay.payment.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.securepay.payment.dto.AccountsDto;
import com.securepay.payment.dto.CustomerDto;
import com.securepay.payment.dto.FraudRequestDto;
import com.securepay.payment.dto.PaymentResponseDto;
import com.securepay.payment.dto.paymentRequestDto;
import com.securepay.payment.entity.Payment;
import com.securepay.payment.enums.AccountStatus;
import com.securepay.payment.enums.Decision;
import com.securepay.payment.enums.PaymentStatus;
import com.securepay.payment.exceptions.PaymentConflictException;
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
    public PaymentResponseDto create(paymentRequestDto requestDto,String idempKey) {

        Optional<Payment> optPymt = payRepo.findByIdempotencyKey(idempKey);
        Payment payment;
        if(optPymt.isPresent())
        {
            payment = optPymt.get();
            if(payment.getAmount().compareTo(requestDto.getAmount()) != 0 || requestDto.getAccountNumber() != payment.getAccountNumber())
                throw new PaymentConflictException("The Payment is made with different Details");
            
        }
        else
        {

            payment=new Payment();
            payment = PaymentMappers.dtoToEntity(requestDto, payment);
            payment.setIdempotencyKey(idempKey);
            payment.setCreatedAt(LocalDateTime.now());
            payment.setStatus(PaymentStatus.PENDING);
            payRepo.save(payment);

            
            if(requestDto.getAmount().compareTo(new BigDecimal(0))<=0)
            {
                payment.setStatus(PaymentStatus.DECLINED);
                payRepo.save(payment);   
                throw new PaymentRejectedException("Amount is Less than or Equals to Zero");
            }
            CustomerDto cusDto = accFeign.fetch(requestDto.getAccountNumber()).getBody();
            AccountStatus status = cusDto.getAccountDto().getStatus();
            if(status != AccountStatus.ACTIVE)
            {
                payment.setStatus(PaymentStatus.DECLINED);
                payRepo.save(payment);
                throw new PaymentRejectedException("Account provided is not Active");
            }
            payment.setStatus(PaymentStatus.FRAUD_CHECK);
            FraudRequestDto frReqDto = new FraudRequestDto();
            frReqDto.setAccountNumber(requestDto.getAccountNumber());
            frReqDto.setAmount(requestDto.getAmount());
            frReqDto.setCurrency(requestDto.getCurrency());
            frReqDto.setPaymentId(payment.getPaymentId());

            payRepo.save(payment);
            Decision dec=fraudFeign.assessment(frReqDto).getBody().getDecision();

            if(dec != Decision.APPROVE)
            {
                payment.setStatus(PaymentStatus.DECLINED);
                payRepo.save(payment);
                throw new PaymentRejectedException("The Payment Has High Fraud Probability,hence Rejected");
            }
            payment.setStatus(PaymentStatus.APPROVED);
            payRepo.save(payment);
            
            AccountsDto accDto =cusDto.getAccountDto();
            
            payment.setStatus(PaymentStatus.PROCESSING);
            accDto.setBalance(accDto.getBalance().subtract(requestDto.getAmount()));
            cusDto.setAccountDto(accDto);
            accFeign.create(cusDto);
            
            payment.setStatus(PaymentStatus.COMPLETED);
            payRepo.save(payment);
        }

        return PaymentMappers.entityToResponse(payment, new PaymentResponseDto());

    }
    @Override
    public PaymentResponseDto fetch(UUID paymentId) {
        Optional<Payment> optPayment=payRepo.findById(paymentId);
        if(!optPayment.isPresent())
            throw new ResourceNotFoundException("Payment", "Payment Id",paymentId.toString());
        Payment payment = optPayment.get();    
        return PaymentMappers.entityToResponse(payment,new PaymentResponseDto());
    }
    @Override
    public List<PaymentResponseDto> fetchByAcc(Long accountNumber) {
        Optional<List<Payment>> list=payRepo.findByAccountNumber(accountNumber);
        if(!list.isPresent())
            throw new ResourceNotFoundException("Payment", "account number",accountNumber.toString());
        List<Payment> payList=list.get();
        List<PaymentResponseDto> response=new ArrayList<PaymentResponseDto>();
        for(Payment pay:payList)
        {
            response.add(PaymentMappers.entityToResponse(pay,new PaymentResponseDto()));
        }

        return response;
        
    }

}
