package app.skim.api.occasions;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

// Demandes sur occasion sans réponse, toutes curatrices confondues, pour le tableau de bord (ADR 0026).
public interface PendingOccasions {

    record Pending(UUID id, UUID subscriberId, LocalDate date) {}

    // Le jour de l'occasion le plus proche d'abord.
    List<Pending> pending();
}
