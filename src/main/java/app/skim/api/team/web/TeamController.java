package app.skim.api.team.web;

import app.skim.api.identity.CurrentUserProvider;
import app.skim.api.identity.Language;
import app.skim.api.identity.Plan;
import app.skim.api.identity.UserRole;
import app.skim.api.identity.admin.PlanFilter;
import app.skim.api.identity.admin.StaffAccount;
import app.skim.api.drops.WeekStatus;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.api.team.internal.PremiumRequest;
import app.skim.api.team.internal.TeamService;
import app.skim.contract.api.TeamApi;
import app.skim.contract.model.AssignCuratorRequest;
import app.skim.contract.model.CreateStaffMemberRequest;
import app.skim.contract.model.CuratorSummary;
import app.skim.contract.model.CuratorSummaryPage;
import app.skim.contract.model.StaffMember;
import app.skim.contract.model.StaffRole;
import app.skim.contract.model.NullableWeekDropInfo;
import app.skim.contract.model.PremiumRequestForAdmin;
import app.skim.contract.model.PremiumRequestForAdminPage;
import app.skim.contract.model.PremiumRequestStatus;
import app.skim.contract.model.SubscriberDetailForAdmin;
import app.skim.contract.model.SubscriberForAdmin;
import app.skim.contract.model.SubscriberForAdminPage;
import app.skim.contract.model.UpdateSubscriptionRequest;
import app.skim.contract.model.WeekDropState;
import app.skim.contract.model.WeekProgress;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Administration de l'équipe et des abonnés (tag {@code Team}), réservée aux administrateurs ; demande de Premium de l'abonné. */
@RestController
class TeamController implements TeamApi {

    private final TeamService team;
    private final CurrentUserProvider currentUser;

    TeamController(TeamService team, CurrentUserProvider currentUser) {
        this.team = team;
        this.currentUser = currentUser;
    }

    @Override
    public ResponseEntity<SubscriberForAdminPage> listSubscribersForAdmin(
            String q, String plan, UUID curatorId, Boolean unassigned, WeekDropState weekState, Integer page, Integer size) {
        PlanFilter filter = null;
        if (plan != null) {
            try {
                filter = PlanFilter.valueOf(plan);
            } catch (IllegalArgumentException e) {
                throw SkimException.invalidField("plan", "Valeur inconnue : " + plan);
            }
        }
        WeekStatus.State state = weekState == null ? null : WeekStatus.State.valueOf(weekState.getValue());
        PageResult<SubscriberForAdmin> result = team.subscribers(q, filter, curatorId, unassigned, state, page, size)
                .map(TeamController::toDto);
        return ResponseEntity.ok(new SubscriberForAdminPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<SubscriberDetailForAdmin> getSubscriberForAdmin(UUID subscriberId) {
        TeamService.AdminSubscriberDetail detail = team.subscriber(subscriberId);
        SubscriberForAdmin s = toDto(detail.subscriber());
        return ResponseEntity.ok(new SubscriberDetailForAdmin(s.getId(), s.getFirstName(), s.getEmail(), s.getPlan(),
                s.getIsTester(), s.getPremiumEndsAt(), s.getCreatedAt(), s.getOnboardingCompleted(), s.getCuratorId(), s.getCuratorName(),
                s.getWeekDrop(), detail.profile()));
    }

    @Override
    public ResponseEntity<SubscriberForAdmin> updateSubscription(UUID subscriberId, UpdateSubscriptionRequest body) {
        return ResponseEntity.ok(toDto(team.changeSubscription(currentUser.require(), subscriberId,
                Plan.valueOf(body.getPlan().getValue()), body.getIsTester())));
    }

    @Override
    public ResponseEntity<SubscriberForAdmin> assignCurator(UUID subscriberId, AssignCuratorRequest body) {
        return ResponseEntity.ok(toDto(team.assignCurator(currentUser.require(), subscriberId, body.getCuratorId())));
    }

    @Override
    public ResponseEntity<StaffMember> createStaffMember(CreateStaffMemberRequest body) {
        Language language = body.getLanguage() == null ? Language.FR : Language.fromCode(body.getLanguage().getValue());
        StaffAccount created = team.createStaffMember(body.getEmail(), body.getFirstName(),
                UserRole.valueOf(body.getRole().getValue()), language);
        return ResponseEntity.status(HttpStatus.CREATED).body(new StaffMember(created.id(), created.email(),
                created.firstName(), StaffRole.fromValue(created.role().name()), created.createdAt().atOffset(ZoneOffset.UTC)));
    }

    @Override
    public ResponseEntity<CuratorSummaryPage> listCurators(Integer page, Integer size) {
        PageResult<CuratorSummary> result = team.curators(page, size).map(load -> new CuratorSummary(
                load.curator().id(), load.curator().firstName(), load.curator().email(), load.subscriberCount(),
                new WeekProgress(load.todo(), load.draft(), load.published())));
        return ResponseEntity.ok(new CuratorSummaryPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<app.skim.contract.model.PremiumRequest> getPremiumRequest() {
        return team.latestPremiumRequest(currentUser.require())
                .map(r -> ResponseEntity.ok(toDto(r)))
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @Override
    public ResponseEntity<app.skim.contract.model.PremiumRequest> requestPremium() {
        return ResponseEntity.ok(toDto(team.requestPremium(currentUser.require())));
    }

    @Override
    public ResponseEntity<PremiumRequestForAdminPage> listPremiumRequests(Integer page, Integer size) {
        PageResult<PremiumRequestForAdmin> result = team.pendingPremiumRequests(page, size).map(TeamController::toDto);
        return ResponseEntity.ok(new PremiumRequestForAdminPage(result.total(), result.page(), result.size(), result.items()));
    }

    @Override
    public ResponseEntity<PremiumRequestForAdmin> refusePremiumRequest(UUID requestId) {
        return ResponseEntity.ok(toDto(team.refusePremiumRequest(currentUser.require(), requestId)));
    }

    private static app.skim.contract.model.PremiumRequest toDto(PremiumRequest r) {
        return new app.skim.contract.model.PremiumRequest(r.id(), PremiumRequestStatus.fromValue(r.status().name()),
                utc(r.requestedAt()), utc(r.decidedAt()));
    }

    private static PremiumRequestForAdmin toDto(TeamService.AdminPremiumRequest a) {
        PremiumRequest r = a.request();
        return new PremiumRequestForAdmin(r.id(), r.subscriberId(), a.account().firstName(), a.account().email(),
                PremiumRequestStatus.fromValue(r.status().name()), utc(r.requestedAt()), utc(r.decidedAt()));
    }

    private static OffsetDateTime utc(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }

    private static SubscriberForAdmin toDto(TeamService.AdminSubscriber s) {
        return new SubscriberForAdmin(s.account().id(), s.account().firstName(), s.account().email(),
                app.skim.contract.model.Plan.fromValue(s.account().plan().name()), s.account().tester(),
                utc(s.account().premiumEndsAt()),
                s.account().createdAt().atOffset(ZoneOffset.UTC), s.account().onboardingCompleted(), s.curatorId(), s.curatorName(),
                weekDrop(s.week()));
    }

    private static NullableWeekDropInfo weekDrop(WeekStatus week) {
        return week == null ? null
                : new NullableWeekDropInfo(week.weekOf(), WeekDropState.fromValue(week.state().name()), week.draftItemCount());
    }
}
