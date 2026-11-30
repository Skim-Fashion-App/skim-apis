package app.skim.api.shared;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;

/** Semaine d'un drop : le lundi, dans le fuseau de Skim (ADR 0003). */
public final class Weeks {

    public static final ZoneId ZONE = ZoneId.of("Europe/Paris");

    private Weeks() {}

    public static LocalDate weekOf(Instant instant) {
        return instant.atZone(ZONE).toLocalDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }
}
