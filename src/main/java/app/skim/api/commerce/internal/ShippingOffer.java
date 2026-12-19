package app.skim.api.commerce.internal;

import app.skim.api.catalog.Retailer;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Modes de livraison de chaque enseigne, tarifs du cahier des charges (centimes) et points de retrait fictifs
 * (ADR 0023). Données de référence du code : elles changent avec une version de l'API, pas en exploitation.
 */
public final class ShippingOffer {

    public enum Mode { HOME_STANDARD, RELAY_STANDARD, HOME_EXPRESS, STORE_PICKUP }

    public record PickupPoint(UUID id, String name, String address) {}

    /** {@code freeAbove} : sous-total de l'enseigne à partir duquel la livraison est offerte ; {@code null} si jamais. */
    public record Option(Mode mode, int price, Integer freeAbove, List<PickupPoint> pickupPoints) {

        int cost(int subtotal) {
            return freeAbove != null && subtotal >= freeAbove ? 0 : price;
        }

        /** Reste à atteindre pour la livraison offerte ; {@code null} si le mode est gratuit ou sans seuil. */
        Integer remainingForFree(int subtotal) {
            return price == 0 || freeAbove == null ? null : Math.max(0, freeAbove - subtotal);
        }

        Optional<PickupPoint> pickupPoint(UUID id) {
            return pickupPoints.stream().filter(p -> p.id().equals(id)).findFirst();
        }
    }

    /** Mode présélectionné quand l'abonné n'a rien choisi. */
    static final Mode DEFAULT_MODE = Mode.HOME_STANDARD;

    private static final List<PickupPoint> RELAYS = List.of(
            point("relay-1", "Relais — Tabac du Marché", "12 rue de la Démo, 75011 Paris"),
            point("relay-2", "Relais — Presse Saint-Maur", "48 avenue Fictive, 75011 Paris"),
            point("relay-3", "Relais — Épicerie des Arts", "3 place Imaginaire, 75003 Paris"));

    private static final Map<Retailer, List<Option>> OPTIONS = Map.of(
            Retailer.ASOS, List.of(
                    new Option(Mode.HOME_STANDARD, 449, 4500, List.of()),
                    new Option(Mode.RELAY_STANDARD, 449, 4500, RELAYS),
                    new Option(Mode.HOME_EXPRESS, 795, 7000, List.of())),
            Retailer.ZARA, List.of(
                    new Option(Mode.STORE_PICKUP, 0, null, stores("Zara")),
                    new Option(Mode.HOME_STANDARD, 295, null, List.of()),
                    new Option(Mode.RELAY_STANDARD, 195, null, RELAYS),
                    new Option(Mode.HOME_EXPRESS, 995, null, List.of())),
            Retailer.UNIQLO, List.of(
                    new Option(Mode.STORE_PICKUP, 0, null, stores("Uniqlo")),
                    new Option(Mode.HOME_STANDARD, 595, 6000, List.of()),
                    new Option(Mode.RELAY_STANDARD, 395, 6000, RELAYS),
                    new Option(Mode.HOME_EXPRESS, 995, null, List.of())));

    private ShippingOffer() {}

    public static List<Option> options(Retailer retailer) {
        return OPTIONS.get(retailer);
    }

    static Optional<Option> option(Retailer retailer, Mode mode) {
        return options(retailer).stream().filter(o -> o.mode() == mode).findFirst();
    }

    private static List<PickupPoint> stores(String brand) {
        String key = brand.toLowerCase();
        return List.of(
                point(key + "-store-1", brand + " — Paris Centre", "1 rue de la Démo, 75001 Paris"),
                point(key + "-store-2", brand + " — Paris Rive Gauche", "20 boulevard Fictif, 75006 Paris"));
    }

    /** Identifiant stable, dérivé de la clé : il survit aux redémarrages et reste valide dans les paniers enregistrés. */
    private static PickupPoint point(String key, String name, String address) {
        return new PickupPoint(UUID.nameUUIDFromBytes(("skim-pickup-" + key).getBytes(StandardCharsets.UTF_8)), name, address);
    }
}
