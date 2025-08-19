package org.grepgpt.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.grepgpt.models.ext.CommandRequest;
import org.grepgpt.models.ext.CommandResponse;
import org.grepgpt.prompt.RegExPromptBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

import static org.grepgpt.service.LlmJsonParser.cleanLLMResponse;


@Slf4j
@Service
public class RegExService {

    private final OllamaService ollamaService;

    public RegExService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    public CommandResponse buildRegEx(CommandRequest request) {
        String prompt = RegExPromptBuilder.buildRegExGeneratePrompt(request);
        String ollamaResponse = ollamaService.getLLMResponse(prompt);
        Map<String, String> cleanedResponse = cleanLLMResponse(ollamaResponse);

        return CommandResponse.builder()
                .command(cleanedResponse.get("command"))
                .explanation(cleanedResponse.get("explanation"))
                .build();
    }

    public CommandResponse explainRegEx(CommandRequest request) {
        String prompt = RegExPromptBuilder.buildRegexExplainPrompt(request);
        String ollamaResponse = ollamaService.getLLMResponse(prompt);
        Map<String, String> cleanedResponse = cleanLLMResponse(ollamaResponse);
        return CommandResponse.builder()
                .command(cleanedResponse.get("command"))
                .explanation(cleanedResponse.get("explanation"))
                .build();
    }
}
