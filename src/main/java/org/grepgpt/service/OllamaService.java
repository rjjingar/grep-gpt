package org.grepgpt.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OllamaService {

    private final ChatClient chatClient;

    public OllamaService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getLLMResponse(String prompt) {
        log.info("LLM prompt: {}", prompt);
        String response = chatClient.prompt().user(prompt).call().content();
        log.info("LLM response: {}", response);
        return response;
    }
}
