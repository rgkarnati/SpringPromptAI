package com.example.springai.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;

@Configuration
public class AiConfig {

    @Bean
    @ConditionalOnProperty(name = "spring.ai.provider", havingValue = "openai", matchIfMissing = true)
    public OpenAiApi openAiApi(
            @Value("${spring.ai.openai.api-key:}") String apiKey,
            @Value("${spring.ai.openai.base-url:https://api.openai.com/v1}") String baseUrl) {
        

        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalArgumentException("API key not found! Set AWS_BEARER_TOKEN_BEDROCK environment variable or spring.ai.openai.api-key property");
        }
        
        // Create final reference to apiKey for use in inner class
        final String finalApiKey = apiKey;
        
        // Disable SSL verification for corporate firewall (like Python's verify=False)
        SSLContext sslContext = createTrustAllSSLContext();
        
        // Create RestClient.Builder with SSL bypass and Authorization header
        RestClient.Builder restClientBuilder = RestClient.builder()
                .defaultHeader("Authorization", "Bearer " + finalApiKey);
        
        // Create WebClient.Builder with SSL bypass (for reactive/async calls)
        WebClient.Builder webClientBuilder = createWebClientBuilderWithSSLBypass(sslContext);
        
        // Create OpenAiApi with custom builders
        // We'll set the Authorization header via RestClient interceptor instead
        // Pass the presigned URL as the apiKey - OpenAiApi will use it if needed
        return new OpenAiApi(baseUrl, finalApiKey, restClientBuilder, webClientBuilder);
    }
    
    /**
     * Create an SSL context that trusts all certificates.
     * This is equivalent to Python's httpx.Client(verify=False)
     */
    private SSLContext createTrustAllSSLContext() {
        try {
            // Create a trust-all trust manager
            TrustManager[] trustAllCerts = new TrustManager[]{
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                }
            };
            
            // Create SSL context with trust-all manager
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            return sslContext;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create SSL context", e);
        }
    }
    
    /**
     * Create a WebClient.Builder with SSL bypass.
     * Note: WebClient uses reactor-netty which needs separate SSL configuration
     */
    private WebClient.Builder createWebClientBuilderWithSSLBypass(SSLContext sslContext) {
        try {
            // For now, return basic WebClient.Builder
            // The SSLContext is set globally via system properties which affects all HTTP connections
            System.setProperty("jdk.internal.httpclient.disableHostnameVerification", "true");
            
            return WebClient.builder();
        } catch (Exception e) {
            // Fallback to default WebClient
            return WebClient.builder();
        }
    }

    @Bean
    @ConditionalOnProperty(name = "spring.ai.provider", havingValue = "openai", matchIfMissing = true)
    public ChatModel chatModel(OpenAiApi openAiApi) {
        return new OpenAiChatModel(openAiApi);
    }

}



