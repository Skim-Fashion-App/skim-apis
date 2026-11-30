package app.skim.api.catalog;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.shared.Category;
import app.skim.api.shared.GarmentType;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Products;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Catalogue vu par l'abonné, filtré sur son profil (ADR 0012). */
class CatalogIT extends IntegrationTest {

    /** Abonnée en S/M, pointures 38-39. */
    private TestUser ines() {
        return newOnboardedSubscriber("Ines", Quiz.defaults().sizes(List.of("S", "M"), List.of("S", "M"), List.of(38, 39)));
    }

    @Test
    void listIsFilteredOnTheSubscriberSizesByDefault() {
        Products products = products();
        UUID inMySize = products.product("Pull").sizes("XS", "-S", "M").create();
        UUID notInMySize = products.product("Chemise").sizes("XS", "-S", "-M", "L").create();
        UUID shoesInMySize = products.product("Baskets").category(Category.SHOES).sizes("37", "38").create();
        UUID shoesNotInMySize = products.product("Bottines").category(Category.SHOES).sizes("38-x", "-38", "40").create();
        UUID accessoryInStock = products.product("Bonnet").category(Category.ACCESSORIES).create();
        UUID accessoryOutOfStock = products.product("Ceinture").category(Category.ACCESSORIES).sizes("-TU").create();

        ApiResponse page = ines().client().get("/api/v1/catalog/products?q=" + products.token()).send();

        assertThat(ids(page)).containsExactlyInAnyOrder(inMySize, shoesInMySize, accessoryInStock)
                .doesNotContain(notInMySize, shoesNotInMySize, accessoryOutOfStock);
        assertThat(page.json().path("items").valueStream().allMatch(p -> p.path("availableInProfileSizes").asBoolean())).isTrue();
    }

    @Test
    void profileSizesFirstListsEverythingWithAvailableItemsFirst() {
        Products products = products();
        Instant now = Instant.now();
        UUID unavailableButNewest = products.product("Veste").sizes("-S", "-M").publishedAt(now).create();
        UUID available = products.product("Top").sizes("S").publishedAt(now.minus(1, ChronoUnit.DAYS)).create();

        ApiResponse page = ines().client()
                .get("/api/v1/catalog/products?sizeFilter=PROFILE_SIZES_FIRST&q=" + products.token()).send();

        assertThat(ids(page)).containsExactly(available, unavailableButNewest);
        assertThat(page.json().path("items").get(1).path("availableInProfileSizes").asBoolean()).isFalse();
    }

    @Test
    void visibilityFollowsTheProfileGender() {
        Products products = products();
        UUID women = products.product("Robe").category(Category.DRESSES).gender(ProductGender.WOMEN).create();
        UUID men = products.product("Blazer").gender(ProductGender.MEN).create();
        UUID unisex = products.product("Sweat").create();

        assertThat(ids(ines().client().get("/api/v1/catalog/products?q=" + products.token()).send()))
                .containsExactlyInAnyOrder(women, unisex);

        TestUser malik = newOnboardedSubscriber("Malik", Quiz.defaults().gender("MALE").sizes(List.of("S", "M"), List.of("M"), List.of(43)));
        assertThat(ids(malik.client().get("/api/v1/catalog/products?q=" + products.token()).send()))
                .containsExactlyInAnyOrder(men, unisex);
        assertThat(malik.client().get("/api/v1/catalog/categories").send().json().valueStream().map(JsonNode::asString))
                .containsExactly("TOPS", "BOTTOMS", "SHOES", "ACCESSORIES");
        assertThat(malik.client().get("/api/v1/catalog/products/" + women).send().status()).isEqualTo(404);
    }

    @Test
    void searchIgnoresCaseAndAccentsAndRequiresEveryWord() {
        Products products = products();
        UUID scarf = products.product("Écharpe en laine mélangée").category(Category.ACCESSORIES).brand("Weekday").create();
        products.product("Écharpe en coton").category(Category.ACCESSORIES).brand("Uniqlo").create();
        TestUser ines = ines();

        assertThat(ids(ines.client().get("/api/v1/catalog/products?q=ECHARPE%20LAINE%20" + products.token()).send()))
                .containsExactly(scarf);
        assertThat(ids(ines.client().get("/api/v1/catalog/products?q=melangee%20weekday%20" + products.token()).send()))
                .containsExactly(scarf);
    }

    @Test
    void likeWildcardsTypedByTheUserAreLiteral() {
        Products products = products();
        UUID percent = products.product("T-shirt 100% coton").create();
        products.product("T-shirt 1000 coton").create();
        assertThat(ids(ines().client().get("/api/v1/catalog/products?q=100%25%20" + products.token()).send()))
                .containsExactly(percent);
        assertThat(ids(ines().client().get("/api/v1/catalog/products?q=10_%20" + products.token()).send())).isEmpty();
    }

