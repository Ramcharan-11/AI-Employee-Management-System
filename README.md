# AI-Powered Employee Management System

## Overview
An AI-powered Employee Management System developed using Java Spring Boot, MySQL, and Google Gemini AI.

The application provides employee management functionality through REST APIs and integrates Generative AI to understand employee-related queries using natural language.

## Features
- Create employee records
- Retrieve all employees
- Search employees by ID and last name
- Update employee details
- Delete employee records
- AI-powered chatbot using Google Gemini
- Natural-language employee queries
- MySQL database integration

## Technology Stack
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Google Gemini API
- Maven
- REST APIs

## Project Architecture
- Controller: Handles HTTP requests
- Service: Implements business logic
- Repository: Communicates with MySQL
- Model: Defines employee entity
- AI: Handles Gemini integration and employee-related AI queries

## Configuration

Configure the following environment variables before starting the application:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `GEMINI_API_KEY`

Create a MySQL database named `springboot`.

## Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

Application URL:

`http://localhost:1145`

## API Features

| Method | Feature |
|---|---|
| POST | Create employee |
| GET | Get all employees |
| GET | Get employee by ID |
| GET | Search by last name |
| PUT | Update employee |
| DELETE | Delete employee |
| POST | AI chatbot |

Refer to the source code controllers for the exact endpoint paths and request formats.

## Learning Outcomes
- REST API development with Spring Boot
- Database integration using Spring Data JPA
- Implementing CRUD operations
- Integrating Google Gemini AI with Java
- Building AI-powered backend applications

## Author
Ramcharanteja


