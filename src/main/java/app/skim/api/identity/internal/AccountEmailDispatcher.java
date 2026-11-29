package app.skim.api.identity.internal;

import app.skim.api.shared.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Envoie les e-mails après validation de la transaction, de façon asynchrone : la durée de la réponse
 * ne révèle donc pas si un e-mail est parti (demande de réinitialisation, ADR 0007).
 */
@Component
class AccountEmailDispatcher {

    private static final Logger log = LoggerFactory.getLogger(AccountEmailDispatcher.class);

    private final EmailSender sender;

    AccountEmailDispatcher(EmailSender sender) {
        this.sender = sender;
    }

    @Async
    @TransactionalEventListener
    void on(AccountEmailRequested event) {
        try {
            sender.send(event.email());
        } catch (RuntimeException e) {
            // Ni le destinataire ni le corps (jeton) dans les journaux.
            log.error("Échec de l'envoi de l'e-mail « {} »", event.email().subject(), e);
        }
    }
}
