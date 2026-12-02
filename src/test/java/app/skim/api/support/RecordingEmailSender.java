package app.skim.api.support;

import static org.awaitility.Awaitility.await;

import app.skim.api.shared.EmailSender;
import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Envoi d'e-mails des tests : les e-mails sont conservés en mémoire pour être inspectés. */
public class RecordingEmailSender implements EmailSender {

    private static final Pattern LINK = Pattern.compile("(https?://\\S+)");

    private final List<OutgoingEmail> sent = new CopyOnWriteArrayList<>();

    @Override
    public void send(OutgoingEmail email) {
        sent.add(email);
    }

    public List<OutgoingEmail> sentTo(String recipient) {
        return sent.stream().filter(e -> e.to().equalsIgnoreCase(recipient)).toList();
    }

    /** Attend (l'envoi est asynchrone) le n-ième e-mail adressé à ce destinataire, à partir de 1. */
    public OutgoingEmail awaitEmail(String recipient, int count) {
        await().atMost(Duration.ofSeconds(10)).until(() -> sentTo(recipient).size() >= count);
        return sentTo(recipient).get(count - 1);
    }

    public static URI linkIn(OutgoingEmail email) {
        Matcher matcher = LINK.matcher(email.body());
        if (!matcher.find()) {
            throw new AssertionError("Aucun lien dans l'e-mail « " + email.subject() + " »");
        }
        return URI.create(matcher.group(1));
    }

    /** Valeur du paramètre {@code token} du lien contenu dans l'e-mail. */
    public static String tokenIn(OutgoingEmail email) {
        return Optional.ofNullable(linkIn(email).getRawQuery()).stream()
                .flatMap(q -> Pattern.compile("&").splitAsStream(q))
                .filter(p -> p.startsWith("token="))
                .map(p -> java.net.URLDecoder.decode(p.substring(6), java.nio.charset.StandardCharsets.UTF_8))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Aucun jeton dans le lien"));
    }
}
