package com.example.springai.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatTemplateRequest {
    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("params")
    private Map<String, String> params = new HashMap<>();

    public ChatTemplateRequest() {
    }

    public ChatTemplateRequest(String prompt, Map<String, String> params) {
        this.prompt = prompt;
        this.params = params != null ? params : new HashMap<>();
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params != null ? params : new HashMap<>();
    }

    @Override
    public String toString() {
        return "ChatTemplateRequest{" +
                "prompt='" + prompt + '\'' +
                ", params=" + params +
                '}';
    }
}
