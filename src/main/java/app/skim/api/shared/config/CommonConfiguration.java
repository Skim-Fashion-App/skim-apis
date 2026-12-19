package app.skim.api.shared.config;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Horloge commune (remplaçable dans les tests), exécution asynchrone, utilisée pour envoyer
 * les e-mails après la validation de la transaction, hors du temps de réponse, et tâches planifiées
 * (purge des compteurs de tentatives).
 */
@Configuration(proxyBeanMethods = false)
@EnableAsync
@EnableScheduling
class CommonConfiguration {

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}
