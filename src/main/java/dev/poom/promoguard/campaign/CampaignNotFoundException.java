package dev.poom.promoguard.campaign;

public class CampaignNotFoundException extends RuntimeException {
    public CampaignNotFoundException(String code) {
        super("Campaign not found: " + code);
    }
}
