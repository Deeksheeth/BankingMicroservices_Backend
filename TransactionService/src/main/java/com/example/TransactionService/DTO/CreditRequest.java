package com.example.TransactionService.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CreditRequest {

    private Long accountId;

    private BigDecimal amount;

    private String transactionId;
}
