package app.skim.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * API de Skim : monolithe modulaire (ADR 0004). Chaque paquet direct est un module ;
 * le code généré depuis le contrat vit hors de ce paquet, dans {@code app.skim.contract}.
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class SkimApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkimApiApplication.class, args);
    }
}
