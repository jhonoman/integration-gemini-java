package com.integrate.gemini.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Part {
    private String text;

    @JsonProperty("inlineData")
    private InlineData inlineData;

    public Part() {}

    public Part(String text, InlineData inlineData) {
        this.text = text;
        this.inlineData = inlineData;
    }

    public static Part ofText(String text) {
        return new Part(text, null);
    }

    public static Part ofInlineData(String mimeType, String base64Data) {
        return new Part(null, new InlineData(mimeType, base64Data));
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public InlineData getInlineData() { return inlineData; }
    public void setInlineData(InlineData inlineData) { this.inlineData = inlineData; }
}
