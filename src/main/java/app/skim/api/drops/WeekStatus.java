package app.skim.api.drops;

import java.time.LocalDate;

/** État du drop d'un abonné pour une semaine : à faire, brouillon ouvert, publié cette semaine. */
public record WeekStatus(LocalDate weekOf, State state, int draftItemCount) {

    public enum State {
        TODO,
        DRAFT,
        PUBLISHED
    }
}
