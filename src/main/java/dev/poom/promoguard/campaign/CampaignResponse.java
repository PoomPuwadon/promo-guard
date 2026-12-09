package dev.poom.promoguard.campaign;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

/**
 * JSON sent back to the client. Built from the entity, so the entity itself never
 * leaves the service layer. Amounts are in satang.
 */
public record CampaignResponse(
        String code,
        long discountAmount,
        long totalBudget,
        long spent,
        long remaining
) {
    public static CampaignResponse from(Campaign c) {
        return new CampaignResponse(
                c.getCode(),
                c.getDiscountAmount(),
                c.getTotalBudget(),
                c.getSpent(),
                c.getTotalBudget() - c.getSpent());
    }
}
