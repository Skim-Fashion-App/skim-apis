package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import app.skim.api.shared.EmailSender.OutgoingEmail;
import app.skim.api.shared.SkimProperties;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import org.springframework.stereotype.Component;

/** Contenu des e-mails du module, en français ou en anglais selon la langue du compte. */
@Component
class AccountEmails {

    private final SkimProperties properties;

    AccountEmails(SkimProperties properties) {
        this.properties = properties;
    }

    OutgoingEmail passwordReset(AccountEntity account, String token, Duration ttl) {
        String link = link(account, token);
        long minutes = ttl.toMinutes();
        return account.language() == Language.EN
                ? new OutgoingEmail(account.email(), "Reset your Skim password", """
                        Hello %s,

                        To choose a new password, open this link within %d minutes:
                        %s

                        If you did not ask for this, ignore this e-mail: your password stays the same.
                        """.formatted(account.firstName(), minutes, link))
                : new OutgoingEmail(account.email(), "Réinitialisation de votre mot de passe Skim", """
                        Bonjour %s,

                        Pour choisir un nouveau mot de passe, ouvrez ce lien dans les %d minutes :
                        %s

                        Si vous n'êtes pas à l'origine de cette demande, ignorez cet e-mail : votre mot de passe reste inchangé.
                        """.formatted(account.firstName(), minutes, link));
    }

    OutgoingEmail invitation(AccountEntity account, String token, Duration ttl) {
        String link = link(account, token);
        long hours = ttl.toHours();
        return account.language() == Language.EN
                ? new OutgoingEmail(account.email(), "Your Skim back office account", """
                        Hello %s,

                        An account has been created for you on the Skim back office.
                        Choose your password with this link, valid for %d hours:
                        %s
                        """.formatted(account.firstName(), hours, link))
                : new OutgoingEmail(account.email(), "Votre compte sur le back office de Skim", """
                        Bonjour %s,

                        Un compte vient d'être créé pour vous sur le back office de Skim.
                        Choisissez votre mot de passe avec ce lien, valable %d heures :
                        %s
                        """.formatted(account.firstName(), hours, link));
    }

    /** Lien vers l'application du compte : le back office pour l'équipe, l'application client pour un abonné. */
    private String link(AccountEntity account, String token) {
        URI base = account.role().isStaff() ? properties.backofficeAppUrl() : properties.clientAppUrl();
        String root = base.toString().replaceAll("/+$", "");
        return root + "/auth/reset?token=" + URLEncoder.encode(token, StandardCharsets.UTF_8);
    }
}