    @Test
    void brandRetailerCategoryAndPriceFilters() {
        Products products = products();
        UUID cheapZara = products.product("Débardeur").retailer(Retailer.ZARA).brand("Zara").price(1295).create();
        UUID cos = products.product("Pull").brand("COS").price(4900).create();
        products.product("Manteau").brand("Weekday").price(12900).create();
        UUID jeans = products.product("Jean").category(Category.BOTTOMS).brand("Weekday").price(3999).create();
        TestUser ines = ines();
        String q = "&q=" + products.token();

        assertThat(ids(ines.client().get("/api/v1/catalog/products?brand=zara&brand=COS" + q).send()))
                .containsExactlyInAnyOrder(cheapZara, cos);
        assertThat(ids(ines.client().get("/api/v1/catalog/products?retailer=ZARA" + q).send())).containsExactly(cheapZara);
        assertThat(ids(ines.client().get("/api/v1/catalog/products?category=BOTTOMS" + q).send())).containsExactly(jeans);
        assertThat(ids(ines.client().get("/api/v1/catalog/products?minPrice=2000&maxPrice=5000" + q).send()))
                .containsExactlyInAnyOrder(cos, jeans);
    }

    @Test
    void paginationAndNewestSort() {
        Products products = products();
        Instant now = Instant.now();
        UUID newest = products.product("Un").publishedAt(now).create();
        UUID middle = products.product("Deux").publishedAt(now.minus(1, ChronoUnit.HOURS)).create();
        UUID oldest = products.product("Trois").publishedAt(now.minus(2, ChronoUnit.HOURS)).create();
        TestUser ines = ines();

        ApiResponse first = ines.client().get("/api/v1/catalog/products?sort=NEWEST&size=2&q=" + products.token()).send();
        assertThat(ids(first)).containsExactly(newest, middle);
        assertThat(first.json().path("total").asLong()).isEqualTo(3);
        assertThat(first.json().path("size").asInt()).isEqualTo(2);
        ApiResponse second = ines.client().get("/api/v1/catalog/products?sort=NEWEST&size=2&page=1&q=" + products.token()).send();
        assertThat(ids(second)).containsExactly(oldest);
        assertThat(second.json().path("page").asInt()).isEqualTo(1);

        assertThat(ines.client().get("/api/v1/catalog/products?size=101").send().status()).isEqualTo(400);
        ApiResponse badFilter = ines.client().get("/api/v1/catalog/products?sizeFilter=ALL").send();
        assertThat(badFilter.status()).isEqualTo(400);
        assertThat(badFilter.problemCode()).isEqualTo("INVALID_INPUT");
    }

    @Test
    void facetsReflectVisibleProductsAndAppliedSizes() {
        Products products = products();
        products.product("Robe facette").category(Category.DRESSES).brand("Marque " + products.token()).price(10).create();
        ApiResponse facets = ines().client().get("/api/v1/catalog/facets?category=DRESSES").send();

        assertThat(facets.json().path("brands").valueStream().map(JsonNode::asString)).contains("Marque " + products.token());
        assertThat(facets.json().path("priceRange").path("min").asInt()).isLessThanOrEqualTo(10);
        assertThat(facets.json().path("categories").size()).isEqualTo(6);
        assertThat(facets.json().path("appliedSizes").path("shoes").valueStream().map(JsonNode::asString)).containsExactly("38", "39");
    }

    @Test
    void productSheetShowsAvailabilityPerSize() {
        Products products = products();
        UUID id = products.product("Chemise lin").garments(GarmentType.HOODIE).sizes("XS", "-S", "?M", "L").create();
        ApiResponse sheet = ines().client().get("/api/v1/catalog/products/" + id).send();

        assertThat(sheet.status()).isEqualTo(200);
        JsonNode variants = sheet.json().path("variants");
        assertThat(variants.valueStream().map(v -> v.path("size").asString() + ":" + v.path("availability").asString()))
                .containsExactly("XS:AVAILABLE", "S:UNAVAILABLE", "M:UNKNOWN", "L:AVAILABLE");
        assertThat(sheet.json().path("profileSizes").valueStream().map(JsonNode::asString)).containsExactly("S", "M");
        assertThat(sheet.json().path("availableInProfileSizes").asBoolean()).isFalse();
        assertThat(sheet.json().path("garmentTypes").get(0).asString()).isEqualTo("HOODIE");
        assertThat(sheet.json().path("tryOnEligible").asBoolean()).isTrue();
    }

    @Test
    void unknownProductIs404() {
        ApiResponse response = ines().client().get("/api/v1/catalog/products/" + UUID.randomUUID()).send();
        assertThat(response.status()).isEqualTo(404);
        assertThat(response.problemCode()).isEqualTo("NOT_FOUND");
    }

    @Test
    void withoutSizesInTheProfileNothingIsFilteredOnSize() {
        Products products = products();
        UUID top = products.product("Top").sizes("-S", "-M").create();
        TestUser fresh = newSubscriber("Zoe");
        assertThat(ids(fresh.client().get("/api/v1/catalog/products?q=" + products.token()).send())).containsExactly(top);
    }

    @Test
    void catalogIsForSubscribersOnly() {
        assertThat(newClient().get("/api/v1/catalog/products").send().status()).isEqualTo(401);
        ApiResponse curator = newStaff(UserRole.CURATOR, "Lea").client().get("/api/v1/catalog/products").send();
        assertThat(curator.status()).isEqualTo(403);
    }

    private static List<UUID> ids(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return page.json().path("items").valueStream().map(p -> UUID.fromString(p.path("id").asString())).toList();
    }
}
