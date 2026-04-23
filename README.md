# LoanSense AI — Intelligent Loan Advisory Chatbot
An AI-powered loan advisory chatbot built with Java, Spring Boot,
and Google Gemini API for the BFSI domain.

## Tech Stack
- Java, Spring Boot, Spring AI
- Google Gemini API
- MySQL, RESTful APIs, Maven

## Features
- Context-aware loan Q&A powered by Gemini LLM
- Loan eligibility assessment endpoint
- Conversation history logging in MySQL
- Layered MVC architecture (Controller-Service-Repository)

## API Endpoints
- POST /api/loan/ask
- POST /api/loan/eligibility-check

## Setup
1. Add your Gemini API key in application.properties
2. Create MySQL database: loansense_db
3. Run: mvn spring-boot:run