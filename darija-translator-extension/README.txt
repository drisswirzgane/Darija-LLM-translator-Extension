# Moroccan Darija Translator API

A Spring Boot REST API that translates text from any language into **Moroccan Arabic (Darija)**, written in Arabic script. The source language is detected automatically and the translation is produced by the **Google Gemini API**.

## Architecture

The application has four classes:

| Class | Responsibility |
|---|---|
| `TranslatorController` | Exposes the REST endpoint |
| `AuthService` | Checks the HTTP Basic credentials |
| `TranslationService` | Validates the input and builds the prompt and the response |
| `GeminiClient` | Calls the Gemini API |

### Class diagram

![Class diagram](C:\Users\driss\Desktop\ClassDiagramDarijaTranslator.png)

### Deployment diagram

![Deployment diagram](C:\Users\driss\Desktop\deployment-diagram.png)

Clients (web browser, mobile app or Postman) send HTTPS requests with Basic Auth to the server. The server runs the Spring Boot application and calls the external Gemini API to get the translation.

## API

### `POST /translator/translate`

Requires the header `Authorization: Basic base64(username:password)`.

Request:

```json
{ "text": "Hello, how are you?" }
```

Response (`200 OK`):

```json
{
  "originalText": "Hello, how are you?",
  "translatedText": "السلام، لاباس عليك؟",
  "targetLanguage": "Moroccan Darija"
}
```

Errors: `400` (text missing or blank), `401` (invalid credentials), `502` (Gemini call failed).

Example:

```bash
curl -X POST http://localhost:8080/translator/translate \
  -u myuser:mypassword \
  -H "Content-Type: application/json" \
  -d '{"text": "Hello, how are you?"}'
```

## Getting started

Requirements: Java 17+, Spring Boot 3.2+ and a Gemini API key.

1. Create `src/main/resources/application.properties`:

   ```properties
   gemini.url=${GEMINI_URL}
   api.username=${API_USERNAME}
   api.password=${API_PASSWORD}
   ```

2. Run the app:

   ```bash
   ./mvnw spring-boot:run
   ```
