package app.skim.api.identity.internal;

/** Informations transmises par Google dans le jeton d'identité (OpenID Connect). */
public record GoogleProfile(String subject, String email, boolean emailVerified, String givenName, String locale) {}
