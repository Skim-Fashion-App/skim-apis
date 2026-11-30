package app.skim.api.drops;

import java.util.UUID;

/** Article d'un brouillon, dans l'ordre du drop. */
public record DraftItem(UUID productId, String explanation) {}
