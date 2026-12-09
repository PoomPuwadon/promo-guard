package dev.poom.promoguard.redemption;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

public class BudgetExhaustedException extends RuntimeException {
    public BudgetExhaustedException(String code) {
        super("Budget used up for campaign: " + code);
    }
}
