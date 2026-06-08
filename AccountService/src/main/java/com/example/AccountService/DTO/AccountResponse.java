package com.example.AccountService.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class AccountResponse {

    private Long accountId;

    private String customerName;

    private String accountNumber;

    private BigDecimal balance;
}