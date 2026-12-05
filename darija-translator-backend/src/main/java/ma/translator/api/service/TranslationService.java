package ma.translator.api.service;

import ma.translator.api.GeminiClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TranslationService {

    public record TranslationResponse(String originalText, String translatedText, String targetLanguage) {}

    private static final String PROMPT = """
            Detect the language of the following text automatically.
            Translate it into natural Moroccan Arabic Darija.
            Use Arabic script. Return only the translation.

            %s
            """;

    private final GeminiClient geminiClient;

    public TranslationService(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    public TranslationResponse translate(String text) {
        if (text == null || text.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Text is required");
        }
        String translation = geminiClient.generate(PROMPT.formatted(text));
        return new TranslationResponse(text, translation.trim(), "Moroccan Darija");
    }
}
