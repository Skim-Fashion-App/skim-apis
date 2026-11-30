package app.skim.api.profile.internal;

/** Sections du profil, une par étape du quiz, et leur colonne jsonb. */
enum Section {
    MORPHOLOGY(1, "morphology"),
    SIZES(2, "sizes"),
    DEAL_BREAKERS(3, "deal_breakers"),
    TASTES(4, "tastes"),
    LIFESTYLE(5, "lifestyle"),
    BUDGET(6, "budget"),
    BRANDS(7, "brands");

    final int step;
    final String column;

    Section(int step, String column) {
        this.step = step;
        this.column = column;
    }
}
