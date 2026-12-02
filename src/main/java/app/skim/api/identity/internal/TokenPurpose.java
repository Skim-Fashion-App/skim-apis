package app.skim.api.identity.internal;

/** Usage d'un jeton à usage unique (ADR 0007). */
enum TokenPurpose {
    PASSWORD_RESET,
    INVITATION
}
