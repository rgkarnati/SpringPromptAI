package com.example.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
//import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor; suuport latest version only

import java.util.Map;

@Service
public class AiService {

    private final ChatClient chatClient;
    private final String model;

    public AiService(ChatModel chatModel,
                     @Value("${spring.ai.openai.model:openai.gpt-oss-120b}") String model) {
        this.chatClient = ChatClient.builder(chatModel)
                            /* 
                            .defaultSystem(s -> s.text("You are a helpful assistant")
                                .metadata("assistantType", "general")
                                .metadata("version", "1.0"))
                            .defaultUser(u -> u.text("Default user context")
                                .metadata("sessionId", "default-session")) 
                            */
                            .build();
        this.model = model;
    }

    public String chat(String message) {
        return chatClient.prompt()
                //.advisors(new SimpleLoggerAdvisor()) latest version only
                .user(message)
                .options(OpenAiChatOptions.builder()
                    .withModel(model)
                    .build())
                .call()
                .content();
    }

    /**
     * Chat with template parameters support
     * Example: prompt="Tell me about {topic}", params={"topic": "Spring Framework"}
     */
    public String chatWithTemplate(String prompt, Map<String, String> params) {
        return chatClient.prompt()
                .user(u -> {
                    u.text(prompt);
                    if (params != null) {
                        for (Map.Entry<String, String> entry : params.entrySet()) {
                            u.param(entry.getKey(), entry.getValue());
                        }
                    }
                })
                .options(OpenAiChatOptions.builder()
                    .withModel(model)
                    .build())
                .call()
                .content();
    }

    public String generateText(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .options(OpenAiChatOptions.builder()
                    .withModel(model)
                    .build())
                .call()
                .content();
    }

    /**
     * Generate text with template parameters support
     * Example: prompt="Tell me about {topic}", params={"topic": "Spring Framework"}
     */
    public String generateTextWithTemplate(String prompt, Map<String, String> params) {
        return chatClient.prompt()
                .user(u -> {
                    u.text(prompt);
                    if (params != null) {
                        for (Map.Entry<String, String> entry : params.entrySet()) {
                            u.param(entry.getKey(), entry.getValue());
                        }
                    }
                })
                .options(OpenAiChatOptions.builder()
                    .withModel(model)
                    .build())
                .call()
                .content();
    }

    /*
    // Debug logging method - commented out for now
    private void logOpenAiApiDebugInfo() {
        System.out.println("\n=== CHAT REQUEST DETAILS ===");
        System.out.println("Model being used: " + model);
        System.out.println("=== END REQUEST DETAILS ===\n");
    }
    */
}
