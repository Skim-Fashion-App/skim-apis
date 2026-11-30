package app.skim.api.team;

import static app.skim.api.support.RecordingEmailSender.linkIn;
import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.identity.UserRole;
import app.skim.api.support.ApiResponse;
import app.skim.api.support.IntegrationTest;
import app.skim.api.support.TestUser;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;

/** Administration : forfait, attribution des abonnés aux curateurs, comptes de l'équipe (ADR 0005, 0009, 0010). */
class TeamIT extends IntegrationTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void anAdminGrantsPremium() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser ines = newSubscriber("Ines");
        ApiResponse updated = admin.client().put("/api/v1/admin/subscribers/" + ines.id() + "/subscription")
                .json(Map.of("plan", "PREMIUM", "isTester", true)).send();

        assertThat(updated.status()).isEqualTo(200);
        assertThat(updated.json().path("plan").asString()).isEqualTo("PREMIUM");
        assertThat(updated.json().path("isTester").asBoolean()).isTrue();
        assertThat(updated.json().path("email").asString()).isEqualTo(ines.email());
        assertThat(ines.client().get("/api/v1/me").send().json().path("plan").asString()).isEqualTo("PREMIUM");
    }

    @Test
    void testerStatusRequiresPremium() {
        TestUser admin = newStaff(UserRole.ADMIN, "Axel");
        ApiResponse response = admin.client().put("/api/v1/admin/subscribers/" + newSubscriber("Lina").id() + "/subscription")
                .json(Map.of("plan", "FREE", "isTester", true)).send();
        assertThat(response.status()).isEqualTo(400);
        assertThat(response.problemCode()).isEqualTo("INVALID_INPUT");
    }

    @Test
    void subscriptionOfAStaffAccountOrUnknownIdIs404() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser curator = newStaff(UserRole.CURATOR, "Lea");
        Map<String, Object> premium = Map.of("plan", "PREMIUM", "isTester", false);
        assertThat(admin.client().put("/api/v1/admin/subscribers/" + curator.id() + "/subscription").json(premium).send().status())
                .isEqualTo(404);
        assertThat(admin.client().put("/api/v1/admin/subscribers/" + UUID.randomUUID() + "/subscription").json(premium).send().status())
                .isEqualTo(404);
    }

    @Test
    void assignReassignAndUnassignAPremiumSubscriber() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser sacha = newStaff(UserRole.CURATOR, "Sacha");
        TestUser malik = newSubscriber("Malik");
        makePremium(admin, malik);

        ApiResponse assigned = admin.client().put("/api/v1/admin/subscribers/" + malik.id() + "/curator")
                .json(Map.of("curatorId", lea.id())).send();
        assertThat(assigned.json().path("curatorName").asString()).isEqualTo("Lea");

        ApiResponse reassigned = admin.client().put("/api/v1/admin/subscribers/" + malik.id() + "/curator")
                .json(Map.of("curatorId", sacha.id())).send();
        assertThat(reassigned.json().path("curatorId").asString()).isEqualTo(sacha.id().toString());

        Map<String, Object> none = new HashMap<>();
        none.put("curatorId", null);
        ApiResponse unassigned = admin.client().put("/api/v1/admin/subscribers/" + malik.id() + "/curator").json(none).send();
        assertThat(unassigned.json().path("curatorId").isNull()).isTrue();

        assertThat(jdbc.queryForObject("select count(*) from curator_assignment_event where subscriber_id = ?", Integer.class, malik.id()))
                .isEqualTo(3);
    }

    @Test
    void onlyPremiumSubscribersAndRealCuratorsCanBeAssigned() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser free = newSubscriber("Theo");
        TestUser premium = newSubscriber("Nora");
        makePremium(admin, premium);

        ApiResponse freeAssign = admin.client().put("/api/v1/admin/subscribers/" + free.id() + "/curator")
                .json(Map.of("curatorId", lea.id())).send();
        assertThat(freeAssign.status()).isEqualTo(404);

        ApiResponse notACurator = admin.client().put("/api/v1/admin/subscribers/" + premium.id() + "/curator")
                .json(Map.of("curatorId", admin.id())).send();
        assertThat(notACurator.status()).isEqualTo(400);
        assertThat(notACurator.problemCode()).isEqualTo("INVALID_CURATOR");
    }

    @Test
    void downgradingToFreeRemovesTheAssignment() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser jeanne = newSubscriber("Jeanne");
        makePremium(admin, jeanne);
        assignCurator(admin, jeanne, lea);

        ApiResponse downgraded = admin.client().put("/api/v1/admin/subscribers/" + jeanne.id() + "/subscription")
                .json(Map.of("plan", "FREE", "isTester", false)).send();
        assertThat(downgraded.json().path("curatorId").isNull()).isTrue();
        assertThat(downgraded.json().path("plan").asString()).isEqualTo("FREE");
    }

    @Test
    void subscriberListFiltersAndShowsEmailsToAdminsOnly() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser hugo = newSubscriber("Hugo");
        TestUser leonie = newSubscriber("Leonie");
        TestUser free = newSubscriber("Rose");
        makePremium(admin, hugo);
        makePremium(admin, leonie);
        assignCurator(admin, hugo, lea);

        assertThat(emails(admin.client().get("/api/v1/admin/subscribers?q=" + hugo.email()).send())).containsExactly(hugo.email());
        assertThat(ids(admin.client().get("/api/v1/admin/subscribers?curatorId=" + lea.id()).send())).containsExactly(hugo.id());
        assertThat(ids(admin.client().get("/api/v1/admin/subscribers?unassigned=true&size=100").send()))
                .contains(leonie.id()).doesNotContain(hugo.id(), free.id());
        assertThat(ids(admin.client().get("/api/v1/admin/subscribers?plan=FREE&q=" + free.email()).send())).containsExactly(free.id());
        assertThat(ids(admin.client().get("/api/v1/admin/subscribers?plan=PREMIUM&q=" + free.email()).send())).isEmpty();
        assertThat(admin.client().get("/api/v1/admin/subscribers?plan=GOLD").send().status()).isEqualTo(400);

        ApiResponse page = admin.client().get("/api/v1/admin/subscribers?size=1").send();
        assertThat(page.json().path("items").size()).isEqualTo(1);
        assertThat(page.json().path("total").asLong()).isGreaterThanOrEqualTo(3);
        // La liste ne contient que des abonnés : jamais les comptes de l'équipe.
        assertThat(ids(admin.client().get("/api/v1/admin/subscribers?q=" + lea.email()).send())).isEmpty();
    }

    @Test
    void createStaffMemberSendsAnInvitation() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        String email = uniqueEmail("sacha");
        ApiResponse created = admin.client().post("/api/v1/admin/staff")
                .json(Map.of("email", email, "firstName", "Sacha", "role", "CURATOR")).send();

        assertThat(created.status()).isEqualTo(201);
        assertThat(created.json().path("role").asString()).isEqualTo("CURATOR");
        assertThat(linkIn(emails.awaitEmail(email, 1)).toString()).startsWith("http://admin.skim.test/auth/reset?token=");

        ApiResponse duplicate = admin.client().post("/api/v1/admin/staff")
                .json(Map.of("email", email, "firstName", "Sacha", "role", "ADMIN")).send();
        assertThat(duplicate.status()).isEqualTo(409);
        assertThat(duplicate.problemCode()).isEqualTo("EMAIL_ALREADY_USED");
    }

    @Test
    void curatorListShowsLoadAndWeekProgress() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        TestUser lea = newStaff(UserRole.CURATOR, "Lea" + UUID.randomUUID().toString().substring(0, 4));
        TestUser a = newSubscriber("Ambre");
        TestUser b = newSubscriber("Yanis");
        makePremium(admin, a);
        makePremium(admin, b);
        assignCurator(admin, a, lea);
        assignCurator(admin, b, lea);

        JsonNode curator = admin.client().get("/api/v1/admin/curators?size=100").send().json().path("items").valueStream()
                .filter(c -> c.path("id").asString().equals(lea.id().toString()))
                .findFirst().orElseThrow();
        assertThat(curator.path("subscriberCount").asInt()).isEqualTo(2);
        assertThat(curator.path("week").path("todo").asInt()).isEqualTo(2);
        assertThat(curator.path("email").asString()).isEqualTo(lea.email());
    }

    // ───── Sécurité ─────

    @Test
    void administrationIsForAdminsOnly() {
        TestUser lea = newStaff(UserRole.CURATOR, "Lea");
        TestUser ines = newSubscriber("Ines");
        for (TestUser user : List.of(lea, ines)) {
            ApiResponse list = user.client().get("/api/v1/admin/subscribers").send();
            assertThat(list.status()).isEqualTo(403);
            assertThat(list.problemCode()).isEqualTo("FORBIDDEN");
            assertThat(user.client().put("/api/v1/admin/subscribers/" + ines.id() + "/subscription")
                    .json(Map.of("plan", "PREMIUM", "isTester", false)).send().status()).isEqualTo(403);
        }
        // Un abonné ne peut pas se donner le Premium.
        assertThat(ines.client().get("/api/v1/me").send().json().path("plan").asString()).isEqualTo("FREE");
        assertThat(newClient().get("/api/v1/admin/curators").send().status()).isEqualTo(401);
    }

    @Test
    void writesRequireCsrf() {
        TestUser admin = newStaff(UserRole.ADMIN, "Cedric");
        ApiResponse response = admin.client().put("/api/v1/admin/subscribers/" + newSubscriber("Paul").id() + "/subscription")
                .json(Map.of("plan", "PREMIUM", "isTester", false)).withoutCsrf().send();
        assertThat(response.status()).isEqualTo(403);
        assertThat(response.problemCode()).isEqualTo("CSRF_INVALID");
    }

    private static List<UUID> ids(ApiResponse page) {
        assertThat(page.status()).as(page.body()).isEqualTo(200);
        return page.json().path("items").valueStream().map(s -> UUID.fromString(s.path("id").asString())).toList();
    }

    private static List<String> emails(ApiResponse page) {
        return page.json().path("items").valueStream().map(s -> s.path("email").asString()).toList();
    }
}
