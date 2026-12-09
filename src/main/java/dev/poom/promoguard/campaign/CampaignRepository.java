package dev.poom.promoguard.campaign;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    Optional<Campaign> findByCode(String code);

    @Modifying
    @Query(value = """
            UPDATE campaign
            SET spent = spent + :amount
            WHERE id = :id AND spent + :amount <= total_budget
            """, nativeQuery = true)
    int trySpend(@Param("id") long id, @Param("amount") long amount);
}
