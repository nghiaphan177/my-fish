package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "user_wallets")
public class UserWalletJpaEntity {
    @Id
    private UUID userId;
    private long gold;
    private long gem;
    private long heart;
    private long pearl;
    private Instant updatedAt;

    public UserWalletJpaEntity() {}

    public UserWalletJpaEntity(UUID userId, long gold, long gem, long heart, long pearl) {
        this.userId = userId;
        this.gold = gold;
        this.gem = gem;
        this.heart = heart;
        this.pearl = pearl;
        this.updatedAt = Instant.now();
    }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public long getGold() { return gold; }
    public void setGold(long gold) { this.gold = gold; }
    public long getGem() { return gem; }
    public void setGem(long gem) { this.gem = gem; }
    public long getHeart() { return heart; }
    public void setHeart(long heart) { this.heart = heart; }
    public long getPearl() { return pearl; }
    public void setPearl(long pearl) { this.pearl = pearl; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
