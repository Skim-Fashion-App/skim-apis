package app.skim.api.shared.mail;

import app.skim.api.shared.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Envoi simulé du profil {@code dev} : l'e-mail complet est écrit dans les journaux, lien compris,
 * pour pouvoir suivre une réinitialisation en local. Seule exception à la règle « aucun jeton dans les journaux ».
 */
@Component
@Profile("dev")
class LoggingEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(LoggingEmailSender.class);

    @Override
    public void send(OutgoingEmail email) {
        log.info("""
                E-mail simulé (profil dev)
                À : {}
                Objet : {}

                {}""", email.to(), email.subject(), email.body());
    }
}
