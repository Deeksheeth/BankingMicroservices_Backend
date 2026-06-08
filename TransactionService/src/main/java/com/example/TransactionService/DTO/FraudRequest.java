package com.example.TransactionService.DTO;
import java.math.BigDecimal;

import lombok.Data;
@Data
public class FraudRequest {

    private Long sourceAccountId;

    private Long destinationAccountId;

    private BigDecimal amount;
}
