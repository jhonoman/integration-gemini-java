package com.integrate.gemini.service;

import com.integrate.gemini.model.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class GeminiService {

    private static final String GEMINI_MODEL = "gemini-2.5-flash";
    private static final String GEMINI_API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/" + GEMINI_MODEL + ":generateContent";

    private final WebClient webClient;
    private final String apiKey;

    public GeminiService(
            WebClient.Builder webClientBuilder,
            @Value("${gemini.api.key}") String apiKey
    ) {
        this.webClient = webClientBuilder.baseUrl(GEMINI_API_URL).build();
        this.apiKey = apiKey;
    }

    public String generateContent(List<Content> contents) {
        GeminiResponse response = webClient.post()
                .uri(uriBuilder -> uriBuilder.queryParam("key", apiKey).build())
                .bodyValue(new GeminiRequest(contents))
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .block();

        if (response == null) throw new RuntimeException("Empty response from Gemini");
        return response.getText();
    }
}
