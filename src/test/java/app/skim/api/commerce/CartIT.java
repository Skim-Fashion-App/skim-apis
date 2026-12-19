package app.skim.api.commerce;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.catalog.ProductGender;
import app.skim.api.catalog.Retailer;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.CurationWorld;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Panier de l'abonné (ADR 0023) : lignes, livraison par enseigne, frais de service, isolement. */
class CartIT extends IntegrationTest {

    private static final String CART = "/api/v1/cart";
    private static final String LINES = CART + "/lines";

    @Test
    void aSubscriberFillsTheCartAndPicksShippingPerRetailer() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        UUID top = product(Retailer.ASOS, 2999);
        UUID skirt = product(Retailer.ASOS, 2999);
        UUID shirt = product(Retailer.ZARA, 1999);

        ApiResponse empty = rose.client().get(CART).send();
        assertThat(empty.status()).as(empty.body()).isEqualTo(200);
        assertThat(empty.json().path("itemCount").asInt()).isZero();
        assertThat(empty.json().path("serviceFee").asInt()).isZero();
        assertThat(empty.json().path("maxItems").asInt()).isEqualTo(10);

        add(rose, shirt, "M");
        add(rose, top, "M");
        ApiResponse full = add(rose, skirt, "S");
        JsonNode cart = full.json();
        assertThat(full.status()).as(full.body()).isEqualTo(201);
        assertThat(retailers(cart)).containsExactly("ASOS", "ZARA");
        // ASOS : 59,98 € ≥ 45 € → livraison standard offerte ; ZARA : 2,95 €, jamais offerte.
        JsonNode asos = cart.path("groups").get(0);
        assertThat(asos.path("subtotal").asInt()).isEqualTo(5998);
        assertThat(asos.path("selectedMode").asString()).isEqualTo("HOME_STANDARD");
        assertThat(asos.path("shippingCost").asInt()).isZero();
        assertThat(asos.path("remainingForFreeShipping").asInt()).isZero();
        assertThat(cart.path("groups").get(1).path("remainingForFreeShipping").isNull()).isTrue();
        assertThat(cart.path("shippingTotal").asInt()).isEqualTo(295);
        assertThat(cart.path("serviceFee").asInt()).isEqualTo(499);
        assertThat(cart.path("serviceFeeWaived").asBoolean()).isFalse();
        assertThat(cart.path("total").asInt()).isEqualTo(5998 + 1999 + 295 + 499);

        // Retrait en magasin : sans point choisi, le premier ; puis le second, choisi.
        JsonNode pickup = shipping(rose, "ZARA", "STORE_PICKUP", null).json().path("groups").get(1);
        JsonNode stores = option(pickup, "STORE_PICKUP").path("pickupPoints");
        assertThat(pickup.path("selectedPickupPointId").asString()).isEqualTo(stores.get(0).path("id").asString());
        assertThat(pickup.path("shippingCost").asInt()).isZero();
        String secondStore = stores.get(1).path("id").asString();
        assertThat(shipping(rose, "ZARA", "STORE_PICKUP", secondStore).json().path("groups").get(1)
                .path("selectedPickupPointId").asString()).isEqualTo(secondStore);

        // Mode absent chez l'enseigne, point d'un autre mode, enseigne absente du panier.
        assertThat(shipping(rose, "ASOS", "STORE_PICKUP", null).status()).isEqualTo(400);
        assertThat(shipping(rose, "ASOS", "RELAY_STANDARD", secondStore).status()).isEqualTo(400);
        assertThat(shipping(rose, "UNIQLO", "HOME_STANDARD", null).status()).isEqualTo(404);

