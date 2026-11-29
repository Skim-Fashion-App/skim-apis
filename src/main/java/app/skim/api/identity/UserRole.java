package app.skim.api.identity;

/** Rôle d'un compte (ADR 0005). */
public enum UserRole {
    USER,
    CURATOR,
    ADMIN;

    public boolean isStaff() {
        return this != USER;
    }
}
