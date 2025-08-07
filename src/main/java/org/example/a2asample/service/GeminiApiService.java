package org.example.a2asample.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiApiService {
    private final Client client;
    private final GenerateContentConfig generateContentConfig;

    @Value("${gemini-model}")
    private String geminiModel;

    @Autowired
    public GeminiApiService(
            Client client,
            GenerateContentConfig generateContentConfig
    ) {
        this.client = client;
        this.generateContentConfig = generateContentConfig;
    }

    public String callGeminiApi(String content){
        GenerateContentResponse response = client.models.generateContent(
                geminiModel,
                content,
                generateContentConfig
        );
        return response.text();
    }
}
