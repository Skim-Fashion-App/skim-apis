package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import app.skim.api.identity.UserRole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Premier administrateur (ADR 0009) : créé au démarrage, sans mot de passe, si aucun administrateur
 * n'existe et que {@code SKIM_BOOTSTRAP_ADMIN_EMAIL} est défini ; il reçoit une invitation. Sans effet ensuite.
 */
@Component
class BootstrapAdmin implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(BootstrapAdmin.class);

    private final AccountService accounts;
    private final IdentityProperties properties;

    BootstrapAdmin(AccountService accounts, IdentityProperties properties) {
        this.accounts = accounts;
        this.properties = properties;
    }

    @Override
    public void run(ApplicationArguments args) {
        IdentityProperties.BootstrapAdmin admin = properties.bootstrapAdmin();
        if (!StringUtils.hasText(admin.email()) || accounts.adminExists()) {
            return;
        }
        if (accounts.emailExists(admin.email())) {
            log.error("Administrateur initial non créé : l'adresse de SKIM_BOOTSTRAP_ADMIN_EMAIL est déjà utilisée par un autre compte.");
            return;
        }
        String firstName = StringUtils.hasText(admin.firstName()) ? admin.firstName() : "Admin";
        accounts.createStaffMember(admin.email(), firstName, UserRole.ADMIN, Language.FR);
        log.info("Administrateur initial créé ; une invitation lui a été envoyée.");
    }
}
