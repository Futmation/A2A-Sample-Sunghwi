package org.example.a2asample.controller;

import org.example.a2asample.dto.AgentAnswerResponseDto;
import org.example.a2asample.service.GeminiApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgentController {
    private final GeminiApiService geminiApiService;

    public AgentController(GeminiApiService geminiApiService) {
        this.geminiApiService = geminiApiService;
    }

    @GetMapping("/api/agent/gemini")
    public ResponseEntity<AgentAnswerResponseDto> getGeminiAnswer(@RequestParam String query) {
        var answer = geminiApiService.callGeminiApi(query);
        var agentAnswerResponseDto = AgentAnswerResponseDto.builder()
                .content(answer)
                .build();
        return ResponseEntity.ok(agentAnswerResponseDto);
    }
}
