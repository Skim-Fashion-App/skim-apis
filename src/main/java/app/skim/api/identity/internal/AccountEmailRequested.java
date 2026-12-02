package app.skim.api.identity.internal;

import app.skim.api.shared.EmailSender.OutgoingEmail;

/** E-mail à envoyer une fois la transaction validée (jamais pour une opération annulée). */
record AccountEmailRequested(OutgoingEmail email) {}
