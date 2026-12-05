package ma.translator.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class GeminiClient {

    record Request(List<Content> contents) {}
    record Content(List<Part> parts) {}
    record Part(String text) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    record Response(List<Candidate> candidates) {}
    @JsonIgnoreProperties(ignoreUnknown = true)
    record Candidate(Content content) {}

    private final RestClient restClient = RestClient.create();
    private final String geminiUrl;

    public GeminiClient(@Value("${gemini.url}") String geminiUrl) {
        this.geminiUrl = geminiUrl;
    }

    public String generate(String prompt) {
        Request body = new Request(List.of(new Content(List.of(new Part(prompt)))));

        try {
            Response response = restClient.post()
                    .uri(geminiUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(Response.class);

            assert response != null;
            return response.candidates().get(0).content().parts().get(0).text();

        } catch (RestClientException | NullPointerException | IndexOutOfBoundsException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Translation failed");
        }
    }
}
