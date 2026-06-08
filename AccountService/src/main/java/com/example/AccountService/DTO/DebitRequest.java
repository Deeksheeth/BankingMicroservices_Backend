package com.example.AccountService.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DebitRequest {

    private Long accountId;

    private BigDecimal amount;

    private String transactionId;
}