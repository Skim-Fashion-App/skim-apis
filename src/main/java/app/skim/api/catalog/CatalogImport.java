package app.skim.api.catalog;

import java.util.UUID;

/** Import d'articles : point d'entrée de la future collecte du catalogue (hors périmètre), utilisé par les tests. */
public interface CatalogImport {

    /** Crée ou met à jour l'article ; renvoie son identifiant, stable pour une même référence chez l'enseigne. */
    UUID upsert(ProductDraft draft);
}
