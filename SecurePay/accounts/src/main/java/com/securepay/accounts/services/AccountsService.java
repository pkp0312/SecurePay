package com.securepay.accounts.services;

import java.util.List;

import com.securepay.accounts.dto.AccUpdDto;
import com.securepay.accounts.dto.CustomerDto;

public interface AccountsService {

    public void createAccount(CustomerDto customerDto);
    
    public CustomerDto fetchAccount(Long accountNumber);

    public CustomerDto updateAccount(Long accountNumber,AccUpdDto accUpdDto);

    public List<CustomerDto> fetchAll();


}
