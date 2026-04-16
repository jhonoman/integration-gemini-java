package com.integrate.gemini.controller;

import com.integrate.gemini.model.*;
import com.integrate.gemini.service.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@RestController
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/")
    public String home() {
        return "Hello World!";
    }

    @PostMapping("/generate-text")
    public ResponseEntity<?> generateText(@RequestBody Map<String, List<Content>> body) {
        try {
            List<Content> contents = body.get("contents");
            if (contents == null || contents.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "contents is required"));
            }
            String result = geminiService.generateContent(contents);
            return ResponseEntity.ok(Map.of("text", result));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "An error occurred while generating content."));
        }
    }

    @PostMapping("/generate-file")
    public ResponseEntity<?> generateFile(
            @RequestParam("prompt") String prompt,
            @RequestParam("file") MultipartFile file
    ) {
        try {
            String base64Data = Base64.getEncoder().encodeToString(file.getBytes());
            String mimeType = file.getContentType() != null
                    ? file.getContentType()
                    : "application/octet-stream";

            List<Content> contents = List.of(
                    new Content(List.of(
                            Part.ofText(prompt),
                            Part.ofInlineData(mimeType, base64Data)
                    ))
            );

            String result = geminiService.generateContent(contents);
            return ResponseEntity.ok(Map.of("result", result));
        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to read file."));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "An error occurred while generating content."));
        }
    }
}
