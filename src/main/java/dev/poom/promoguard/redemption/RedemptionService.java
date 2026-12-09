package dev.poom.promoguard.redemption;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

/** Picks the strategy named in the setting promo.strategy (restart to switch). */
@Service
public class RedemptionService {

    private final RedemptionStrategy strategy;

    public RedemptionService(Map<String, RedemptionStrategy> strategies,
                             @Value("${promo.strategy}") String name) {
        // Spring fills the map with every RedemptionStrategy bean, keyed by bean name.
        this.strategy = strategies.get(name);
        if (strategy == null) {
            throw new IllegalStateException("Unknown promo.strategy '" + name + "', options: " + strategies.keySet());
        }
    }

    public Redemption redeem(String code, String userId, String orderId) {
        return strategy.redeem(code, userId, orderId);
    }
}
