package app.skim.api;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

/**
 * Test d'architecture (ADR 0004) : refuse les cycles entre modules, l'accès aux sous-paquets internes
 * d'un autre module et toute dépendance non déclarée dans {@code allowedDependencies}.
 * Son échec fait échouer {@code mvn verify}, donc la CI et la fusion.
 */
class ModularityTest {

    @Test
    void modulesRespectTheirDeclaredDependencies() {
        ApplicationModules.of(SkimApiApplication.class).verify();
    }
}
