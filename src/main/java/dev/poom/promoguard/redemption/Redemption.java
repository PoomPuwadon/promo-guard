package dev.poom.promoguard.redemption;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "redemption")
public class Redemption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long campaignId;   // plain id, not a @ManyToOne: keeps the SQL simple and visible
    private String userId;
    private String orderId;
    private long amount;
    private Instant createdAt;

    protected Redemption() {}

    public Redemption(long campaignId, String userId, String orderId, long amount) {
        this.campaignId = campaignId;
        this.userId = userId;
        this.orderId = orderId;
        this.amount = amount;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public long getCampaignId() { return campaignId; }
    public String getUserId() { return userId; }
    public String getOrderId() { return orderId; }
    public long getAmount() { return amount; }
    public Instant getCreatedAt() { return createdAt; }
}
