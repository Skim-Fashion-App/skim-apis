package app.skim.api.drops;

import java.util.UUID;

/** Retrait d'un article par l'abonné, sur le drop en cours seulement (ADR 0013). */
public interface RemovalCommands {

    DropView remove(UUID subscriberId, UUID dropId, UUID itemId);

    DropView restore(UUID subscriberId, UUID dropId, UUID itemId);
}
