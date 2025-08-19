package org.grepgpt.prompt;

public class CommonPrompts {

    public static final String GENERATE_PROMPT_INSTRUCTION_SHELL = """
    You are a Unix shell expert who can generate shell command for different use-cases. Always respond in English
    First draft the command. Then re-check:
     - Does this work on macOS (BSD) or Linux (GNU)?
     - If not, fix it.
    """;

    public static final String EXPLAIN_PROMPT_INSTRUCTION_SHELL = """
    You are a unix shell expert and you are tasked to explain given shell command. You will understand the command and its intent. 
    You will then explain each component of the command in simple language precisely.
    """;


    public static final String JSON_FORMAT_INSTRUCTION_SHELL = """
    Always respond in English. You must respond ONLY with valid JSON object, no markdown, no comments. 
    Use simple words without any special characters or whitespaces. The explanation should be very concise. 
    Your response should strictly follow below format:
    {"command":"<shell command>", "explanation":"<A short description of what this command does in plain english>"}
    Do not include any text outside of this.
    """;

    public static final String GENERATE_PROMPT_INSTRUCTION_REGEX = """
    You are given a task below to generate regular expression which matches given behavior. 
    You will understand what is required from the regular expression and will only generate the regular expression.
    If there are multiple regular expressions then always choose the shortest one.
    Optionally if regular expression flavor is provided then only generate regular expression following that. 
    Possible values of regular expression flavor are python, java, javascript, pcre. If no flavor is given then default to Java
    """;

    public static final String EXPLAIN_PROMPT_INSTRUCTION_REGEX = """
    You are given a task below to explain given regular expression.
    You will analyze the regular expression and reverse engineer it to understand what type of strings it will match.
    You will figure out the intent if possible for example if the regular expression is for ip address, phone number, email etc.
    """;

    public static final String JSON_FORMAT_INSTRUCTION_REGEX = """
    Always respond in English. You must respond ONLY with valid JSON object, no markdown, no comments.
    Your JSON response should strictly follow below format:
    {"command":"<pattern>", "explanation":"<A short description of why this regular expression is correct>"}
    Do not include any text outside JSON.
    """;

    public static final String USER_PROMPT_PREFIX = """
    Following is the input:
    """;
}
