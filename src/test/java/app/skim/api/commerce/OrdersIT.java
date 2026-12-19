package app.skim.api.commerce;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.catalog.Availability;
import app.skim.api.catalog.CatalogImport;
import app.skim.api.catalog.Product;
import app.skim.api.catalog.ProductDraft;
import app.skim.api.catalog.ProductGender;
import app.skim.api.catalog.Retailer;
import app.skim.api.shared.Category;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.JsonNode;

/** Commandes (ADR 0024) : paiement fictif du panier, suivi par enseigne par un administrateur, isolement. */
class OrdersIT extends IntegrationTest {

    private static final String ORDERS = "/api/v1/orders";
    private static final String ADMIN = "/api/v1/admin/orders";
    private static final Map<String, Object> ADDRESS = Map.of("fullName", "Rose Martin", "line1", "10 rue de la Paix",
            "postalCode", "75002", "city", "Paris");

    @Autowired
    private CatalogImport catalog;

    @Test
    void payingTurnsTheCartIntoAnOrderAndEmptiesIt() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        String ref = "order-" + UUID.randomUUID();
        UUID top = catalog.upsert(draft(ref, 2999, "M"));
        UUID shirt = products().product("Chemise").retailer(Retailer.ZARA).price(1999).create();
        addToCart(rose, top, "M");
        addToCart(rose, shirt, "M");
        shipping(rose, "ZARA", "STORE_PICKUP");

        ApiResponse placed = rose.client().post(ORDERS).json(Map.of("address", ADDRESS)).send();
        assertThat(placed.status()).as(placed.body()).isEqualTo(201);
        JsonNode order = placed.json();
        assertThat(order.path("number").asString()).matches("SK-\\d{6}-\\d{5}");
        assertThat(order.path("status").asString()).isEqualTo("PAID");
        assertThat(order.path("total").asInt()).isEqualTo(2999 + 1999 + 449 + 0 + 499);
        assertThat(order.path("address").path("city").asString()).isEqualTo("Paris");
        JsonNode asos = order.path("groups").get(0);
        assertThat(asos.path("retailer").asString()).isEqualTo("ASOS");
        assertThat(asos.path("status").asString()).isEqualTo("TO_PLACE");
        assertThat(asos.path("pickupPoint").isNull()).isTrue();
        assertThat(asos.path("lines").get(0).path("price").asInt()).isEqualTo(2999);
        JsonNode zara = order.path("groups").get(1);
        assertThat(zara.path("shippingMode").asString()).isEqualTo("STORE_PICKUP");
        assertThat(zara.path("pickupPoint").path("name").asString()).startsWith("Zara");

        // Panier vidé ; la commande garde le prix payé quand l'article change ensuite.
        assertThat(rose.client().get("/api/v1/cart").send().json().path("itemCount").asInt()).isZero();
        catalog.upsert(draft(ref, 3999, "M"));
        String id = order.path("id").asString();
        JsonNode reread = rose.client().get(ORDERS + "/" + id).send().json();
        assertThat(reread.path("groups").get(0).path("lines").get(0).path("price").asInt()).isEqualTo(2999);
        assertThat(ids(rose.client().get(ORDERS).send().json())).containsExactly(id);

