package app.skim.api.identity.internal;

import app.skim.api.identity.AccountCommands;
import app.skim.api.identity.CurrentUserViews;
import app.skim.api.identity.Language;
import app.skim.api.shared.SkimException;
import app.skim.contract.model.CurrentUser;
import app.skim.contract.model.Feature;
import app.skim.contract.model.FeatureGrant;
import app.skim.contract.model.NullablePlan;
import app.skim.contract.model.Role;
import java.time.Clock;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class AccountCommandService implements AccountCommands, CurrentUserViews {

    private final AccountRepository accounts;
    private final Clock clock;

    AccountCommandService(AccountRepository accounts, Clock clock) {
        this.accounts = accounts;
        this.clock = clock;
    }

    @Override
    @Transactional
    public void markOnboardingCompleted(UUID accountId) {
        accounts.findById(accountId).orElseThrow(SkimException::notFound).completeOnboarding(clock.instant());
    }

    @Override
    @Transactional
    public void changeLanguage(UUID accountId, Language language) {
        accounts.findById(accountId).orElseThrow(SkimException::notFound).changeLanguage(language, clock.instant());
    }

    @Override
    @Transactional(readOnly = true)
    public CurrentUser currentUser(UUID accountId) {
        return toContract(accounts.findById(accountId).orElseThrow(SkimException::notFound));
    }

    static CurrentUser toContract(AccountEntity account) {
        boolean subscriber = !account.role().isStaff();
        return new CurrentUser(
                account.id(),
                account.email(),
                account.firstName(),
                Role.fromValue(account.role().name()),
                subscriber ? NullablePlan.fromValue(account.plan().name()) : null,
                subscriber ? account.onboardingCompleted() : null,
                app.skim.contract.model.Language.fromValue(account.language().code()),
                account.createdAt().atOffset(ZoneOffset.UTC),
                account.features().stream().sorted().map(f -> Feature.fromValue(f.name())).toList(),
                account.premiumEndsAt().map(at -> at.atOffset(ZoneOffset.UTC)).orElse(null),
                account.featureGrants().entrySet().stream().sorted(Map.Entry.comparingByKey())
                        .map(g -> new FeatureGrant(Feature.fromValue(g.getKey().name()), g.getValue().atOffset(ZoneOffset.UTC)))
                        .toList());
    }
}
