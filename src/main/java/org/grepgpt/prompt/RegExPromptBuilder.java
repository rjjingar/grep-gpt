package org.grepgpt.prompt;

import org.grepgpt.models.ext.CommandRequest;

import static org.grepgpt.prompt.CommonPrompts.*;

public class RegExPromptBuilder {

    public static String buildRegExGeneratePrompt(CommandRequest request) {
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append(GENERATE_PROMPT_INSTRUCTION_REGEX);
        promptBuilder.append(JSON_FORMAT_INSTRUCTION_REGEX);
        promptBuilder.append(USER_PROMPT_PREFIX);

        promptBuilder.append(request.getCommand()).append("\n");
        if (request.getFlavor() != null) {
            promptBuilder.append(String.format("Flavor of regular expression: %s %n", request.getFlavor()));
        }
        if (request.getOptionalPositiveExamples() != null &&  !request.getOptionalPositiveExamples().isEmpty()) {
            promptBuilder.append(String.format("Positive Examples %s %n", request.getOptionalPositiveExamples()));
        }
        if (request.getOptionalNegativeExamples() != null &&  !request.getOptionalNegativeExamples().isEmpty()) {
            promptBuilder.append(String.format("Negative Examples %s %n", request.getOptionalNegativeExamples()));
        }
        return promptBuilder.toString();
    }

    public static String buildRegexExplainPrompt(CommandRequest request) {
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append(EXPLAIN_PROMPT_INSTRUCTION_REGEX);
        promptBuilder.append(JSON_FORMAT_INSTRUCTION_REGEX);
        promptBuilder.append(USER_PROMPT_PREFIX);

        promptBuilder.append(request.getCommand()).append("\n");
        if (request.getFlavor() != null) {
            promptBuilder.append(String.format("Flavor of regular expression: %s %n", request.getFlavor()));
        }
        if (request.getOptionalExamplesToTest() != null &&  !request.getOptionalExamplesToTest().isEmpty()) {
            promptBuilder.append(String.format("Examples to test against given regular expression %s %n", request.getOptionalExamplesToTest()));
        }

        return promptBuilder.toString();
    }
}
