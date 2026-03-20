# Spring Boot Spring AI + AWS Bedrock Integration

Spring Boot application integrated with Spring AI for AI/ML capabilities using AWS Bedrock Mantle endpoint with OpenAI-compatible API.

## Project Structure

```
SpringAI/
├── src/
│   ├── main/
│   │   ├── java/com/example/springai/
│   │   │   ├── SpringAiApplication.java           (Main application)
│   │   │   ├── config/
│   │   │   │   └── AiConfig.java                  (OpenAiApi bean, SSL config)
│   │   │   ├── controller/
│   │   │   │   ├── AiController.java              (REST endpoints)
│   │   │   │   └── ChatTemplateRequest.java       (Request model for templates)
│   │   │   └── service/
│   │   │       └── AiService.java                 (AI service with template support)
│   │   └── resources/
│   │       ├── application.properties             (Configuration)
│   │       ├── template-request.json              (Example template request)
│   │       └── template-request2.json             (Example template request)
│   └── python/
│       └── bedrock-first-request.py               (Python reference implementation)
├── build.gradle                                    (Gradle build config)
└── README.md                                       (This file)
```

## Stack

- **Spring Boot**: 3.4.0
- **Spring AI**: 1.0.0-M1
- **Gradle**: 8.4
- **Java**: 17+
- **AWS Bedrock**: Mantle endpoint (OpenAI-compatible)
- **Model**: `openai.gpt-oss-120b`

## Prerequisites

- Java 17 or higher
- Gradle 8.4 or higher
- AWS Bedrock presigned URL (Bearer token)
- Corporate firewall compatible network

## Configuration

### Setup

1. **Get AWS Bedrock Presigned URL**:
   - Obtain a presigned URL from AWS Bedrock with appropriate permissions
   - URL format: `bedrock-api-key-BASE64_ENCODED_PRESIGNED_URL`

2. **Set API Key** (choose one):

   **Option 1: Environment Variable (recommended)**
   ```bash
   set AWS_BEARER_TOKEN_BEDROCK=bedrock-api-key-...
   ```

   **Option 2: application.properties**
   ```properties
   spring.ai.openai.api-key=bedrock-api-key-...
   ```

   **Option 3: api-key.txt file** in project root

3. **Verify Configuration** in `application.properties`:
   ```properties
   spring.application.name=spring-ai-app
   server.port=8080
   
   spring.ai.provider=openai
   spring.ai.openai.base-url=https://bedrock-mantle.us-west-2.api.aws
   spring.ai.openai.model=openai.gpt-oss-120b
   spring.ai.openai.api-key=bedrock-api-key-...
   ```

## Build & Run

### Build the Project
```bash
gradle clean build
```

### Run the Application
```bash
gradle bootRun
```

The application will start on `http://localhost:8080`

## API Endpoints

### Health Check
```
GET /api/ai/health
```
**Response**: `Spring AI Application is running!`

---

### Simple Chat
```
POST /api/ai/chat?message=Your+message+here
```

**Example**:
```bash
curl -X POST "http://localhost:8080/api/ai/chat?message=What%20is%20today's%20date"
```

**Response**:
```
Today is Thursday, March 19, 2026.
```

---

### Chat with Template (with parameters)
```
POST /api/ai/chat-template
Content-Type: application/json
```

**Request body** (`template-request.json`):
```json
{
  "prompt": "Tell me about {topic}",
  "params": {
    "topic": "Spring Framework"
  }
}
```

**Test with curl**:
```bash
curl.exe -X POST "http://localhost:8080/api/ai/chat-template" \
  -H "Content-Type: application/json" \
  -d @template-request.json
```

---

### Simple Generate Text
```
POST /api/ai/generate?prompt=Your+prompt+here
```

**Example**:
```bash
curl -X POST "http://localhost:8080/api/ai/generate?prompt=Write%20a%20haiku%20about%20spring"
```

---

### Generate Text with Template (with parameters)
```
POST /api/ai/generate-template
Content-Type: application/json
```

**Request body** (`template-request2.json`):
```json
{
  "prompt": "List 5 movies directed by {director}",
  "params": {
    "director": "Christopher Nolan"
  }
}
```

**Test with curl**:
```bash
curl.exe -X POST "http://localhost:8080/api/ai/generate-template" \
  -H "Content-Type: application/json" \
  -d @template-request2.json
```

---

## Test Usage Examples

### PowerShell Examples

