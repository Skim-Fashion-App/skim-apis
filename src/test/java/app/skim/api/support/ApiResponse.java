package app.skim.api.support;

import java.net.HttpCookie;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/** Réponse HTTP brute, avec quelques accès pratiques. */
public record ApiResponse(int status, Map<String, List<String>> headers, String body) {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    public JsonNode json() {
        return JSON.readTree(body);
    }

    /** Code d'erreur stable d'une réponse Problem Details. */
    public String problemCode() {
        return json().path("code").asString();
    }

    public Optional<String> header(String name) {
        return headers.entrySet().stream()
                .filter(e -> e.getKey().equalsIgnoreCase(name))
                .flatMap(e -> e.getValue().stream())
                .findFirst();
    }

    /** En-têtes {@code Set-Cookie} bruts (pour vérifier les attributs HttpOnly, Secure, SameSite…). */
    public List<String> setCookies() {
        return headers.entrySet().stream()
                .filter(e -> e.getKey().equalsIgnoreCase("set-cookie"))
                .flatMap(e -> e.getValue().stream())
                .toList();
    }

    public Optional<String> setCookie(String name) {
        return setCookies().stream()
                .filter(c -> HttpCookie.parse(c).getFirst().getName().equals(name))
                .findFirst();
    }
}
