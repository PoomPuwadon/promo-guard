package dev.poom.promoguard.redemption;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

/**
 * One way of spending a campaign's budget. Each implementation is a Spring bean whose
 * name ("bad", "atomic") is what you put in the setting promo.strategy.
 */
public interface RedemptionStrategy {

    /** Gives the campaign's discount to this user, or throws BudgetExhaustedException. */
    Redemption redeem(String code, String userId, String orderId);
}
