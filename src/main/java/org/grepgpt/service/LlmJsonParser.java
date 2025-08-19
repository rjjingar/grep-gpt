package org.grepgpt.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringEscapeUtils;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class LlmJsonParser {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static Map<String, String> cleanLLMResponse(String llmResponse) {
        Map<String, String> result = new HashMap<>();

        // Remove Markdown code fences if present
        llmResponse = llmResponse.replaceAll("(?s)```json|```", "");

        // Normalize quotes
        llmResponse = llmResponse.replace("“", "\"").replace("”", "\"");

        // Ensure only valid escape sequences remain
        llmResponse = llmResponse.replaceAll("\\\\(?![\"/bfnrtu])", "");

        // Finally, trim
        llmResponse = llmResponse.trim();

        try {
            // 1. Extract JSON block
            int start = llmResponse.indexOf("{");
            int end = llmResponse.lastIndexOf("}");
            if (start == -1 || end == -1 || start >= end) {
                throw new IllegalArgumentException("No JSON object found");
            }

            String json = llmResponse.substring(start, end + 1);

            // 2. Clean LLM artifacts
            json = json.replaceAll("```(json)?", "");   // remove code fences
            json = json.replaceAll("[“”]", "\"");       // normalize quotes
            json = json.replaceAll("[‘’]", "'");        // normalize apostrophes

            // 3. Handle case: JSON is double-escaped inside quotes
            if ((json.startsWith("\"") && json.endsWith("\"")) ||
                    (json.startsWith("'") && json.endsWith("'"))) {
                // remove outer quotes and unescape
                json = json.substring(1, json.length() - 1);
                json = StringEscapeUtils.unescapeJson(json);
            }

            // 4. Escape unescaped newlines/tabs inside string values
            json = json.replaceAll("(?<!\\\\)\\n", "\\\\n");  // replace bare \n with \\n
            json = json.replaceAll("(?<!\\\\)\\r", "\\\\r");  // replace bare \r with \\r
            json = json.replaceAll("(?<!\\\\)\\t", "\\\\t");  // replace bare \t with \\t


            // 4. Parse
            result = mapper.readValue(json, new TypeReference<Map<String, String>>() {});
        } catch (Exception e) {
            log.error("ERROR JSON parse error: {}", e.getMessage(), e);
            // fallback
            result.put("command", "");
            result.put("explanation", llmResponse);
        }

        return result;
    }
}