**Simple chat**:
```powershell
curl.exe -X POST "http://localhost:8080/api/ai/chat?message=Hello"
```

**Template with escaped quotes**:
```powershell
curl.exe -X POST "http://localhost:8080/api/ai/generate-template" -H "Content-Type: application/json" -d '{\"prompt\":\"test\",\"params\":{}}'
```

**Template with PowerShell JSON conversion**:
```powershell
$body = @{
    prompt = "Tell me about {subject}"
    params = @{ subject = "Quantum Computing" }
} | ConvertTo-Json

curl.exe -X POST "http://localhost:8080/api/ai/generate-template" `
  -H "Content-Type: application/json" `
  -d $body
```

**Using JSON files**:
```powershell
cd C:\work\SpringAI

# Send request using JSON file
curl.exe -X POST "http://localhost:8080/api/ai/generate-template" `
  -H "Content-Type: application/json" `
  -d @template-request.json
```

---

## Architecture

### AiConfig.java
- Creates `OpenAiApi` bean with Bedrock presigned URL authentication
- Configures SSL context for corporate firewall bypass
- Sets up `RestClient` with Authorization header injection
- Creates `ChatModel` bean for service injection

### AiController.java
- Routes HTTP requests to appropriate service methods
- Handles JSON deserialization for template requests
- Provides exception handling for request errors
- Four endpoints: `/chat`, `/chat-template`, `/generate`, `/generate-template`

### AiService.java
- **Simple prompt**: `chat(String message)` → direct message pass-through
- **Simple generate**: `generateText(String prompt)` → text generation
- **Template chat**: `chatWithTemplate(String prompt, Map<String, String> params)` → with variable substitution
- **Template generate**: `generateTextWithTemplate(String prompt, Map<String, String> params)` → with variable substitution

### ChatTemplateRequest.java
- Request model for template endpoints
- Fields: `prompt` (String), `params` (Map<String, String>)
- Handles JSON deserialization with Jackson

---

## Key Features

✅ **AWS Bedrock Integration** - Uses Bedrock Mantle endpoint with presigned URL authentication
✅ **OpenAI-Compatible API** - Works with OpenAI-style model interface
✅ **Prompt Templates** - Support for parameterized prompts with `{variable}` substitution
✅ **SSL Bypass** - Configured for corporate firewall environments
✅ **Multi-source API Key** - Environment variable, properties file, or text file support
✅ **Clean Architecture** - Separation of concerns (config, controller, service)
✅ **Exception Handling** - Detailed error responses for debugging

---

## Troubleshooting

### 400 Bad Request on template endpoints
- Ensure JSON is properly formatted
- Use `@file.json` syntax with curl to read from files
- Or use PowerShell's `ConvertTo-Json` for proper escaping
- Avoid single quotes around JSON in PowerShell - use escaped double quotes

### API Key not found
- Check environment variable: `AWS_BEARER_TOKEN_BEDROCK`
- Check `application.properties`: `spring.ai.openai.api-key`
- Check `api-key.txt` in project root
- Verify presigned URL hasn't expired (12-hour limit)

### Connection refused (localhost:8080)
- Ensure application is running: `gradle bootRun`
- Check if port 8080 is available: `netstat -an | findstr 8080`
- Modify port in `application.properties` if needed

### SSL Certificate errors
- Already handled by `AiConfig.java` trust-all SSL context
- Safe for development/testing only
- For production, use proper certificate validation

### HTTP 400/401 from Bedrock
- Presigned URL may have expired
- Check URL format starts with `bedrock-api-key-`
- Verify URL is complete and not truncated

---

## AWS Cost Monitoring

Track API usage and costs:

- **AWS Console** → **Cost Explorer** → Filter by Bedrock
- **AWS Console** → **CloudWatch** → Bedrock metrics
- **AWS Console** → **CloudTrail** → Bedrock API calls
- Monitor token usage (input/output) per request

---

## Dependencies

- **spring-boot-starter-web**: Web application support
- **spring-ai-openai-spring-boot-starter**: Spring AI with OpenAI integration
- **lombok**: Reduces boilerplate code
- **spring-boot-devtools**: Development-time features

---

## Additional Resources

- [AWS Bedrock Documentation](https://docs.aws.amazon.com/bedrock/)
- [Spring AI Documentation](https://docs.spring.io/spring-ai/docs/current/reference/)
- [OpenAI API Reference](https://platform.openai.com/docs)
