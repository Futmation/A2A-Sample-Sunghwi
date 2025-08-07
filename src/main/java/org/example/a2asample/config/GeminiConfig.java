package org.example.a2asample.config;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.ThinkingConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    @Value("${gemini-api-key}")
    private String geminiApiKey;

    @Bean
    public Client getClient() {
        return Client.builder().apiKey(geminiApiKey).build();
    }

    @Bean
    public GenerateContentConfig getGenerateContentConfig() {
        ThinkingConfig thinkingConfig = ThinkingConfig.builder()
                .thinkingBudget(0) // 0으로 넣으면 생각을 하지 않음.
                .build();
        return GenerateContentConfig.builder()
                .thinkingConfig(thinkingConfig)
                .build();
    }
}
