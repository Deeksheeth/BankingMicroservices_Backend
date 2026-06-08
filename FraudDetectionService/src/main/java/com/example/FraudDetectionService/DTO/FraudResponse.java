package com.example.FraudDetectionService.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FraudResponse {

    private Integer fraudScore;

    private String status;

    private String message;
}