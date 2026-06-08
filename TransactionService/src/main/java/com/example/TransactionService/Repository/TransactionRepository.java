package com.example.TransactionService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TransactionService.Model.BankTransaction;

public interface TransactionRepository extends JpaRepository<BankTransaction,Long>{
}