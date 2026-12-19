package app.skim.api.commerce.internal;

import app.skim.api.catalog.Retailer;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/** Commande : panier figé au paiement, puis une commande par enseigne, suivie par un administrateur (ADR 0024). */
public record Order(UUID id, String number, UUID subscriberId, Instant createdAt, int itemsSubtotal, int shippingTotal,
        int serviceFee, int total, Address address, List<RetailerOrder> retailerOrders) {

    /** Engagement : chaque enseigne est commandée dans les 48 h qui suivent le paiement. */
    static final Duration PLACE_DELAY = Duration.ofHours(48);

    public enum Status { TO_PLACE, PLACED, SHIPPED, DELIVERED }

    public record Address(String fullName, String line1, String line2, String postalCode, String city) {}

    public record Line(UUID id, UUID productId, String brand, String name, String imageUrl, int price, String size) {}

    public record RetailerOrder(Retailer retailer, List<Line> lines, int subtotal, ShippingOffer.Mode shippingMode,
            ShippingOffer.PickupPoint pickupPoint, int shippingCost, Status status, String retailerOrderNumber,
            Instant placedAt, String placedBy, Instant shippedAt, Instant deliveredAt) {}

    /** Étape de l'enseigne la moins avancée. */
    public Status status() {
        return retailerOrders.stream().map(RetailerOrder::status).min(Comparator.naturalOrder()).orElseThrow();
    }

    public Instant placeDeadline() {
        return createdAt.plus(PLACE_DELAY);
    }
}
