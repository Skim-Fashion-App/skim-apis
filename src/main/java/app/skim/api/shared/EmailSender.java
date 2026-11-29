package app.skim.api.shared;

/**
 * Envoi d'un e-mail (ADR 0007). En {@code dev}, l'implémentation l'écrit dans les journaux ; aucune
 * implémentation n'existe encore pour {@code prod} : le fournisseur réel viendra plus tard.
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
