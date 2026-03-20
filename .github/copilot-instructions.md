# Spring Boot Spring AI Project

This is a Spring Boot application integrated with Spring AI for AI/ML capabilities using Gradle as the build system.

## Project Setup

The project has been scaffolded with:
- Spring Boot 3.3.0
- Spring AI with OpenAI integration
- Gradle build system
- Java 17 source compatibility
- REST API endpoints for AI interaction

## Getting Started

1. **Set up API Key**: Add your OpenAI API key to `src/main/resources/application.properties`
2. **Build**: Run `gradle clean build`
3. **Run**: Execute `gradle bootRun`
4. **Test**: Access `http://localhost:8080/api/ai/health`

## Key Files

- `build.gradle` - Gradle build configuration with Spring Boot and Spring AI dependencies
- `src/main/java/com/example/springai/SpringAiApplication.java` - Main application class
- `src/main/java/com/example/springai/controller/AiController.java` - REST API endpoints
- `src/main/java/com/example/springai/service/AiService.java` - AI service logic
- `src/main/resources/application.properties` - Configuration settings
