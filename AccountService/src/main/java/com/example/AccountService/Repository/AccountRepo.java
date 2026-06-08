package com.example.AccountService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AccountService.Model.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {
    
    Optional<Account> findByAccountNumber(String accountNumber);
}
