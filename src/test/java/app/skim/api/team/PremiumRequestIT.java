package app.skim.api.team;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/** Demande de Premium : envoyée par l'abonné, acceptée ou refusée par un administrateur (ADR 0019). */
class PremiumRequestIT extends IntegrationTest {

    private static final String MINE = "/api/v1/me/premium-request";
    private static final String PENDING = "/api/v1/admin/premium-requests?size=100";

    @Test
    void aSubscriberSendsOneRequestOnly() {
        TestUser rose = newSubscriber("Rose");
        assertThat(rose.client().get(MINE).send().status()).isEqualTo(204);

        ApiResponse sent = rose.client().put(MINE).send();
        assertThat(sent.status()).as(sent.body()).isEqualTo(200);
        assertThat(sent.json().path("status").asString()).isEqualTo("PENDING");
        assertThat(sent.json().path("decidedAt").isNull()).isTrue();

        // Idempotent : un second envoi renvoie la même demande.
        ApiResponse again = rose.client().put(MINE).send();
        assertThat(again.json().path("id").asString()).isEqualTo(sent.json().path("id").asString());
        assertThat(rose.client().get(MINE).send().json().path("id").asString()).isEqualTo(sent.json().path("id").asString());
    }

    @Test
    void grantingPremiumClosesTheRequest() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser theo = newSubscriber("Theo");
        String id = theo.client().put(MINE).send().json().path("id").asString();

        JsonNode listed = find(admin.client().get(PENDING).send(), id);
        assertThat(listed.path("subscriberId").asString()).isEqualTo(theo.id().toString());
        assertThat(listed.path("email").asString()).isEqualTo(theo.email());
        assertThat(listed.path("firstName").asString()).isEqualTo("Theo");

        makePremium(admin, theo);

        JsonNode granted = theo.client().get(MINE).send().json();
        assertThat(granted.path("status").asString()).isEqualTo("GRANTED");
        assertThat(granted.path("decidedAt").isNull()).isFalse();
        assertThat(ids(admin.client().get(PENDING).send())).doesNotContain(id);

        ApiResponse premiumAgain = theo.client().put(MINE).send();
        assertThat(premiumAgain.status()).isEqualTo(409);
        assertThat(premiumAgain.problemCode()).isEqualTo("ALREADY_PREMIUM");

