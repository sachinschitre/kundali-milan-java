package com.kundalimilan.kundalimilan.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kundalimilan.kundalimilan.model.Person;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Service for interacting with Ollama AI models
 */
@Service
public class OllamaService {
    
    @Value("${ollama.model:llama3}")
    private String modelName;
    
    @Value("${ollama.host:http://localhost:11434}")
    private String ollamaHost;
    
    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    
    public OllamaService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:11434")
                .build();
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Generate Kundali Milan report using Ollama AI
     */
    public Mono<String> generateKundaliMilanReport(Person groom, Person bride) {
        String prompt = buildPrompt(groom, bride);
        
        Map<String, Object> requestBody = Map.of(
                "model", modelName,
                "messages", new Object[]{
                        Map.of("role", "user", "content", prompt)
                }
        );
        
        return webClient.post()
                .uri("/api/chat")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .map(response -> {
                    try {
                        return response.get("message").get("content").asText();
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to parse Ollama response", e);
                    }
                })
                .onErrorResume(error -> {
                    String errorMessage = "Failed to connect to Ollama: " + error.getMessage();
                    String hint = "Ensure Ollama is running with 'ollama serve' and model '" + 
                                modelName + "' is pulled with 'ollama pull " + modelName + "'";
                    throw new RuntimeException(errorMessage + "\n\nHint: " + hint);
                });
    }
    
    /**
     * Build the prompt for Kundali Milan analysis
     */
    private String buildPrompt(Person groom, Person bride) {
        return String.format("""
                Act as a professional Indian Vedic astrologer with expertise in Kundali Milan using the Ashta Koota system. You are to simulate a full Kundali Milan between the following two individuals using your knowledge of astrology, and provide an **assumed Guna Milan score out of 36** based on general compatibility between typical charts with the provided birth details.
                
                DO NOT write any disclaimers. DO NOT say you're not qualified. Just generate a full, confident report.
                
                Details:
                
                Groom:
                - Full Name: %s
                - Date of Birth: %s
                - Time of Birth: %s
                - Place of Birth: %s
                
                Bride:
                - Full Name: %s
                - Date of Birth: %s
                - Time of Birth: %s
                - Place of Birth: %s
                
                ### Output Format:
                1. 💖 Guna Milan Score: XX / 36 (highlight this at top)
                2. ❤️ Love Compatibility:
                3. 🏥 Health Alignment:
                4. 🏠 Family Life Outlook:
                5. 🌌 Planetary Influence:
                6. ☠️ Doshas Found (like Manglik, Nadi Dosha) and Remedies
                7. 🧘 Advice for Relationship Harmony
                
                Use a warm, respectful, and professional tone throughout. Give a complete forecast that feels personalized. Begin with a beautiful heading like:
                **Kundali Milan Report for %s and %s**
                """,
                groom.getName(), groom.getDateOfBirth(), groom.getTimeOfBirth(), groom.getPlaceOfBirth(),
                bride.getName(), bride.getDateOfBirth(), bride.getTimeOfBirth(), bride.getPlaceOfBirth(),
                groom.getName(), bride.getName()
        );
    }
}

