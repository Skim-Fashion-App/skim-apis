package app.skim.api.shared;

/**
 * Envoi d'un e-mail (ADR 0007). En {@code dev}, l'implémentation l'écrit dans les journaux ; en {@code prod},
 * elle l'envoie par SMTP (ADR 0027).
 */
public interface EmailSender {

    void send(OutgoingEmail email);

    /** E-mail en texte brut. */
    record OutgoingEmail(String to, String subject, String body) {

        /** Jamais le destinataire ni le corps : ils contiennent des données personnelles ou un jeton. */
        @Override
        public String toString() {
            return "OutgoingEmail[subject=" + subject + "]";
        }
    }
}
