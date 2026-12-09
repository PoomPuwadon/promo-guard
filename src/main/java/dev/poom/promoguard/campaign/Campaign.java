package dev.poom.promoguard.campaign;

import jakarta.persistence.*;

@Entity
@Table(name = "campaign")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Long can be null, long can't, id doesn't exist until db creates it

    private String code;
    private long discountAmount;
    private long totalBudget;
    private long spent;

    protected Campaign() {}

    public Campaign(String code, long discountAmount, long totalBudget){
        this.code = code;
        this.discountAmount = discountAmount;
        this.totalBudget = totalBudget;
        this.spent = 0;
    }

    public Long getId() {
        return id;
    }

    // DONT PUT SET ID BECAUSE DATABASE DOES IT BY HAND!!! IF ANYONE CALLS SETID
    // HIBERNATE THINKS IT ALREADY EXISTS AND IT UPDATES NOT INSERT!!!!!

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public long getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(long discountAmount) {
        this.discountAmount = discountAmount;
    }

    public long getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(long totalBudget) {
        this.totalBudget = totalBudget;
    }

    public long getSpent() {
        return spent;
    }

    public void setSpent(long spent) {
        this.spent = spent;
    }
}