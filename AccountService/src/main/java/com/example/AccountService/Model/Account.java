package com.example.AccountService.Model;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;


@Entity
@Table(name = "accounts")
@Data
// @Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    private String customerName;

    private String accountNumber;

    private BigDecimal balance;

    private String status;

    private LocalDateTime createdAt;

    @Version
    private Long version;
}