package app.skim.api.profile.internal;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/**
 * Accès à {@code style_profile} par SQL explicite : les sections sont des documents jsonb, que Hibernate 7
 * ne sait pas encore convertir avec Jackson 3 (voir DECISIONS.md).
 */
@Repository
class ProfileStore {

    record StoredProfile(int onboardingStep, Map<Section, String> sections) {}

    private final JdbcClient jdbc;

    ProfileStore(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    Optional<StoredProfile> find(UUID userId) {
        return jdbc.sql("""
                        select onboarding_step, morphology::text, sizes::text, deal_breakers::text, tastes::text,
                               lifestyle::text, budget::text, brands::text
                        from style_profile where user_id = ?""")
                .param(userId)
                .query((rs, n) -> {
                    Map<Section, String> sections = new EnumMap<>(Section.class);
                    int column = 2;
                    for (Section section : Section.values()) {
                        String json = rs.getString(column++);
                        if (json != null) {
                            sections.put(section, json);
                        }
                    }
                    return new StoredProfile(rs.getInt(1), sections);
                })
                .optional();
    }

    /**
     * Enregistre une section en une seule instruction : création du profil au besoin, et étape atteinte
     * = maximum des étapes enregistrées. Deux sections enregistrées en même temps ne s'écrasent pas.
     */
    void saveSection(UUID userId, Section section, String json, Instant now) {
        String column = section.column; // valeur d'une énumération interne : jamais une donnée du client
        jdbc.sql("insert into style_profile (user_id, onboarding_step, " + column + ", updated_at) "
                        + "values (:user, :step, cast(:json as jsonb), :now) "
                        + "on conflict (user_id) do update set " + column + " = excluded." + column + ", "
                        + "onboarding_step = greatest(style_profile.onboarding_step, excluded.onboarding_step), "
                        + "updated_at = excluded.updated_at")
                .param("user", userId)
                .param("step", section.step)
                .param("json", json)
                .param("now", OffsetDateTime.ofInstant(now, ZoneOffset.UTC))
                .update();
    }
}
