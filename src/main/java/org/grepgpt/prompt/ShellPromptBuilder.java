package org.grepgpt.prompt;

import org.grepgpt.models.ext.CommandRequest;

import static org.grepgpt.prompt.CommonPrompts.*;

public class ShellPromptBuilder {

    public static String buildShellExplainPrompt(CommandRequest request) {
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append(EXPLAIN_PROMPT_INSTRUCTION_SHELL);
        promptBuilder.append(JSON_FORMAT_INSTRUCTION_SHELL);
        promptBuilder.append(USER_PROMPT_PREFIX);
        promptBuilder.append(request.getCommand()).append("\n");

        return promptBuilder.toString();
    }

    public static String buildShellGeneratePrompt(CommandRequest request) {
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append(GENERATE_PROMPT_INSTRUCTION_SHELL);
        promptBuilder.append(JSON_FORMAT_INSTRUCTION_SHELL);
        promptBuilder.append(USER_PROMPT_PREFIX);
        promptBuilder.append(request.getCommand()).append("\n");

        return promptBuilder.toString();
    }
}
