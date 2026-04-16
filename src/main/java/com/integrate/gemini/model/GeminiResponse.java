package com.integrate.gemini.model;

import java.util.List;

public class GeminiResponse {
    private List<Candidate> candidates;

    public List<Candidate> getCandidates() { return candidates; }
    public void setCandidates(List<Candidate> candidates) { this.candidates = candidates; }

    public String getText() {
        if (candidates == null || candidates.isEmpty()) return "";
        List<Part> parts = candidates.get(0).getContent().getParts();
        if (parts == null || parts.isEmpty()) return "";
        return parts.get(0).getText();
    }
}
