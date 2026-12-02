package app.skim.api.drops;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/** Article retiré par l'abonné dans un drop publié (signal de goût). */
public record Removal(UUID productId, UUID dropId, LocalDate weekOf, Instant removedAt) {}
