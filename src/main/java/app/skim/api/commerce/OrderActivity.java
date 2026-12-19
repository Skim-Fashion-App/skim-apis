package app.skim.api.commerce;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/** Activité des commandes pour le tableau de bord (ADR 0026) : comptes, montants et échéances, sans adresse. */
public interface OrderActivity {

    /**
     * @param toPlace      commandes dont au moins une enseigne reste à commander
     * @param late         parmi elles, celles dont le délai de commande est dépassé
     * @param serviceFees  frais de service des commandes passées depuis la date demandée
     * @param volume       articles et livraison, toutes commandes confondues
     * @param averageBasket montant moyen des articles par commande, arrondi au centime
     * @param deadlines    commandes à passer bientôt ou en retard, l'échéance la plus proche d'abord
     */
    record Summary(int total, int toPlace, int late, int serviceFees, int volume, int averageBasket, List<Deadline> deadlines) {

        public Summary {
            deadlines = List.copyOf(deadlines);
        }
    }

    record Deadline(UUID orderId, String number, Instant placeDeadline, boolean overdue) {}

    Summary summary(Instant serviceFeesSince);
}
