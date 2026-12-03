
package ma.translator.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/translator")
public class TranslatorController {

    @Value("${gemini.url}")
    private String GEMINI_URL;

    @Value("${api.username}")
    private String USERNAME;

    @Value("${api.password}")
    private String PASSWORD;

    private final RestClient client = RestClient.create();

    @PostMapping("/translate")
    public ResponseEntity<?> translate(
            @RequestBody Map<String, String> request,
            @RequestHeader(value = "Authorization") String auth
    ) {
        if (!isAuthenticated(auth)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String text = request.get("text");

        if (text == null || text.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Text is required"));
        }

        try {
            String prompt = """
                    Detect the language of the following text automatically.
                    Translate it into natural Moroccan Arabic Darija.
                    Use Arabic script. Return only the translation.

                    %s
                    """.formatted(text);

            Map<String, Object> geminiRequest = Map.of(
                    "contents", List.of(
                            Map.of("parts", List.of(
                                    Map.of("text", prompt)
                            ))
                    )
            );

            Map<?, ?> result = client.post()
                    .uri(GEMINI_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(geminiRequest)
                    .retrieve()
                    .body(Map.class);

            List<?> candidates = (List<?>) result.get("candidates");
            Map<?, ?> content = (Map<?, ?>) ((Map<?, ?>) candidates.get(0)).get("content");
            List<?> parts = (List<?>) content.get("parts");
            String translation = (String) ((Map<?, ?>) parts.get(0)).get("text");

            return ResponseEntity.ok(Map.of(
                    "originalText", text,
                    "translatedText", translation.trim(),
                    "targetLanguage", "Moroccan Darija"
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(Map.of("error", "Translation failed"));
        }
    }

    private boolean isAuthenticated(String auth) {
        if (auth == null || !auth.startsWith("Basic ")) {
            return false;
        }

        try {
            String credentials = new String(
                    Base64.getDecoder().decode(auth.substring(6)),
                    StandardCharsets.UTF_8
            );

            return credentials.equals(USERNAME + ":" + PASSWORD);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
