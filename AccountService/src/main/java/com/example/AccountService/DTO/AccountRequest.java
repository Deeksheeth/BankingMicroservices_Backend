package com.example.AccountService.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountRequest {

    @NotBlank
    private String customerName;
}