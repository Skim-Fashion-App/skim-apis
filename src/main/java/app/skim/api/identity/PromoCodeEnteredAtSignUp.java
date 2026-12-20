package app.skim.api.identity;

import java.util.UUID;

/**
 * Code promo saisi à l'inscription (e-mail ou Google), publié pendant la création du compte, dans sa transaction
 * (ADR 0029). Le module qui gère les codes l'applique de façon synchrone : s'il le refuse, l'exception annule
 * l'inscription.
 */
public record PromoCodeEnteredAtSignUp(UUID subscriberId, String code) {}
