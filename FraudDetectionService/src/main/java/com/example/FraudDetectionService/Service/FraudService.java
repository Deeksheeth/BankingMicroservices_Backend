package com.example.FraudDetectionService.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.FraudDetectionService.DTO.FraudRequest;
import com.example.FraudDetectionService.DTO.FraudResponse;
import com.example.FraudDetectionService.Model.FraudEntity;
import com.example.FraudDetectionService.Repository.FraudRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FraudService {

    private final FraudRepo fraudAuditRepository;

    public FraudResponse validateTransaction(FraudRequest request) {

        int score;
        String status;

        if (request.getAmount().compareTo(BigDecimal.valueOf(50000)) > 0) {
            score = 90;
            status = "REJECTED";
        } 
        else if (request.getAmount().compareTo(BigDecimal.valueOf(10000)) > 0) {
            score = 50;
            status = "APPROVED";
        } else {
            score = 10;
            status = "APPROVED";
        }

        FraudEntity audit = new FraudEntity();

        audit.setSourceAccountId(request.getSourceAccountId());
        audit.setDestinationAccountId(request.getDestinationAccountId());
        audit.setAmount(request.getAmount());
        audit.setFraudScore(score);
        audit.setStatus(status);
        audit.setCheckedAt(LocalDateTime.now());
        fraudAuditRepository.save(audit);
        return new FraudResponse(score,status,"Fraud check completed");
    }
}