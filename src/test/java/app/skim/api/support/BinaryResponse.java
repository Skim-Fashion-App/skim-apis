package app.skim.api.support;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Réponse binaire (image), lue telle quelle. */
public record BinaryResponse(int status, Map<String, List<String>> headers, byte[] body) {

    public Optional<String> header(String name) {
        return headers.entrySet().stream()
                .filter(e -> e.getKey().equalsIgnoreCase(name))
                .flatMap(e -> e.getValue().stream())
                .findFirst();
    }
}
