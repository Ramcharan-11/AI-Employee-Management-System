package com.practise.Sbapp02.ai;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class AIService {

    private final Client geminiClient;
    private final EmployeeAIService employeeAIService;
    private final ObjectMapper objectMapper;

    public AIService(
            Client geminiClient,
            EmployeeAIService employeeAIService,
            ObjectMapper objectMapper) {

        this.geminiClient = geminiClient;
        this.employeeAIService = employeeAIService;
        this.objectMapper = objectMapper;
    }

    public String askAI(String message) {

        String prompt = """
                You are an AI assistant for an Employee Management System.

                Analyze the user's question.

                If the user wants information about a specific employee
                using an employee ID, return:

                {
                  "intent": "GET_EMPLOYEE_BY_ID",
                  "employeeId": 1
                }

                Otherwise return:

                {
                  "intent": "GENERAL",
                  "employeeId": null
                }

                Rules:
                - Return ONLY valid JSON.
                - Do not add markdown.
                - Do not add explanations.
                - employeeId must be a number when available.

                User question:
                %s
                """.formatted(message);

        try {

            // Ask Gemini to understand the question
            GenerateContentResponse response =
                    geminiClient.models.generateContent(
                            "gemini-3.7-flash",
                            prompt,
                            null
                    );

            String json = response.text();

            System.out.println("Gemini Intent:");
            System.out.println(json);

            // Clean possible markdown code fences
            json = json
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            // Convert JSON → Java object
            AIIntent intent =
                    objectMapper.readValue(json, AIIntent.class);

            // If Gemini detected employee ID search
            if ("GET_EMPLOYEE_BY_ID".equals(intent.getIntent())
                    && intent.getEmployeeId() != null) {

                return employeeAIService.getEmployeeById(
                        intent.getEmployeeId()
                );
            }

            // Otherwise use normal Gemini chat
            return generateNormalResponse(message);

        } catch (Exception e) {

            e.printStackTrace();

            return "AI Error: " + e.getMessage();
        }
    }


    private String generateNormalResponse(String message) {

        GenerateContentResponse response =
                geminiClient.models.generateContent(
                        "gemini-3.7-flash",
                        message,
                        null
                );

        return response.text();
    }
}