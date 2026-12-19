package app.skim.api.shared.mail;

import app.skim.api.shared.EmailSender;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/**
 * Envoi réel du profil {@code prod}, par SMTP (ADR 0027) : serveur et identifiants viennent des variables
 * {@code SKIM_MAIL_*}. Texte brut, comme les e-mails de l'API. Les échecs remontent à l'appelant, qui les
 * journalise sans destinataire ni corps.
 */
@Component
@Profile("prod")
class SmtpEmailSender implements EmailSender {

    private final JavaMailSender mailer;
    private final String from;

    SmtpEmailSender(JavaMailSender mailer, @Value("${skim.mail.from}") String from) {
        this.mailer = mailer;
        this.from = from;
    }

    @Override
    public void send(OutgoingEmail email) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(email.to());
        message.setSubject(email.subject());
        message.setText(email.body());
        mailer.send(message);
    }
}
