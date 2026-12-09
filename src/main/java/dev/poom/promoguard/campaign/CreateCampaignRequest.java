package dev.poom.promoguard.campaign;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * JSON body of POST /api/campaigns. Amounts are in satang (1 THB = 100).
 * The annotations are checked when the controller marks the parameter with @Valid;
 * any failure becomes a 400 Bad Request.
 */
public record CreateCampaignRequest(
        @NotBlank @Size(max = 20) String code,   // max 20 = VARCHAR(20) in V1
        @Positive long discountAmount,
        @Positive long totalBudget
) {
}
