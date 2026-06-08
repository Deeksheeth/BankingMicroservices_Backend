package com.example.FraudDetectionService.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.FraudDetectionService.DTO.FraudRequest;
import com.example.FraudDetectionService.DTO.FraudResponse;
import com.example.FraudDetectionService.Service.FraudService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/fraud")
@RequiredArgsConstructor
public class FraudController {

    private final FraudService fraudService;

    @PostMapping("/validate")
    public ResponseEntity<FraudResponse> validateTransaction(@RequestBody FraudRequest request){
        return ResponseEntity.ok(fraudService.validateTransaction(request));
    }
}
