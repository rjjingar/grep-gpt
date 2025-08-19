# grep-gpt

**grep-gpt** is a lightweight Spring Boot (Java 17) + Ollama project that helps you:

- Generate regular expressions from natural language
- Generate Unix/macOS/Linux shell commands with explanations
- View and clear past responses in a clean, modern web UI

The goal is to provide an AI-assisted helper for developers and sysadmins — running entirely locally.

---

## Features
- Convert natural language to Regex with explanation
- Convert natural language to Shell commands with explanation
- Runs with Ollama local LLMs (no cloud API dependency)
- Static HTML frontend served from Spring Boot
- Option to clear past responses per operation

---

## Tech Stack
- **Backend**: Spring Boot 3.5 on Java 17
- **Frontend**: Static HTML/JS (served from Spring Boot)
- **LLM Runtime**: Ollama

---

## Getting Started

### 1. Prerequisites
- Java 17 or later
- Gradle (wrapper included)
- Ollama installed and running

### 2. Pull a Model
At least one instruction-tuned model is required. Example:

```bash
ollama pull codellama:13b-instruct
```

### 3. Configure the Model
Set the model in `src/main/resources/application.properties`:

```properties
ollama.model=codellama:13b-instruct
server.port=8080
logging.level.org.springframework=INFO
```

This tells the backend which Ollama model to use for generating Regex and Shell commands.

---

## Tested Models & Observations

| Model                          | Observation                                                                 |
|--------------------------------|-----------------------------------------------------------------------------|
| codegemma:2b                   | Random responses, poor consistency                                          |
| mistral:7b-instruct            | Generally good language quality but incorrect shell commands                |
| chevalblanc/gpt-4o-mini:latest | Bad formatting, incorrect responses, defaulted to Chinese output            |
| codellama:13b-instruct         | Most accurate, consistent Regex and Shell responses, some formatting issues |

**Recommendation**: Use `codellama:13b-instruct` for the most reliable results.

---

## Run the Application

Clone this repo and build with Maven:

```bash
./gradlew bootRun
```

The app will start at: [http://localhost:8080](http://localhost:8080)

---

## Web UI

Open your browser at [http://localhost:8080/index.html](http://localhost:8080/index.html)

From here, you can:
- Select Regex or Shell tool
- Enter a natural language prompt
- Get the generated command/regex + explanation
- Clear past responses

---

## API Endpoints

### 1. Generate Regex
**POST** `/api/grep-gpt/regexp/generate`

Body:
```json
{ "command": "Find all email addresses in text", "flavor": "default" }
```

### 2. Generate Shell Command
**POST** `/api/grep-gpt/shell/generate`

Body:
```json
{ "command": "List top 5 memory consuming processes", "flavor": "default" }
```

### Response Format
Both APIs return:
```json
{ "command": "ps aux | sort -nrk 4 | head -n 5", "explanation": "Lists processes by memory usage and shows top 5." }
```

### 3. Clear Responses (UI only)
The **Clear Responses** button in the UI resets the displayed history in-browser.  
(No backend API is called for this — it’s handled purely in JavaScript/HTML.)

---

## Notes
- JSON parsing can fail if the LLM response includes extra formatting (e.g., code fences). The backend includes response cleaning and fallback handling.
- Some commands generated may differ slightly between Linux and macOS. Prompts can be adjusted to specify the OS.
- Best results were seen with `codellama:13b-instruct`.

---

## Screenshots
![Shell GPT Screenshot](docs/images/shell-gpt.png)
![Regex GPT Screenshot](docs/images/regex-gpt.png)

---

## License
MIT License – free to use, modify, and share.  
