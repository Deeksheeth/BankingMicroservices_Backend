package com.example.AccountService.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionHistoryResponse {

    private String transactionId;

    private String type;

    private BigDecimal amount;

    private LocalDateTime timestamp;
}
