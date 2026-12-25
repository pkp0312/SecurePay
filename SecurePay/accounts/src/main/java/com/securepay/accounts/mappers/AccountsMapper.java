package com.securepay.accounts.mappers;

import com.securepay.accounts.dto.AccountsDto;
import com.securepay.accounts.entity.Account;

public class AccountsMapper {

    public static AccountsDto mapToAccountsDto(Account accounts,AccountsDto accountsDto)
    {
        accountsDto.setAccountNumber(accounts.getAccountNumber());
        accountsDto.setAccountType(accounts.getAccountType());
        accountsDto.setBranchAddress(accounts.getBranchAddress());
        accountsDto.setStatus(accounts.getStatus());
        accountsDto.setBalance(accounts.getBalance());

        return accountsDto;
    }

    public static Account mapToAccounts(AccountsDto accountsDto,Account accounts)
    {
        accounts.setAccountNumber(accountsDto.getAccountNumber());
        accounts.setAccountType(accountsDto.getAccountType());
        accounts.setBranchAddress(accountsDto.getBranchAddress());
        accounts.setBalance(accountsDto.getBalance());
        
        return accounts;
    }
}
