package com.securepay.accounts.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.securepay.accounts.Exceptions.ResourceNotFoundException;
import com.securepay.accounts.Exceptions.customerAlreadyExistsException;
import com.securepay.accounts.constants.AccountsConstants;
import com.securepay.accounts.dto.AccUpdDto;
import com.securepay.accounts.dto.CustomerDto;
import com.securepay.accounts.entity.Account;
import com.securepay.accounts.entity.Customer;
import com.securepay.accounts.enums.AccountStatus;
import com.securepay.accounts.mappers.CustomerMapper;
import com.securepay.accounts.repository.AccountRepository;
import com.securepay.accounts.repository.CustomerRepository;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class AccountsServImpl implements AccountsService {

    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Optional<Customer> optionalCustomer = customerRepo.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent())
            throw new customerAlreadyExistsException("Customer already Exists with given mobile Numer: "+customerDto.getMobileNumber());
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Anonymous");
        Customer savedCustomer = customerRepo.save(customer);
        Account account = createNewAccount(savedCustomer);
        accountRepo.save(account);
    }

    private Account createNewAccount(Customer customer)
    {
        Account account = new Account();
        account.setCustomerId(customer.getCustomerId());   
        
        long randomAccNum = 1000000000 + new Random().nextInt(999999999);
        account.setAccountNumber(randomAccNum);
        account.setAccountType(AccountsConstants.SAVINGS);
        account.setBranchAddress(AccountsConstants.ADDRESS);
        account.setCreatedAt(LocalDateTime.now());
        account.setStatus(AccountStatus.ACTIVE);
        account.setCreatedBy("Anonymous");
        
        return account;

    }

    @Override
    public CustomerDto fetchAccount(Long accountNumber) {
        Account account = accountRepo.findById(accountNumber).orElseThrow(
            ()->new ResourceNotFoundException("Account", "Account Number",accountNumber.toString())
        );
        Customer customer = customerRepo.findById(account.getCustomerId()).orElseThrow(
            ()->new ResourceNotFoundException("Customer","Customer Id",account.getCustomerId().toString())
        );
        CustomerDto customerDto =CustomerMapper.mapToCustomerDto(customer,new CustomerDto());

        return customerDto;
    }

    @Override
    public CustomerDto updateAccount(Long accountNumber,AccUpdDto accUpdDto) {
        
        Account account = accountRepo.findById(accountNumber).orElseThrow(
            ()->new ResourceNotFoundException("Account", "Account Number",accountNumber.toString())
        );
        Customer customer = customerRepo.findById(account.getCustomerId()).orElseThrow(
            ()->new ResourceNotFoundException("Customer","Customer Id",account.getCustomerId().toString())
        );

        if(accUpdDto.getMobileNumber() != null)
            customer.setMobileNumber(accUpdDto.getMobileNumber());
        if(accUpdDto.getName() != null)
            customer.setName(accUpdDto.getName());
        customerRepo.save(customer);
        return CustomerMapper.mapToCustomerDto(customer,new CustomerDto());

    }

    @Override
    public List<CustomerDto> fetchAll() {
        List<Customer> customers=customerRepo.findAll();
        List<CustomerDto> customerDto=new ArrayList<>();
        for(Customer customer: customers)
        {
            customerDto.add(CustomerMapper.mapToCustomerDto(customer,new CustomerDto()));
        }

        return customerDto;
    }

}
