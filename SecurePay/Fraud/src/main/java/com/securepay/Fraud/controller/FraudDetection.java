package com.securepay.Fraud.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.securepay.Fraud.dto.FraudRequestDto;
import com.securepay.Fraud.dto.FraudResponseDto;
import com.securepay.Fraud.services.FraudService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor 
@RequestMapping(path="api/v1",produces = MediaType.APPLICATION_JSON_VALUE)
public class FraudDetection {

    private final FraudService fraudServImpl;

    @PostMapping("/fraud/assessments")
    public ResponseEntity<FraudResponseDto> assessment(@RequestBody FraudRequestDto reqDto)
    {
        return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(fraudServImpl.assessmentScore(reqDto));
    }

}
