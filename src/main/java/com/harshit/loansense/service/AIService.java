package com.harshit.loansense.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatModel chatModel;

    public AIService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getLoanAdvice(String userQuestion) {

        String systemPrompt = """
            You are an expert Loan Advisor for a banking institution.
            You help customers with:
            - Home loan, personal loan, and car loan eligibility
            - Required documents for loan applications
            - Interest rate guidance and EMI calculations
            - Loan application process and timelines
            Answer only banking and loan-related questions.
            Be concise, accurate, and professional.
            """

        ;

        String fullPrompt = systemPrompt + "\nCustomer Question: " + userQuestion;

        return chatModel.call(fullPrompt);
    }
}