package app.skim.api.dashboard.internal;

import app.skim.api.commerce.OrderActivity;
import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.Plan;
import app.skim.api.identity.SubscriberStats;
import app.skim.api.occasions.PendingOccasions;
import app.skim.api.shared.Weeks;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;

/**
 * Tableau de bord des administrateurs (ADR 0026). Rôle vérifié par la règle des routes d'administration.
 * Les retours, mis de côté, n'y figurent pas encore.
 */
@Service
public class DashboardService {

    /** Prix mensuel du Premium affiché par l'app : le revenu récurrent est fictif en attendant Stripe. */
    static final int PREMIUM_MONTHLY_PRICE = 1999;
    static final int GROWTH_WEEKS = 8;
    static final Duration SERVICE_FEES_WINDOW = Duration.ofDays(30);

    public enum AlertType { ORDER_LATE, ORDER_SOON, OCCASION_PENDING }

    public record Alert(AlertType type, UUID refId, String subject, Instant dueAt) {}

    public record Growth(LocalDate weekOf, int newFree, int newPremium) {}

    public record Dashboard(SubscriberStats users, OrderActivity.Summary orders, int monthlyRecurring, List<Growth> growth,
            List<Alert> alerts) {}

    private final AccountDirectory accounts;
    private final OrderActivity orders;
    private final PendingOccasions occasions;
    private final Clock clock;

    DashboardService(AccountDirectory accounts, OrderActivity orders, PendingOccasions occasions, Clock clock) {
        this.accounts = accounts;
        this.orders = orders;
        this.occasions = occasions;
        this.clock = clock;
    }

    public Dashboard dashboard() {
        Instant now = clock.instant();
        LocalDate firstWeek = Weeks.weekOf(now).minusWeeks(GROWTH_WEEKS - 1);
        SubscriberStats users = accounts.subscriberStats(firstWeek.atStartOfDay(Weeks.ZONE).toInstant());
        OrderActivity.Summary activity = orders.summary(now.minus(SERVICE_FEES_WINDOW));

        List<Growth> growth = new ArrayList<>();
        for (int i = 0; i < GROWTH_WEEKS; i++) {
            LocalDate week = firstWeek.plusWeeks(i);
            List<SubscriberStats.Signup> inWeek = users.signups().stream().filter(s -> Weeks.weekOf(s.createdAt()).equals(week)).toList();
            growth.add(new Growth(week, (int) inWeek.stream().filter(s -> s.plan() == Plan.FREE).count(),
                    (int) inWeek.stream().filter(s -> s.plan() == Plan.PREMIUM).count()));
        }

        List<Alert> alerts = new ArrayList<>();
        for (OrderActivity.Deadline d : activity.deadlines()) {
            alerts.add(new Alert(d.overdue() ? AlertType.ORDER_LATE : AlertType.ORDER_SOON, d.orderId(), d.number(), d.placeDeadline()));
        }
        List<PendingOccasions.Pending> pending = occasions.pending();
        Map<UUID, AccountSummary> subscribers = accounts.findAll(pending.stream().map(PendingOccasions.Pending::subscriberId).toList());
        for (PendingOccasions.Pending p : pending) {
            alerts.add(new Alert(AlertType.OCCASION_PENDING, p.id(), subscribers.get(p.subscriberId()).firstName(),
                    p.date().atStartOfDay(Weeks.ZONE).toInstant()));
        }
        // Par priorité (ordre de l'énumération), puis l'échéance la plus proche.
        alerts.sort(Comparator.comparing(Alert::type).thenComparing(Alert::dueAt));

        return new Dashboard(users, activity, users.premium() * PREMIUM_MONTHLY_PRICE, growth, alerts);
    }
}
