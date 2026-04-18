// models/LibreTranslateResponse.java
package com.example.family_wallet.models;

import com.google.gson.annotations.SerializedName;

public class LibreTranslateResponse {

    @SerializedName("translatedText")
    private String translatedText;

    @SerializedName("detectedLanguage")
    private DetectedLanguage detectedLanguage;

    // Getters and Setters
    public String getTranslatedText() {
        return translatedText;
    }

    public void setTranslatedText(String translatedText) {
        this.translatedText = translatedText;
    }

    public DetectedLanguage getDetectedLanguage() {
        return detectedLanguage;
    }

    public void setDetectedLanguage(DetectedLanguage detectedLanguage) {
        this.detectedLanguage = detectedLanguage;
    }

    public static class DetectedLanguage {
        @SerializedName("confidence")
        private double confidence;

        @SerializedName("language")
        private String language;

        public double getConfidence() { return confidence; }
        public String getLanguage() { return language; }
    }
}