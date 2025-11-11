package de.neuefische.todobackend.todo.services;

import de.neuefische.todobackend.todo.model.openAi.OpenAiRequest;
import de.neuefische.todobackend.todo.model.openAi.OpenAiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ChatGPTService {
    private final RestClient restClient;


    public ChatGPTService(RestClient.Builder restClientBuilder, @Value("${openai.api-key}") String apiKey) {
        this.restClient = restClientBuilder
                .baseUrl("https://api.openai.com/v1/chat/completions")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .build();
    }

    public String correctGrammar(String description) {
        String prompt = "Korrigiere die folgende Beschreibung auf Deutsch. Gib **nur den korrigierten Satz** zurück – " +
                "ohne Erklärungen, ohne Anführungszeichen, ohne zusätzlichen Text:\n\n" + description;

        OpenAiResponse response = restClient.post()
                .body(new OpenAiRequest(prompt))
                .retrieve()
                .body(OpenAiResponse.class);

        return response.text();
    }
}
