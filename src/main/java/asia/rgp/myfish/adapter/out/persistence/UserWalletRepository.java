package asia.rgp.myfish.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;

public interface UserWalletRepository extends JpaRepository<UserWalletJpaEntity, UUID> {

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.gold = w.gold + :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId")
    int addGold(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.gold = w.gold - :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId AND w.gold >= :amount")
    int deductGold(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.gem = w.gem + :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId")
    int addGem(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.gem = w.gem - :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId AND w.gem >= :amount")
    int deductGem(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.heart = w.heart + :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId")
    int addHeart(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.heart = w.heart - :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId AND w.heart >= :amount")
    int deductHeart(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.pearl = w.pearl + :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId")
    int addPearl(@Param("userId") UUID userId, @Param("amount") long amount);

    @Modifying
    @Query("UPDATE UserWalletJpaEntity w SET w.pearl = w.pearl - :amount, w.updatedAt = CURRENT_TIMESTAMP WHERE w.userId = :userId AND w.pearl >= :amount")
    int deductPearl(@Param("userId") UUID userId, @Param("amount") long amount);
}
