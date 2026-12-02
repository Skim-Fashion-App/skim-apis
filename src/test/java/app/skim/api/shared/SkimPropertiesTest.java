package app.skim.api.shared;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.net.URI;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;

class SkimPropertiesTest {

    private static final SkimProperties.Cookie COOKIE = new SkimProperties.Cookie("skim.app", true, Duration.ofDays(14));

    private static SkimProperties withOrigins(String... origins) {
        return new SkimProperties(List.of(origins), URI.create("https://app.skim.app"), URI.create("https://admin.skim.app"), COOKIE);
    }

    @Test
    void acceptsExplicitOrigins() {
        assertThat(withOrigins("https://app.skim.app", "https://admin.skim.app").allowedOrigins()).hasSize(2);
    }

    @Test
    void rejectsWildcardOrigins() {
        assertThatThrownBy(() -> withOrigins("*")).hasMessageContaining("joker");
        assertThatThrownBy(() -> withOrigins("https://*.skim.app")).hasMessageContaining("joker");
    }

    @Test
    void rejectsOriginsWithAPath() {
        assertThatThrownBy(() -> withOrigins("https://app.skim.app/")).hasMessageContaining("Origine invalide");
    }
}
