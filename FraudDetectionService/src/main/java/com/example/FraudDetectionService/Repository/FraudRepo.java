package com.example.FraudDetectionService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.FraudDetectionService.Model.FraudEntity;

public interface FraudRepo extends JpaRepository<FraudEntity, Long> {
    
}
