package app.skim.api.identity;

import java.time.Instant;
import java.util.List;

/**
 * Abonnés par forfait, pour le tableau de bord (ADR 0026) : aucun identifiant ni donnée de contact.
 *
 * @param premium Premium payants, testeurs exclus
 * @param signups inscriptions depuis la date demandée, avec le forfait actuel
 */
public record SubscriberStats(int total, int free, int premium, int testers, List<Signup> signups) {

    public SubscriberStats {
        signups = List.copyOf(signups);
    }

    public record Signup(Instant createdAt, Plan plan) {}
}
