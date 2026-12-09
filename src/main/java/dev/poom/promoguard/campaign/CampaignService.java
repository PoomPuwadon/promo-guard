package dev.poom.promoguard.campaign;

import dev.poom.promoguard.campaign.Campaign;
import dev.poom.promoguard.campaign.CampaignNotFoundException;
import dev.poom.promoguard.campaign.CampaignRepository;
import org.springframework.stereotype.Service;

@Service

public class CampaignService {

    private final CampaignRepository repository;

    public CampaignService(CampaignRepository repository){
        this.repository = repository;
    }

    public Campaign create(String code, long discountAmount, long totalBudget){
        return this.repository.save(new Campaign(code,discountAmount,totalBudget));
    }

    public Campaign get(String code){
        return repository.findByCode(code).orElseThrow(() -> new CampaignNotFoundException(code));
    }

}
