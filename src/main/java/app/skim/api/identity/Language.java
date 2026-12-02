package app.skim.api.identity;

import java.util.Arrays;
import java.util.Locale;

/** Langue de l'interface et des e-mails (codes ISO 639-1). */
public enum Language {
    FR("fr"),
    EN("en");

    private final String code;

    Language(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }

    public static Language fromCode(String code) {
        return Arrays.stream(values())
                .filter(l -> l.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Langue inconnue : " + code));
    }

    /** Langue la plus proche d'une locale (par exemple « en-GB » → EN) ; français par défaut. */
    public static Language closestTo(String locale) {
        return locale != null && locale.toLowerCase(Locale.ROOT).startsWith("en") ? EN : FR;
    }
}
