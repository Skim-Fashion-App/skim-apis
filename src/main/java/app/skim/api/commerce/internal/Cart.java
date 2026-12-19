package app.skim.api.commerce.internal;

import app.skim.api.catalog.Product;
import app.skim.api.catalog.Retailer;
import java.util.List;
import java.util.UUID;

/** Panier calculé : groupes par enseigne, livraison retenue, frais et total, en centimes. */
public record Cart(List<Group> groups, int itemCount, int maxItems, int itemsSubtotal, int shippingTotal, int serviceFee,
        boolean serviceFeeWaived, int total) {

    public record Line(UUID id, Product product, String size, String source) {}

    public record Group(Retailer retailer, List<Line> lines, int subtotal, List<ShippingOffer.Option> options,
            ShippingOffer.Option selected, UUID selectedPickupPointId, int shippingCost, Integer remainingForFreeShipping) {}
}
