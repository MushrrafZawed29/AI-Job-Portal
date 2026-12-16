
package com.jobportal.util;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class GeminiAIService {

    private static final String API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent";

    private static final int MAX_ATTEMPTS = 3;

    private static final HttpClient CLIENT =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(30))
                    .build();

    private static final ObjectMapper MAPPER =
            new ObjectMapper();

    public static String generateResponse(String prompt)
            throws Exception {

        if (prompt == null || prompt.isBlank()) {
            throw new IllegalArgumentException(
                    "Prompt cannot be empty."
            );
        }

        String apiKey = System.getenv("GEMINI_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "Gemini API key not configured."
            );
        }

        ObjectNode requestBody = MAPPER.createObjectNode();

        ArrayNode contents = requestBody.putArray("contents");

        ObjectNode content = contents.addObject();

        ArrayNode parts = content.putArray("parts");

        parts.addObject().put("text", prompt);

        ObjectNode generationConfig =
                requestBody.putObject("generationConfig");

        generationConfig.put("temperature", 0.2);
        generationConfig.put("maxOutputTokens", 4096);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .timeout(Duration.ofSeconds(120))
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", apiKey)
                .POST(
                    HttpRequest.BodyPublishers.ofString(
                        MAPPER.writeValueAsString(requestBody)
                    )
                )
                .build();

        for (int attempt = 1;
             attempt <= MAX_ATTEMPTS;
             attempt++) {

            System.out.println(
                    "Gemini API attempt: " + attempt
            );

            HttpResponse<String> response;

            try {

                response = CLIENT.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                throw new RuntimeException(
                        "Gemini API request interrupted.",
                        e
                );
            }

            int statusCode = response.statusCode();

            if (statusCode == 200) {

                JsonNode responseJson =
                        MAPPER.readTree(response.body());

                JsonNode candidate =
                        responseJson.path("candidates").path(0);

                String finishReason =
                        candidate.path("finishReason").asText();

                JsonNode responseParts =
                        candidate.path("content").path("parts");

                StringBuilder result = new StringBuilder();

                if (responseParts.isArray()) {

                    for (JsonNode part : responseParts) {

                        JsonNode textNode = part.get("text");

                        if (textNode != null
                                && textNode.isTextual()) {

                            result.append(textNode.asText());
                        }
                    }
                }

                String aiResponse = result.toString().trim();

                System.out.println(
                        "Gemini response length: "
                        + aiResponse.length()
                );

                System.out.println(
                        "Gemini finish reason: "
                        + finishReason
                );

                // Detect empty or incomplete responses
                String meaningfulText =
                        aiResponse.replaceAll("[#*\\-\\s]", "");

                if (meaningfulText.length() >= 30) {
                    return aiResponse;
                }

                System.out.println(
                        "Gemini returned an incomplete response."
                );

                if (attempt < MAX_ATTEMPTS) {
                    waitBeforeRetry(attempt);
                    continue;
                }

                throw new RuntimeException(
                        "Gemini returned an incomplete assessment "
                        + "after all retry attempts."
                );
            }

            // Retry temporary server overload
            if (statusCode == 503 && attempt < MAX_ATTEMPTS) {

                System.out.println(
                        "Gemini server busy. Retrying..."
                );

                waitBeforeRetry(attempt);
                continue;
            }

            throw new RuntimeException(
                    "Gemini API Error (" +
                    statusCode + "): " +
                    response.body()
            );
        }

        throw new RuntimeException(
                "Gemini API unavailable after retry attempts."
        );
    }

    private static void waitBeforeRetry(int attempt) {

        long baseDelay =
                2000L * (1L << (attempt - 1));

        long jitter =
                ThreadLocalRandom.current()
                        .nextLong(0, 1000);

        long delay = baseDelay + jitter;

        System.out.println(
                "Retrying after " + delay + " milliseconds."
        );

        try {

            Thread.sleep(delay);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Gemini retry interrupted.",
                    e
            );
        }
    }
}
