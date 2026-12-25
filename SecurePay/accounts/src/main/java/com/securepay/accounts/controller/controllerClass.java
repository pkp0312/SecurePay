package com.securepay.accounts.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
// import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.securepay.accounts.constants.AccountsConstants;
import com.securepay.accounts.dto.AccUpdDto;
// import com.securepay.accounts.dto.AccountsDto;  
import com.securepay.accounts.dto.CustomerDto;
import com.securepay.accounts.dto.ResponseDto;
// import com.securepay.accounts.enums.AccountStatus;
import com.securepay.accounts.services.AccountsService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController 
@AllArgsConstructor 
@RequestMapping(path="/api/v1",produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated 
public class controllerClass {

    private final AccountsService accountServImpl;



    @PostMapping("/accounts")
    public ResponseEntity<ResponseDto> create(@Valid @RequestBody CustomerDto customerDto)
    {
       accountServImpl.createAccount(customerDto); 
       return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
    }

    @GetMapping("/accounts/{accountNumber}")
    public ResponseEntity<CustomerDto> fetch(@PathVariable Long accountNumber)
    {
        CustomerDto customerDto=accountServImpl.fetchAccount(accountNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerDto);
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<CustomerDto>> filter(@RequestParam(required = false,defaultValue = "1") int page,
                                              @RequestParam(required = false, defaultValue = "5")int size)
                                            //   @RequestParam AccountStatus status,@RequestParam(required = false) String email)
    {
        List<CustomerDto> customerDto = accountServImpl.fetchAll();
        return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(customerDto);
    }

    @PatchMapping("/accounts/{accountNumber}")
    public ResponseEntity<CustomerDto> update(@PathVariable Long accountNumber,@RequestBody AccUpdDto accUpdDto)
    {
        CustomerDto customerDto = accountServImpl.updateAccount(accountNumber, accUpdDto);
        return ResponseEntity   
                .status(HttpStatus.OK)
                .body(customerDto);
    }

}

