package com.example.demo.integration.ai.client;


import com.example.demo.common.exception.ExternalApiException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;
import java.util.Map;

@Component
public class AiAgentClient {
    private final RestClient client;
    private final ObjectMapper json = new ObjectMapper();

    public AiAgentClient(RestClient.Builder builder,
                         @Value("${ai.agent.base-url}") String baseUrl) {
        this.client = builder.baseUrl(baseUrl).build();
    }

    public void checkStatus() {
        try {
            client.get().uri("/").retrieve().toBodilessEntity();
        } catch (RuntimeException ex) {
            throw new ExternalApiException("AI agent unavailable", ex);
        }
    }

    public String generatePersona(Map<String, Object> profile) {
        String response = post("/persona", Map.of("profile", profile));
        try {
            JsonNode persona = json.readTree(response).path("persona");
            if (!persona.isTextual() || persona.asText().isBlank()) {
                throw new ExternalApiException("Invalid persona response");
            }
            return persona.asText();
        } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
            throw new ExternalApiException("Invalid persona JSON", ex);
        }
    }

    // Context response schema was not available; retain the full response body for now.
    public String chat(String query, String persona) {
        return post("/context", Map.of("query", query, "persona", persona));
    }

    private String post(String path, Object request) {
        try {
            String result = client.post().uri(path).contentType(MediaType.APPLICATION_JSON)
                    .body(request).retrieve().body(String.class);
            if (result == null || result.isBlank()) {
                throw new ExternalApiException("Empty AI agent response");
            }
            return result;
        } catch (RuntimeException ex) {
            throw new ExternalApiException("AI agent request failed", ex);
        }
    }
}