        // Retirer la dernière ligne ZARA efface son choix : de retour, la livraison standard est présélectionnée.
        String shirtLine = cart.path("groups").get(1).path("lines").get(0).path("id").asString();
        ApiResponse removed = rose.client().delete(LINES + "/" + shirtLine).send();
        assertThat(removed.status()).as(removed.body()).isEqualTo(200);
        assertThat(retailers(removed.json())).containsExactly("ASOS");
        assertThat(add(rose, shirt, "M").json().path("groups").get(1).path("selectedMode").asString()).isEqualTo("HOME_STANDARD");
    }

    @Test
    void premiumSubscribersDoNotPayTheServiceFee() {
        CurationWorld w = curationWorld();
        ApiResponse empty = w.ines().client().get(CART).send();
        assertThat(empty.json().path("serviceFeeWaived").asBoolean()).isFalse();

        JsonNode cart = add(w.ines(), product(Retailer.UNIQLO, 1500), "M").json();
        assertThat(cart.path("serviceFee").asInt()).isZero();
        assertThat(cart.path("serviceFeeWaived").asBoolean()).isTrue();
        assertThat(cart.path("total").asInt()).isEqualTo(1500 + 595);
    }

    @Test
    void addingFollowsTheCartRules() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        UUID scarce = products().product("Pull").sizes("S", "-M", "?L").create();
        UUID menOnly = products().product("Chemise").gender(ProductGender.MEN).create();

        assertThat(add(rose, scarce, "M").problemCode()).isEqualTo("SIZE_UNAVAILABLE");
        assertThat(add(rose, scarce, "L").problemCode()).isEqualTo("SIZE_UNAVAILABLE");
        assertThat(add(rose, scarce, "XXL").problemCode()).isEqualTo("SIZE_UNAVAILABLE");
        assertThat(add(rose, menOnly, "M").status()).isEqualTo(404);
        assertThat(add(rose, UUID.randomUUID(), "M").status()).isEqualTo(404);

        assertThat(add(rose, scarce, "S").status()).isEqualTo(201);
        ApiResponse twice = add(rose, scarce, "S");
        assertThat(twice.status()).isEqualTo(409);
        assertThat(twice.problemCode()).isEqualTo("ALREADY_IN_CART");

        for (int i = 1; i < 10; i++) {
            assertThat(add(rose, product(Retailer.ASOS, 1000), "M").status()).isEqualTo(201);
        }
        ApiResponse eleventh = add(rose, product(Retailer.ASOS, 1000), "M");
        assertThat(eleventh.status()).isEqualTo(409);
        assertThat(eleventh.problemCode()).isEqualTo("CART_FULL");
    }

    @Test
    void aLineWhoseProductIsNoLongerVisibleLeavesTheCart() {
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        UUID dress = products().product("Robe").gender(ProductGender.WOMEN).create();
        add(rose, dress, "M");

        // Profil passé en homme : la robe n'est plus visible, la ligne disparaît.
        ApiResponse morphology = rose.client().put("/api/v1/me/profile/morphology")
                .json(Map.of("gender", "MALE", "heightCm", 180, "weightKg", 75)).send();
        assertThat(morphology.status()).as(morphology.body()).isEqualTo(200);

        JsonNode cart = rose.client().get(CART).send().json();
        assertThat(cart.path("itemCount").asInt()).isZero();
        assertThat(cart.path("groups").size()).isZero();
    }

    @Test
    void eachSubscriberOnlyReachesTheirOwnCart() {
        CurationWorld w = curationWorld();
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        String line = add(rose, product(Retailer.ASOS, 2000), "M").json().path("groups").get(0).path("lines").get(0)
                .path("id").asString();

        // Un autre abonné, même avec l'identifiant de la ligne : 404, et son panier reste vide.
        assertThat(w.ines().client().delete(LINES + "/" + line).send().status()).isEqualTo(404);
        assertThat(w.ines().client().get(CART).send().json().path("itemCount").asInt()).isZero();
        assertThat(rose.client().get(CART).send().json().path("itemCount").asInt()).isEqualTo(1);

        // L'équipe n'a pas de panier ; sans session : 401 ; sans jeton CSRF : 403.
        assertThat(w.lea().client().get(CART).send().status()).isEqualTo(403);
        assertThat(newClient().get(CART).send().status()).isEqualTo(401);
        assertThat(rose.client().delete(LINES + "/" + line).withoutCsrf().send().status()).isEqualTo(403);
        assertThat(rose.client().get(CART).send().json().path("itemCount").asInt()).isEqualTo(1);
    }

    private UUID product(Retailer retailer, int price) {
        return products().product("Article").retailer(retailer).price(price).create();
    }

    private static ApiResponse add(TestUser user, UUID productId, String size) {
        return user.client().post(LINES).json(Map.of("productId", productId, "size", size, "source", "CATALOG")).send();
    }

    private static ApiResponse shipping(TestUser user, String retailer, String mode, String pickupPointId) {
        Map<String, Object> body = new HashMap<>();
        body.put("mode", mode);
        body.put("pickupPointId", pickupPointId);
        return user.client().put(CART + "/shipping/" + retailer).json(body).send();
    }

    private static List<String> retailers(JsonNode cart) {
        return StreamSupport.stream(cart.path("groups").spliterator(), false).map(g -> g.path("retailer").asString()).toList();
    }

    private static JsonNode option(JsonNode group, String mode) {
        return StreamSupport.stream(group.path("options").spliterator(), false)
                .filter(o -> o.path("mode").asString().equals(mode)).findFirst().orElseThrow();
    }
}
