package asia.rgp.myfish.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;

public interface UserAquariumRepository extends JpaRepository<UserAquariumJpaEntity, UUID> {
    
    @Modifying
    @Query("UPDATE UserAquariumJpaEntity a SET a.cleanliness = 100, a.lastCleanedAt = CURRENT_TIMESTAMP WHERE a.userId = :userId")
    int cleanAquarium(@Param("userId") UUID userId);

    @Modifying
    @Query("UPDATE UserAquariumJpaEntity a SET a.cleanliness = a.cleanliness - :amount WHERE a.cleanliness >= :amount")
    int decreaseCleanlinessForAll(@Param("amount") int amount);
}
