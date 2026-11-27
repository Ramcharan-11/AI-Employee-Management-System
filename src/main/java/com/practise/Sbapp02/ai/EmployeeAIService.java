package com.practise.Sbapp02.ai;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.practise.Sbapp02.model.Employee;
import com.practise.Sbapp02.repository.EmployeeRepository;

@Service
public class EmployeeAIService {

    private final Client geminiClient;
    private final EmployeeRepository employeeRepository;

    public EmployeeAIService(
            Client geminiClient,
            EmployeeRepository employeeRepository) {

        this.geminiClient = geminiClient;
        this.employeeRepository = employeeRepository;
    }

    public String getEmployeeById(Integer id) {

        // Get employee from MySQL
        Employee employee =
                employeeRepository.findById(id).orElse(null);

        // Employee not found
        if (employee == null) {
            return "Employee with ID " + id + " was not found.";
        }

        // Give employee information to Gemini
        String prompt = """
                You are an AI assistant for an Employee Management System.

                The following employee was retrieved from the database:

                Employee ID: %d
                First Name: %s
                Last Name: %s
                Age: %d
                Salary: %.2f
                City: %s
                State: %s

                Provide a clear and friendly response about this employee.

                Do not invent any information.
                """.formatted(
                    employee.getId(),
                    employee.getFname(),
                    employee.getLname(),
                    employee.getAge(),
                    employee.getSalary(),
                    employee.getCity(),
                    employee.getState()
                );

        // Send employee data to Gemini
        GenerateContentResponse response =
                geminiClient.models.generateContent(
                        "gemini-3.7-flash",
                        prompt,
                        null
                );

        return response.text();
    }
}