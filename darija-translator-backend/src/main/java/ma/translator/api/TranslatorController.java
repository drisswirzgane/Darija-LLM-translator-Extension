package ma.translator.api;

import ma.translator.api.service.AuthService;
import ma.translator.api.service.TranslationService;
import ma.translator.api.service.TranslationService.TranslationResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(originPatterns = "*")
@RequestMapping("/translator")
public class TranslatorController {

    public record TranslationRequest(String text) {}

    private final AuthService authService;
    private final TranslationService translationService;

    public TranslatorController(AuthService authService, TranslationService translationService) {
        this.authService = authService;
        this.translationService = translationService;
    }

    @PostMapping("/translate")
    public TranslationResponse translate(
            @RequestBody TranslationRequest request,
            @RequestHeader(value = "Authorization", required = false) String auth
    ) {
        authService.authenticate(auth);
        return translationService.translate(request.text());
    }
}