        ApiResponse empty = rose.client().post(ORDERS).json(Map.of("address", ADDRESS)).send();
        assertThat(empty.status()).isEqualTo(409);
        assertThat(empty.problemCode()).isEqualTo("CART_EMPTY");
    }

    @Test
    void aSizeThatBecameUnavailableBlocksPaymentAndTheCartIsKept() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        String ref = "order-" + UUID.randomUUID();
        UUID top = catalog.upsert(draft(ref, 2999, "M"));
        addToCart(rose, top, "M");
        catalog.upsert(draft(ref, 2999, "-M"));

        ApiResponse refused = rose.client().post(ORDERS).json(Map.of("address", ADDRESS)).send();
        assertThat(refused.status()).isEqualTo(409);
        assertThat(refused.problemCode()).isEqualTo("SIZE_UNAVAILABLE");
        assertThat(rose.client().get("/api/v1/cart").send().json().path("itemCount").asInt()).isEqualTo(1);

        Map<String, Object> badAddress = new HashMap<>(ADDRESS);
        badAddress.put("postalCode", "750");
        assertThat(rose.client().post(ORDERS).json(Map.of("address", badAddress)).send().status()).isEqualTo(400);
    }

    @Test
    void anAdminPlacesShipsAndDeliversEachRetailerInTurn() {
        CurationWorld w = curationWorld();
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        String id = order(rose, Retailer.ASOS, Retailer.ZARA);
        String asos = ADMIN + "/" + id + "/retailers/ASOS";

        ApiResponse seen = w.admin().client().get(ADMIN + "/" + id).send();
        assertThat(seen.status()).as(seen.body()).isEqualTo(200);
        assertThat(seen.json().path("customer").path("firstName").asString()).isEqualTo("Rose");
        assertThat(seen.json().path("customer").path("plan").asString()).isEqualTo("FREE");
        assertThat(seen.json().path("deadlineState").asString()).isEqualTo("OK");
        assertThat(seen.body()).doesNotContain(rose.email());
        assertThat(ids(w.admin().client().get(ADMIN + "?size=100").send().json())).contains(id);

        // Une étape après l'autre : livrer ou expédier avant d'avoir commandé est refusé.
        assertThat(w.admin().client().put(asos + "/delivery").send().problemCode()).isEqualTo("INVALID_TRANSITION");
        assertThat(w.admin().client().put(asos + "/shipment").send().problemCode()).isEqualTo("INVALID_TRANSITION");
        assertThat(w.admin().client().put(asos + "/placement").json(Map.of("retailerOrderNumber", "  ")).send().status())
                .isEqualTo(400);
        JsonNode placed = w.admin().client().put(asos + "/placement").json(Map.of("retailerOrderNumber", " ASOS-77 ")).send().json();
        JsonNode asosOrder = placed.path("retailerOrders").get(0);
        assertThat(asosOrder.path("status").asString()).isEqualTo("PLACED");
        assertThat(asosOrder.path("retailerOrderNumber").asString()).isEqualTo("ASOS-77");
        assertThat(asosOrder.path("placedBy").asString()).isEqualTo(w.admin().firstName());
        assertThat(placed.path("status").asString()).isEqualTo("TO_PLACE");
        assertThat(w.admin().client().put(asos + "/placement").json(Map.of("retailerOrderNumber", "X")).send().problemCode())
                .isEqualTo("INVALID_TRANSITION");
        assertThat(rose.client().get(ORDERS + "/" + id).send().json().path("status").asString()).isEqualTo("PAID");

        JsonNode allPlaced = w.admin().client().put(ADMIN + "/" + id + "/retailers/ZARA/placement")
                .json(Map.of("retailerOrderNumber", "Z-1")).send().json();
        assertThat(allPlaced.path("deadlineState").isNull()).isTrue();
        assertThat(rose.client().get(ORDERS + "/" + id).send().json().path("status").asString()).isEqualTo("PLACED_WITH_RETAILERS");

        assertThat(w.admin().client().put(asos + "/shipment").send().json().path("retailerOrders").get(0).path("shippedAt").isNull())
                .isFalse();
        JsonNode delivered = w.admin().client().put(asos + "/delivery").send().json();
        assertThat(delivered.path("retailerOrders").get(0).path("status").asString()).isEqualTo("DELIVERED");
        assertThat(delivered.path("status").asString()).isEqualTo("PLACED");

        // Enseigne absente de la commande, commande inconnue : 404.
        assertThat(w.admin().client().put(ADMIN + "/" + id + "/retailers/UNIQLO/shipment").send().status()).isEqualTo(404);
        assertThat(w.admin().client().put(ADMIN + "/" + UUID.randomUUID() + "/retailers/ASOS/shipment").send().status())
                .isEqualTo(404);
    }

    @Test
    void ordersAreReachableOnlyByTheirAuthorAndByAdmins() {
        CurationWorld w = curationWorld();
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        String id = order(rose, Retailer.ASOS);

        // Un autre abonné, même avec l'identifiant : 404, et sa liste ne contient pas la commande.
        assertThat(w.ines().client().get(ORDERS + "/" + id).send().status()).isEqualTo(404);
        assertThat(ids(w.ines().client().get(ORDERS).send().json())).doesNotContain(id);

        // Curateur et abonné n'ont pas accès à l'administration ; l'équipe n'a pas de commandes.
        assertThat(w.lea().client().get(ADMIN).send().status()).isEqualTo(403);
        assertThat(w.lea().client().get(ADMIN + "/" + id).send().status()).isEqualTo(403);
        assertThat(rose.client().get(ADMIN).send().status()).isEqualTo(403);
        assertThat(rose.client().put(ADMIN + "/" + id + "/retailers/ASOS/shipment").send().status()).isEqualTo(403);
        assertThat(w.lea().client().get(ORDERS).send().status()).isEqualTo(403);

        // Sans session : 401 ; sans jeton CSRF : 403.
        assertThat(newClient().get(ORDERS).send().status()).isEqualTo(401);
        addToCart(rose, products().product("Pull").create(), "M");
        assertThat(rose.client().post(ORDERS).json(Map.of("address", ADDRESS)).withoutCsrf().send().status()).isEqualTo(403);
        assertThat(w.admin().client().put(ADMIN + "/" + id + "/retailers/ASOS/placement")
                .json(Map.of("retailerOrderNumber", "A-1")).withoutCsrf().send().status()).isEqualTo(403);
    }

    /** Commande d'un article par enseigne donnée. */
    private String order(TestUser user, Retailer... retailers) {
        for (Retailer retailer : retailers) {
            addToCart(user, products().product("Article").retailer(retailer).create(), "M");
        }
        ApiResponse placed = user.client().post(ORDERS).json(Map.of("address", ADDRESS)).send();
        assertThat(placed.status()).as(placed.body()).isEqualTo(201);
        return placed.json().path("id").asString();
    }

    private static void addToCart(TestUser user, UUID productId, String size) {
        ApiResponse added = user.client().post("/api/v1/cart/lines")
                .json(Map.of("productId", productId, "size", size, "source", "CATALOG")).send();
        assertThat(added.status()).as(added.body()).isEqualTo(201);
    }

    private static void shipping(TestUser user, String retailer, String mode) {
        assertThat(user.client().put("/api/v1/cart/shipping/" + retailer).json(Map.of("mode", mode)).send().status()).isEqualTo(200);
    }

    /** Article ASOS de référence fixe, pour le modifier ensuite (prix, disponibilité) ; « -M » : M indisponible. */
    private static ProductDraft draft(String ref, int price, String size) {
        Availability availability = size.startsWith("-") ? Availability.UNAVAILABLE : Availability.AVAILABLE;
        return new ProductDraft(Retailer.ASOS, ref, "ASOS DESIGN", "Top " + ref, Category.TOPS, ProductGender.UNISEX, Set.of(),
                price, "/mock/products/test.svg", "https://www.asos.com/fr/",
                List.of(new Product.Variant(size.replace("-", ""), availability)), true, Instant.now());
    }

    private static List<String> ids(JsonNode page) {
        return StreamSupport.stream(page.path("items").spliterator(), false).map(o -> o.path("id").asString()).toList();
    }
}
