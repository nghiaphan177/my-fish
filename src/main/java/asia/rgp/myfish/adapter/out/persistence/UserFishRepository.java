package asia.rgp.myfish.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;

public interface UserFishRepository extends JpaRepository<UserFishJpaEntity, UUID> {
    
    @Modifying
    @Query("UPDATE UserFishJpaEntity f SET f.hungerPoints = f.hungerPoints - :amount WHERE f.hungerPoints >= :amount AND f.status = 'ALIVE'")
    int decreaseHungerForAliveFishes(@Param("amount") int amount);

    @Modifying
    @Query("UPDATE UserFishJpaEntity f SET f.currentExp = f.currentExp + :exp WHERE f.hungerPoints > 0 AND f.status = 'ALIVE'")
    int increaseExpForFedFishes(@Param("exp") int exp);

    java.util.List<UserFishJpaEntity> findByUserId(UUID userId);
}