        ApiResponse refuseGranted = admin.client().put(refusal(id)).send();
        assertThat(refuseGranted.status()).isEqualTo(409);
        assertThat(refuseGranted.problemCode()).isEqualTo("PREMIUM_REQUEST_CLOSED");
    }

    @Test
    void anAdminRefusesARequestAndTheSubscriberMayAskAgain() {
        TestUser admin = newStaff(UserRole.ADMIN, "Axel");
        TestUser lina = newSubscriber("Lina");
        String id = lina.client().put(MINE).send().json().path("id").asString();

        ApiResponse refused = admin.client().put(refusal(id)).send();
        assertThat(refused.status()).as(refused.body()).isEqualTo(200);
        assertThat(refused.json().path("status").asString()).isEqualTo("REFUSED");
        assertThat(refused.json().path("email").asString()).isEqualTo(lina.email());
        // Idempotent.
        assertThat(admin.client().put(refusal(id)).send().json().path("decidedAt").asString())
                .isEqualTo(refused.json().path("decidedAt").asString());

        assertThat(lina.client().get(MINE).send().json().path("status").asString()).isEqualTo("REFUSED");
        assertThat(ids(admin.client().get(PENDING).send())).doesNotContain(id);
        assertThat(lina.client().get("/api/v1/me").send().json().path("plan").asString()).isEqualTo("FREE");

        ApiResponse newRequest = lina.client().put(MINE).send();
        assertThat(newRequest.json().path("status").asString()).isEqualTo("PENDING");
        assertThat(newRequest.json().path("id").asString()).isNotEqualTo(id);
        assertThat(lina.client().get(MINE).send().json().path("status").asString()).isEqualTo("PENDING");

        ApiResponse unknown = admin.client().put(refusal(UUID.randomUUID().toString())).send();
        assertThat(unknown.status()).isEqualTo(404);
        assertThat(unknown.problemCode()).isEqualTo("NOT_FOUND");
    }

    @Test
    void pendingRequestsAreListedOldestFirstAndPaginated() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        String first = newSubscriber("Ambre").client().put(MINE).send().json().path("id").asString();
        String second = newSubscriber("Yanis").client().put(MINE).send().json().path("id").asString();

        List<String> all = ids(admin.client().get(PENDING).send());
        assertThat(all).containsSubsequence(first, second);

        ApiResponse page = admin.client().get("/api/v1/admin/premium-requests?size=1").send();
        assertThat(page.json().path("items").size()).isEqualTo(1);
        assertThat(page.json().path("total").asLong()).isGreaterThanOrEqualTo(2);
        assertThat(admin.client().get("/api/v1/admin/premium-requests?size=101").send().status()).isEqualTo(400);
    }

    // ───── Sécurité ─────

    @Test
    void aSubscriberOnlySeesTheirOwnRequest() {
        TestUser rose = newSubscriber("Rose");
        TestUser paul = newSubscriber("Paul");
        rose.client().put(MINE).send();

        assertThat(paul.client().get(MINE).send().status()).isEqualTo(204);
        ApiResponse own = paul.client().put(MINE).send();
        assertThat(own.json().path("id").asString()).isNotEqualTo(rose.client().get(MINE).send().json().path("id").asString());
    }

    @Test
    void onlySubscribersRequestAndOnlyAdminsDecide() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser ines = newSubscriber("Ines");
        String id = ines.client().put(MINE).send().json().path("id").asString();

        // L'équipe n'a pas de forfait : la route de l'abonné lui est fermée.
        for (TestUser staff : List.of(admin, lea)) {
            assertThat(staff.client().get(MINE).send().status()).isEqualTo(403);
            assertThat(staff.client().put(MINE).send().status()).isEqualTo(403);
        }
        // La liste contient des e-mails : administrateurs seulement, ni l'abonné ni un curateur.
        for (TestUser user : List.of(lea, ines)) {
            ApiResponse list = user.client().get(PENDING).send();
            assertThat(list.status()).isEqualTo(403);
            assertThat(list.problemCode()).isEqualTo("FORBIDDEN");
            assertThat(user.client().put(refusal(id)).send().status()).isEqualTo(403);
        }
        assertThat(ines.client().get(MINE).send().json().path("status").asString()).isEqualTo("PENDING");

        assertThat(newClient().get(MINE).send().status()).isEqualTo(401);
        assertThat(newClient().get(PENDING).send().status()).isEqualTo(401);
    }

    @Test
    void writesRequireCsrf() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser ines = newSubscriber("Ines");

        ApiResponse request = ines.client().put(MINE).withoutCsrf().send();
        assertThat(request.status()).isEqualTo(403);
        assertThat(request.problemCode()).isEqualTo("CSRF_INVALID");
        assertThat(ines.client().get(MINE).send().status()).isEqualTo(204);

        String id = ines.client().put(MINE).send().json().path("id").asString();
        ApiResponse refusal = admin.client().put(refusal(id)).withoutCsrf().send();
        assertThat(refusal.status()).isEqualTo(403);
        assertThat(refusal.problemCode()).isEqualTo("CSRF_INVALID");
        assertThat(ines.client().get(MINE).send().json().path("status").asString()).isEqualTo("PENDING");
    }

    private static String refusal(String requestId) {
        return "/api/v1/admin/premium-requests/" + requestId + "/refusal";
    }

    private static List<String> ids(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return page.json().path("items").valueStream().map(r -> r.path("id").asString()).toList();
    }

    private static JsonNode find(ApiResponse page, String id) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return page.json().path("items").valueStream().filter(r -> r.path("id").asString().equals(id)).findFirst().orElseThrow();
    }
}
