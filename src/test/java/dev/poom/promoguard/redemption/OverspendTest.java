package dev.poom.promoguard.redemption;

import dev.poom.promoguard.TestcontainersConfiguration;
import dev.poom.promoguard.campaign.CampaignService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

// AS OF THIS VERSION, THIS CLASS IS WRITTEN BY AI AND REVIEWED BY ME FOR SPEED OF DEVELOPMENT!!!!!

/**
 * Flash sale in a test: 200 users hit the same campaign at the same moment.
 * Budget = 50 discounts. The rule: total discount given out must never exceed the budget.
 * "Given out" is read straight from the redemption table (the receipts), not from campaign.spent.
 */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class OverspendTest {

    static final int USERS = 200;
    static final long DISCOUNT = 100;          // 1 THB in satang
    static final long BUDGET = 50 * DISCOUNT;  // enough for 50 users

    @Autowired CampaignService campaigns;
    @Autowired JdbcTemplate jdbc;
    @Autowired @Qualifier("bad") RedemptionStrategy bad;
    @Autowired @Qualifier("atomic") RedemptionStrategy atomic;

    @Test
    void badStrategyOverspends() throws Exception {
        long given = flashSale("BAD", bad);

        // This asserts the BUG exists: the bad version gives out more than the budget.
        assertThat(given).isGreaterThan(BUDGET);
    }

    @Test
    void atomicStrategyNeverOverspends() throws Exception {
        long given = flashSale("ATOMIC", atomic);

        // The fix: exactly the budget is used, never more (and none is wasted).
        assertThat(given).isEqualTo(BUDGET);
        assertThat(campaigns.get("ATOMIC").getSpent()).isEqualTo(BUDGET);
    }

    /** Runs USERS redemptions in parallel and returns the total discount actually given out. */
    long flashSale(String code, RedemptionStrategy strategy) throws Exception {
        campaigns.create(code, DISCOUNT, BUDGET);

        ExecutorService pool = Executors.newFixedThreadPool(USERS);
        CountDownLatch startGun = new CountDownLatch(1);   // holds every thread until all are ready
        for (int i = 0; i < USERS; i++) {
            String userId = "user-" + i;
            pool.submit(() -> {
                startGun.await();
                try {
                    strategy.redeem(code, userId, "order-" + userId);
                } catch (BudgetExhaustedException expected) {
                    // budget used up: this user gets nothing, which is correct
                }
                return null;
            });
        }
        startGun.countDown();   // GO: everyone at once
        pool.shutdown();
        assertThat(pool.awaitTermination(60, TimeUnit.SECONDS)).isTrue();

        long given = jdbc.queryForObject("""
                SELECT COALESCE(SUM(r.amount), 0)
                FROM redemption r JOIN campaign c ON c.id = r.campaign_id
                WHERE c.code = ?""", Long.class, code);
        System.out.printf("[%s] budget=%d satang, given out=%d satang (%d redemptions)%n",
                code, BUDGET, given, given / DISCOUNT);
        return given;
    }
}
