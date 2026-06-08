package com.example.TransactionService.DTO;
import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferRequest {

    private Long sourceAccountId;

    private Long destinationAccountId;

    private BigDecimal amount;
}