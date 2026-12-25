package com.securepay.accounts.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.securepay.accounts.entity.Account;

@Repository 
public interface AccountRepository extends JpaRepository<Account,Long>{
    public Optional<Account> findByCustomerId(Long customerId);
}
