package app.skim.api.support;

import java.util.UUID;

/** Compte de test et son navigateur (client HTTP connecté). */
public record TestUser(ApiClient client, UUID id, String email, String firstName) {}
