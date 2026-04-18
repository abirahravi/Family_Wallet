package com.example.family_wallet.models;

import com.google.gson.annotations.SerializedName;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.Gson;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.ArrayList;

public class MyMemoryResponse {
    @SerializedName("responseData")
    private ResponseData responseData;

    @SerializedName("responseDetails")
    private String responseDetails;

    @SerializedName("responseStatus")
    private int responseStatus;

    @SerializedName("matches")
    private Object matches; // Can be String, Array, or anything

    // Default constructor
    public MyMemoryResponse() {
    }

    // Getters
    public ResponseData getResponseData() {
        return responseData;
    }

    public String getResponseDetails() {
        return responseDetails;
    }

    public int getResponseStatus() {
        return responseStatus;
    }

    public Object getMatches() {
        return matches;
    }

    // Setters
    public void setResponseData(ResponseData responseData) {
        this.responseData = responseData;
    }

    public void setResponseDetails(String responseDetails) {
        this.responseDetails = responseDetails;
    }

    public void setResponseStatus(int responseStatus) {
        this.responseStatus = responseStatus;
    }

    public void setMatches(Object matches) {
        this.matches = matches;
    }

    // Check if matches is a String
    public boolean isMatchesString() {
        return matches instanceof String;
    }

    // Check if matches is an Array
    public boolean isMatchesArray() {
        return matches instanceof List;
    }

    // Get matches as String
    public String getMatchesAsString() {
        if (matches == null) return "";
        if (matches instanceof String) return (String) matches;
        return matches.toString();
    }

    // Inner class for ResponseData
    public static class ResponseData {
        @SerializedName("translatedText")
        private String translatedText;

        public ResponseData() {
        }

        public String getTranslatedText() {
            return translatedText;
        }

        public void setTranslatedText(String translatedText) {
            this.translatedText = translatedText;
        }
    }

    // Custom Gson deserializer for MyMemoryResponse
    public static class MyMemoryResponseDeserializer implements JsonDeserializer<MyMemoryResponse> {
        @Override
        public MyMemoryResponse deserialize(com.google.gson.JsonElement json, Type typeOfT, JsonDeserializationContext context) throws com.google.gson.JsonParseException {
            JsonObject jsonObject = json.getAsJsonObject();
            MyMemoryResponse response = new MyMemoryResponse();

            // Deserialize responseData
            if (jsonObject.has("responseData")) {
                JsonElement responseDataElement = jsonObject.get("responseData");
                if (!responseDataElement.isJsonNull()) {
                    ResponseData responseData = context.deserialize(responseDataElement, ResponseData.class);
                    response.setResponseData(responseData);
                }
            }

            // Deserialize responseDetails
            if (jsonObject.has("responseDetails")) {
                JsonElement detailsElement = jsonObject.get("responseDetails");
                if (!detailsElement.isJsonNull()) {
                    response.setResponseDetails(detailsElement.getAsString());
                } else {
                    response.setResponseDetails("");
                }
            }

            // Deserialize responseStatus
            if (jsonObject.has("responseStatus")) {
                JsonElement statusElement = jsonObject.get("responseStatus");
                if (!statusElement.isJsonNull()) {
                    try {
                        response.setResponseStatus(statusElement.getAsInt());
                    } catch (Exception e) {
                        response.setResponseStatus(0);
                    }
                }
            }

            // FIX: Handle matches field - it can be String, Array, or anything
            if (jsonObject.has("matches")) {
                JsonElement matchesElement = jsonObject.get("matches");
                if (!matchesElement.isJsonNull()) {
                    if (matchesElement.isJsonArray()) {
                        // If it's an array, convert to List
                        List<String> matchesList = new ArrayList<>();
                        for (JsonElement elem : matchesElement.getAsJsonArray()) {
                            if (!elem.isJsonNull()) {
                                matchesList.add(elem.toString());
                            }
                        }
                        response.setMatches(matchesList);
                    } else if (matchesElement.isJsonPrimitive()) {
                        // If it's a primitive (string, number, boolean)
                        response.setMatches(matchesElement.getAsString());
                    } else if (matchesElement.isJsonObject()) {
                        // If it's an object
                        response.setMatches(matchesElement.toString());
                    } else {
                        // Default to empty string
                        response.setMatches("");
                    }
                } else {
                    response.setMatches("");
                }
            }

            return response;
        }
    }
}