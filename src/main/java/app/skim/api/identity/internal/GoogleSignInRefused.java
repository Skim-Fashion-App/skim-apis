package app.skim.api.identity.internal;

/** Refus d'une connexion Google ; le code est transmis au front dans la redirection (ADR 0008). */
public class GoogleSignInRefused extends RuntimeException {

    public enum Reason {
        GOOGLE_EMAIL_NOT_VERIFIED,
        GOOGLE_NOT_ALLOWED_FOR_STAFF,
        GOOGLE_SIGN_IN_FAILED
    }

    private final Reason reason;

    GoogleSignInRefused(Reason reason) {
        super(reason.name());
        this.reason = reason;
    }

    public Reason reason() {
        return reason;
    }
}
