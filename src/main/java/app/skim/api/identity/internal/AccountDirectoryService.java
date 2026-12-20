package app.skim.api.identity.internal;

import app.skim.api.identity.AccountDirectory;
import app.skim.api.identity.AccountSummary;
import app.skim.api.identity.Feature;
import app.skim.api.identity.Language;
import app.skim.api.identity.OfferedBenefit;
import app.skim.api.identity.Plan;
import app.skim.api.identity.SubscriberStats;
import app.skim.api.identity.UserRole;
import app.skim.api.identity.admin.AccountAdministration;
import app.skim.api.identity.admin.PlanFilter;
import app.skim.api.identity.admin.StaffAccount;
import app.skim.api.identity.admin.SubscriberAccount;
import app.skim.api.identity.admin.SubscriberCriteria;
import app.skim.api.shared.PageResult;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.ErrorCode;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class AccountDirectoryService implements AccountDirectory, AccountAdministration {

    private final JdbcClient jdbc;
    private final AccountRepository accounts;
    private final AccountService accountService;
    private final Clock clock;

    AccountDirectoryService(JdbcClient jdbc, AccountRepository accounts, AccountService accountService, Clock clock) {
        this.jdbc = jdbc;
        this.accounts = accounts;
        this.accountService = accountService;
        this.clock = clock;
    }

    // ───── Annuaire ─────

    @Override
    @Transactional(readOnly = true)
    public Optional<AccountSummary> find(UUID id) {
        return accounts.findById(id).map(AccountDirectoryService::summary);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<UUID, AccountSummary> findAll(Collection<UUID> ids) {
        return accounts.findAllById(ids).stream().collect(Collectors.toMap(AccountEntity::id, AccountDirectoryService::summary));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UUID> subscriberIdsWithAny(Set<Feature> features) {
        if (features.isEmpty()) {
            return List.of();
        }
        return jdbc.sql("""
                        select id from app_user u
                        where role = 'USER'
                          and (plan = 'PREMIUM'
                               or exists (select 1 from feature_grant g where g.user_id = u.id and g.feature in (:features)))
                        order by first_name, id""")
                .param("features", features.stream().map(Feature::name).toList())
                .query(UUID.class).list();
    }

    @Override
    @Transactional(readOnly = true)
    public SubscriberStats subscriberStats(Instant since) {
        record Counts(int total, int free, int premium, int testers) {}
        Counts counts = jdbc.sql("""
                select count(*) as total,
                       count(*) filter (where plan = 'FREE') as free,
                       count(*) filter (where plan = 'PREMIUM' and not is_tester and premium_ends_at is null) as premium,
                       count(*) filter (where is_tester) as testers
                from app_user where role = 'USER'
                """)
                .query((rs, n) -> new Counts(rs.getInt("total"), rs.getInt("free"), rs.getInt("premium"), rs.getInt("testers")))
                .single();
        List<SubscriberStats.Signup> signups = jdbc.sql(
                        "select created_at, plan from app_user where role = 'USER' and created_at >= ? order by created_at")
                .param(OffsetDateTime.ofInstant(since, ZoneOffset.UTC))
                .query((rs, n) -> new SubscriberStats.Signup(rs.getObject("created_at", OffsetDateTime.class).toInstant(),
                        Plan.valueOf(rs.getString("plan"))))
                .list();
        return new SubscriberStats(counts.total(), counts.free(), counts.premium(), counts.testers(), signups);
    }

    // ───── Administration ─────

    @Override
    @Transactional(readOnly = true)
    public PageResult<SubscriberAccount> searchSubscribers(SubscriberCriteria criteria, int page, int size) {
        List<String> clauses = new ArrayList<>(List.of("role = 'USER'"));
        Map<String, Object> params = new HashMap<>();
        if (criteria.query() != null && !criteria.query().isBlank()) {
            clauses.add("(lower(first_name) like :q escape '\\' or email like :q escape '\\')");
            params.put("q", "%" + criteria.query().trim().toLowerCase(java.util.Locale.ROOT)
                    .replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%");
        }
        if (criteria.plan() == PlanFilter.FREE) {
            clauses.add("plan = 'FREE'");
        } else if (criteria.plan() == PlanFilter.PREMIUM) {
            clauses.add("plan = 'PREMIUM' and not is_tester");
        } else if (criteria.plan() == PlanFilter.TESTER) {
            clauses.add("is_tester");
        }
        if (criteria.onlyIds() != null) {
            if (criteria.onlyIds().isEmpty()) {
                return new PageResult<>(List.of(), 0, page, size);
            }
            clauses.add("id in (:only)");
            params.put("only", criteria.onlyIds());
        }
        if (!criteria.excludedIds().isEmpty()) {
            clauses.add("id not in (:excluded)");
            params.put("excluded", criteria.excludedIds());
        }
        String where = String.join(" and ", clauses);
        long total = jdbc.sql("select count(*) from app_user where " + where).params(params).query(Long.class).single();
        Map<String, Object> pageParams = new HashMap<>(params);
        pageParams.put("limit", size);
        pageParams.put("offset", (long) page * size);
        List<SubscriberAccount> items = jdbc.sql(
                        "select id, email, first_name, plan, is_tester, premium_ends_at, onboarding_completed, created_at "
                        + "from app_user where " + where + " order by created_at desc, id limit :limit offset :offset")
                .params(pageParams)
                .query(AccountDirectoryService::subscriberRow)
                .list();
        return new PageResult<>(items, total, page, size);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SubscriberAccount> subscriber(UUID id) {
        return accounts.findById(id).filter(a -> a.role() == UserRole.USER).map(AccountDirectoryService::subscriber);
    }

    @Override
    @Transactional
    public SubscriberAccount changeSubscription(UUID subscriberId, Plan plan, boolean tester) {
        AccountEntity account = accounts.findById(subscriberId).filter(a -> a.role() == UserRole.USER)
                .orElseThrow(SkimException::notFound);
        account.changeSubscription(plan, tester, clock.instant());
        return subscriber(account);
    }

    @Override
    @Transactional
    public void offer(UUID subscriberId, OfferedBenefit benefit) {
        AccountEntity account = accounts.findById(subscriberId).filter(a -> a.role() == UserRole.USER)
                .orElseThrow(SkimException::notFound);
        if (account.plan() == Plan.PREMIUM && account.premiumEndsAt().isEmpty()) {
            throw new SkimException(ErrorCode.ALREADY_PREMIUM, HttpStatus.CONFLICT, "Ce compte est déjà Premium.");
        }
        Instant now = clock.instant();
        // Un avantage déjà offert est prolongé à partir de sa fin ; le Premium offert couvre toutes les fonctionnalités.
        Instant premiumEnd = account.premiumEndsAt().filter(now::isBefore).orElse(now);
        if (benefit.premium()) {
            account.offerPremiumUntil(plusMonths(premiumEnd, benefit.months()), now);
            return;
        }
        Map<Feature, Instant> grants = account.featureGrants();
        for (Feature feature : benefit.features()) {
            Instant grantEnd = grants.getOrDefault(feature, now);
            Instant start = grantEnd.isAfter(premiumEnd) ? grantEnd : premiumEnd;
            account.grantFeatureUntil(feature, plusMonths(start, benefit.months()), now);
        }
    }

    @Override
    @Transactional
    public Set<UUID> expireOfferedBenefits(Instant now) {
        OffsetDateTime at = OffsetDateTime.ofInstant(now, ZoneOffset.UTC);
        // Requêtes directes : plusieurs instances peuvent lancer l'expiration en même temps, la seconde ne trouve plus rien.
        Set<UUID> expired = new HashSet<>(jdbc.sql("""
                        update app_user set plan = 'FREE', premium_ends_at = null, updated_at = :at, version = version + 1
                        where premium_ends_at <= :at returning id""")
                .param("at", at).query(UUID.class).list());
        expired.addAll(jdbc.sql("delete from feature_grant where ends_at <= :at returning user_id")
                .param("at", at).query(UUID.class).list());
        return expired;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<StaffAccount> staff(UserRole role, int page, int size) {
        long total = jdbc.sql("select count(*) from app_user where role = ?").param(role.name()).query(Long.class).single();
        List<StaffAccount> items = jdbc.sql("select id, email, first_name, role, created_at from app_user where role = ? "
                        + "order by first_name, id limit ? offset ?")
                .params(role.name(), size, (long) page * size)
                .query((rs, n) -> new StaffAccount(rs.getObject(1, UUID.class), rs.getString(2), rs.getString(3),
                        UserRole.valueOf(rs.getString(4)), rs.getObject(5, OffsetDateTime.class).toInstant()))
                .list();
        return new PageResult<>(items, total, page, size);
    }

    @Override
    public StaffAccount createStaffMember(String email, String firstName, UserRole role, Language language) {
        AccountEntity account = accountService.createStaffMember(email, firstName, role, language);
        return new StaffAccount(account.id(), account.email(), account.firstName(), account.role(), account.createdAt());
    }

    private static AccountSummary summary(AccountEntity a) {
        return new AccountSummary(a.id(), a.firstName(), a.role(), a.plan(), a.tester(), a.features());
    }

    private static SubscriberAccount subscriber(AccountEntity a) {
        return new SubscriberAccount(a.id(), a.email(), a.firstName(), a.plan(), a.tester(), a.premiumEndsAt().orElse(null),
                a.onboardingCompleted(), a.createdAt());
    }

    /** Même jour du mois, {@code months} mois plus tard (UTC). */
    private static Instant plusMonths(Instant start, int months) {
        return start.atOffset(ZoneOffset.UTC).plusMonths(months).toInstant();
    }

    private static SubscriberAccount subscriberRow(ResultSet rs, int n) throws SQLException {
        OffsetDateTime premiumEndsAt = rs.getObject(6, OffsetDateTime.class);
        return new SubscriberAccount(rs.getObject(1, UUID.class), rs.getString(2), rs.getString(3), Plan.valueOf(rs.getString(4)),
                rs.getBoolean(5), premiumEndsAt == null ? null : premiumEndsAt.toInstant(), rs.getBoolean(7),
                rs.getObject(8, OffsetDateTime.class).toInstant());
    }
}
