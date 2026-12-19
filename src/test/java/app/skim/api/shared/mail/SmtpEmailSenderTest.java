package app.skim.api.shared.mail;

import static org.assertj.core.api.Assertions.assertThat;

import app.skim.api.shared.EmailSender.OutgoingEmail;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;

/** Le message SMTP reprend l'expéditeur configuré et l'e-mail de l'API, sans rien y ajouter (ADR 0027). */
class SmtpEmailSenderTest {

    @Test
    void sendsThePlainTextEmailFromTheConfiguredAddress() {
        List<SimpleMailMessage> sent = new ArrayList<>();
        JavaMailSenderImpl mailer = new JavaMailSenderImpl() {
            @Override
            public void send(SimpleMailMessage... messages) {
                sent.addAll(List.of(messages));
            }
        };

        new SmtpEmailSender(mailer, "Skim <bonjour@skim.app>")
                .send(new OutgoingEmail("ines@example.com", "Réinitialisation", "Lien : https://app.skim.app/reset#jeton"));

        assertThat(sent).singleElement().satisfies(m -> {
            assertThat(m.getFrom()).isEqualTo("Skim <bonjour@skim.app>");
            assertThat(m.getTo()).containsExactly("ines@example.com");
            assertThat(m.getSubject()).isEqualTo("Réinitialisation");
            assertThat(m.getText()).isEqualTo("Lien : https://app.skim.app/reset#jeton");
        });
    }
}
