package com.example.springai.controller;

import com.example.springai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/chat")
    public String chat(@RequestParam String message) {
        return aiService.chat(message);
    }

    @PostMapping("/chat-template")
    public String chatWithTemplate(@RequestBody ChatTemplateRequest request) {
        return aiService.chatWithTemplate(request.getPrompt(), request.getParams());
    }

    @PostMapping("/generate")
    public String generate(@RequestParam String prompt) {
        return aiService.generateText(prompt);
    }

    @PostMapping("/generate-template")
    public String generateWithTemplate(@RequestBody ChatTemplateRequest request) {
        return aiService.generateTextWithTemplate(request.getPrompt(), request.getParams());
    }

    @GetMapping("/health")
    public String health() {
        return "Spring AI Application is running!";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleException(Exception e) {
        e.printStackTrace();
        return Map.of("error", e.getMessage(), "type", e.getClass().getSimpleName());
    }
}
