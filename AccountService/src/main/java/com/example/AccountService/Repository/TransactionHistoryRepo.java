package com.example.AccountService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AccountService.Model.TransactionHistory;

public interface TransactionHistoryRepo extends JpaRepository<TransactionHistory, Long> {
    List<TransactionHistory> findByAccountId(Long accountId);
}
