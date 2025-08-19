package org.grepgpt.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.grepgpt.models.ext.CommandRequest;
import org.grepgpt.models.ext.CommandResponse;
import org.grepgpt.prompt.ShellPromptBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

import static org.grepgpt.service.LlmJsonParser.cleanLLMResponse;

@Slf4j
@Service
public class ShellService {

    private final OllamaService ollamaService;
    private final ObjectMapper mapper;

    public ShellService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
        this.mapper = new ObjectMapper();
    }

    public CommandResponse buildShell(CommandRequest request) {
        String prompt = ShellPromptBuilder.buildShellGeneratePrompt(request);
        String ollamaResponse = ollamaService.getLLMResponse(prompt);
        Map<String, String> cleanedResponse = cleanLLMResponse(ollamaResponse);
        return CommandResponse.builder()
                .command(cleanedResponse.get("command"))
                .explanation(cleanedResponse.get("explanation"))
                .build();
    }

    public CommandResponse explainShell(CommandRequest request) {
        String prompt = ShellPromptBuilder.buildShellExplainPrompt(request);
        String ollamaResponse = ollamaService.getLLMResponse(prompt);
        Map<String, String> cleanedResponse = cleanLLMResponse(ollamaResponse);
        return CommandResponse.builder()
                .command(cleanedResponse.get("command"))
                .explanation(cleanedResponse.get("explanation"))
                .build();
    }
}
