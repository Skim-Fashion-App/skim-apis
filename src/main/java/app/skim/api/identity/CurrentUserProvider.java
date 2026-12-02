package app.skim.api.identity;

import java.util.Optional;

/**
 * Seule source de l'identité de l'appelant : la session côté serveur (ADR 0010). Aucun module ne lit
 * l'identité dans un paramètre, un corps ou un en-tête fourni par le client.
 */
public interface CurrentUserProvider {

    /** Utilisateur connecté, ou {@code 401 UNAUTHENTICATED}. */
    SessionUser require();

    Optional<SessionUser> find();
}
