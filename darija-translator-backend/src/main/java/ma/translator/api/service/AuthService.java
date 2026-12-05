package ma.translator.api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

@Service
public class AuthService {

    private final String username;
    private final String password;

    public AuthService(@Value("${api.username}") String username,
                       @Value("${api.password}") String password) {
        this.username = username;
        this.password = password;
    }

    public void authenticate(String authHeader) {
        if (!isValid(authHeader)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
        }
    }

    private boolean isValid(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            return false;
        }
        try {
            String credentials = new String(
                    Base64.getDecoder().decode(authHeader.substring(6)),
                    StandardCharsets.UTF_8
            );
            return MessageDigest.isEqual(
                    credentials.getBytes(StandardCharsets.UTF_8),
                    (username + ":" + password).getBytes(StandardCharsets.UTF_8)
            );
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
