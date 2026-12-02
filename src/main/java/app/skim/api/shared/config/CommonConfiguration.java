package app.skim.api.shared.config;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Horloge commune (remplaçable dans les tests) et exécution asynchrone, utilisée pour envoyer
 * les e-mails après la validation de la transaction, hors du temps de réponse.
 */
@Configuration(proxyBeanMethods = false)
@EnableAsync
class CommonConfiguration {

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}
