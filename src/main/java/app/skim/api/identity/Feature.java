package app.skim.api.identity;

import java.util.EnumSet;
import java.util.Set;

/**
 * Fonctionnalité du Premium, accordable seule par un code promo (ADR 0029). Un abonné Premium les a toutes ;
 * un compte de l'équipe n'en a aucune.
 */
public enum Feature {
    /** Drops hebdomadaires composés par un curateur. */
    DROPS,
    /** Demandes sur occasion. */
    OCCASIONS,
    /** Quota d'essayage du Premium. */
    TRY_ON,
    /** Frais de service offerts au panier. */
    NO_SERVICE_FEE;

    /** Fonctionnalités suivies par l'équipe : elles donnent un curateur à l'abonné. */
    public static final Set<Feature> CURATED = Set.copyOf(EnumSet.of(DROPS, OCCASIONS));
}
