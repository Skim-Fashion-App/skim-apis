package app.skim.api.dashboard;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.Quiz;
import app.skim.api.support.TestUser;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.UUID;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import tools.jackson.databind.JsonNode;

/**
 * Tableau de bord des administrateurs (ADR 0026). La base est partagée entre les tests : on compare les valeurs
 * avant et après les données créées par le test.
 */
class DashboardIT extends IntegrationTest {

    private static final String DASHBOARD = "/api/v1/admin/dashboard";

    @Autowired
    private JdbcClient jdbc;

    @Test
    void anAdminSeesSubscribersOrdersRevenueAndAlerts() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        JsonNode before = dashboard(admin);

        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());
        TestUser ines = newOnboardedSubscriber("Ines", Quiz.defaults());
        makePremium(admin, ines);

        // Commande de Rose (gratuite : frais de service), payée il y a 50 h et jamais commandée chez l'enseigne.
        JsonNode order = order(rose);
        jdbc.sql("update customer_order set created_at = now() - interval '50 hours' where id = ?")
                .param(UUID.fromString(order.path("id").asString())).update();
        // Demande sur occasion d'Inès, sans réponse.
        ApiResponse occasion = ines.client().post("/api/v1/occasions").json(Map.of("type", "WEDDING",
                "date", LocalDate.now(ZoneOffset.UTC).plusDays(10).toString(), "budget", 20000,
                "description", "Un mariage en extérieur.")).send();
        assertThat(occasion.status()).as(occasion.body()).isEqualTo(201);

        JsonNode after = dashboard(admin);
        assertThat(delta(before, after, "users", "total")).isEqualTo(2);
        assertThat(delta(before, after, "users", "free")).isEqualTo(1);
        assertThat(delta(before, after, "users", "premium")).isEqualTo(1);
        assertThat(delta(before, after, "orders", "total")).isEqualTo(1);
        assertThat(delta(before, after, "orders", "toPlace")).isEqualTo(1);
        assertThat(delta(before, after, "orders", "late")).isEqualTo(1);
        assertThat(delta(before, after, "revenue", "monthlyRecurring")).isEqualTo(1999);
        assertThat(delta(before, after, "revenue", "serviceFees")).isEqualTo(499);
        assertThat(after.path("orderVolume").asInt() - before.path("orderVolume").asInt())
                .isEqualTo(order.path("total").asInt() - order.path("serviceFee").asInt());

        JsonNode thisWeek = after.path("growth").get(7);
        assertThat(after.path("growth").size()).isEqualTo(8);
        assertThat(thisWeek.path("newFree").asInt() - before.path("growth").get(7).path("newFree").asInt()).isEqualTo(1);
        assertThat(thisWeek.path("newPremium").asInt() - before.path("growth").get(7).path("newPremium").asInt()).isEqualTo(1);

        JsonNode late = alert(after, order.path("id").asString());
        assertThat(late.path("type").asString()).isEqualTo("ORDER_LATE");
        assertThat(late.path("subject").asString()).isEqualTo(order.path("number").asString());
        JsonNode pending = alert(after, occasion.json().path("id").asString());
        assertThat(pending.path("type").asString()).isEqualTo("OCCASION_PENDING");
        assertThat(pending.path("subject").asString()).isEqualTo("Ines");
        // Priorité : les commandes en retard avant les demandes en attente.
        assertThat(after.path("alerts").get(0).path("type").asString()).isEqualTo("ORDER_LATE");
    }

    @Test
    void onlyAdminsSeeTheDashboard() {
        TestUser curator = newStaff(UserRole.CURATOR, "Lea");
        TestUser rose = newOnboardedSubscriber("Rose", Quiz.defaults());

        assertThat(curator.client().get(DASHBOARD).send().status()).isEqualTo(403);
        assertThat(rose.client().get(DASHBOARD).send().status()).isEqualTo(403);
        assertThat(newClient().get(DASHBOARD).send().status()).isEqualTo(401);
    }

    private static JsonNode dashboard(TestUser admin) {
        ApiResponse response = admin.client().get(DASHBOARD).send();
        assertThat(response.status()).as(response.body()).isEqualTo(200);
        return response.json();
    }

    private static int delta(JsonNode before, JsonNode after, String group, String field) {
        return after.path(group).path(field).asInt() - before.path(group).path(field).asInt();
    }

    private static JsonNode alert(JsonNode dashboard, String refId) {
        return StreamSupport.stream(dashboard.path("alerts").spliterator(), false)
                .filter(a -> a.path("refId").asString().equals(refId)).findFirst().orElseThrow();
    }

    private JsonNode order(TestUser user) {
        UUID product = products().product("Article").create();
        ApiResponse added = user.client().post("/api/v1/cart/lines")
                .json(Map.of("productId", product, "size", "M", "source", "CATALOG")).send();
        assertThat(added.status()).as(added.body()).isEqualTo(201);
        ApiResponse placed = user.client().post("/api/v1/orders").json(Map.of("address",
                Map.of("fullName", "Rose Martin", "line1", "10 rue de la Paix", "postalCode", "75002", "city", "Paris"))).send();
        assertThat(placed.status()).as(placed.body()).isEqualTo(201);
        return placed.json();
    }
}
