package app.skim.api.identity.internal;

import java.util.Locale;

/** Normalisation des adresses : un même e-mail, quelle que soit sa casse, désigne un seul compte. */
final class EmailAddresses {

    private EmailAddresses() {}

    static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }
}
