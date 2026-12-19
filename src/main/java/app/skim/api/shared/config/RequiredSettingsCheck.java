package app.skim.api.shared.config;

import java.util.List;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Profiles;
import org.springframework.util.StringUtils;

/**
 * Fait échouer le démarrage en profil {@code prod} avec la liste explicite des variables d'environnement
 * manquantes, plutôt qu'avec une erreur obscure de la première dépendance qui en a besoin.
 */
public class RequiredSettingsCheck implements EnvironmentPostProcessor, Ordered {

    static final List<String> REQUIRED_IN_PROD = List.of(
            "SKIM_DB_URL",
            "SKIM_DB_USER",
            "SKIM_DB_PASSWORD",
            "SKIM_ALLOWED_ORIGINS",
            "SKIM_CLIENT_APP_URL",
            "SKIM_BACKOFFICE_APP_URL",
            "SKIM_COOKIE_DOMAIN",
            "SKIM_MAIL_HOST",
            "SKIM_MAIL_USERNAME",
            "SKIM_MAIL_PASSWORD",
            "SKIM_MAIL_FROM");

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        if (!environment.acceptsProfiles(Profiles.of("prod"))) {
            return;
        }
        List<String> missing = REQUIRED_IN_PROD.stream()
                .filter(name -> !StringUtils.hasText(environment.getProperty(name)))
                .toList();
        if (!missing.isEmpty()) {
            throw new IllegalStateException(
                    "Variables d'environnement obligatoires en production manquantes : " + String.join(", ", missing));
        }
    }

    /** Après le chargement des fichiers de configuration, pour connaître les profils actifs. */
    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }
}
