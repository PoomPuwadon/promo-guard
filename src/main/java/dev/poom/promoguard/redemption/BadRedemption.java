package dev.poom.promoguard.redemption;

import dev.poom.promoguard.campaign.Campaign;
import dev.poom.promoguard.campaign.CampaignNotFoundException;
import dev.poom.promoguard.campaign.CampaignRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component("bad")
public class BadRedemption implements RedemptionStrategy {

    private final CampaignRepository campaigns;
    private final RedemptionRepository redemptions;

    public BadRedemption(CampaignRepository campaigns, RedemptionRepository redemptions) {
        this.campaigns = campaigns;
        this.redemptions = redemptions;
    }

    @Override
    @Transactional
    public Redemption redeem(String code, String userId, String orderId) {

        Campaign c = campaigns.findByCode(code).orElseThrow(() -> new CampaignNotFoundException(code));

        if(c.getSpent() + c.getDiscountAmount() > c.getTotalBudget()){
            throw new BudgetExhaustedException(code);
        }

        c.setSpent(c.getSpent() + c.getDiscountAmount());

        return redemptions.save(new Redemption(c.getId(),userId,orderId,c.getDiscountAmount()));
    }
}
