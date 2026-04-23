package com.harshit.loansense.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.harshit.loansense.service.AIService;

@RestController
@RequestMapping("/api/loan")
public class LoanAdvisorController {

    private final AIService aiService;

    // Constructor Injection (better than @Autowired)
    public LoanAdvisorController(AIService aiService) {
        this.aiService = aiService;
    }

    // Endpoint 1: Ask loan-related question
    @PostMapping("/ask")
    public ResponseEntity<String> askLoanAdvisor(@RequestBody String question) {
        String response = aiService.getLoanAdvice(question);
        return ResponseEntity.ok(response);
    }

    // Endpoint 2: Check loan eligibility
    @PostMapping("/eligibility-check")
    public ResponseEntity<String> checkEligibility(@RequestBody String userDetails) {
        String prompt = "Check loan eligibility for: " + userDetails;
        return ResponseEntity.ok(aiService.getLoanAdvice(prompt));
    }
}