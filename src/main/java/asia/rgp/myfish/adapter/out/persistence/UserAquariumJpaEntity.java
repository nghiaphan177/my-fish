package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "user_aquariums")
public class UserAquariumJpaEntity {
    @Id
    private UUID userId;
    private int level;
    private int cleanliness;
    private int decoScore;
    private Instant lastCleanedAt;

    public UserAquariumJpaEntity() {}

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    public int getCleanliness() { return cleanliness; }
    public void setCleanliness(int cleanliness) { this.cleanliness = cleanliness; }
    public int getDecoScore() { return decoScore; }
    public void setDecoScore(int decoScore) { this.decoScore = decoScore; }
    public Instant getLastCleanedAt() { return lastCleanedAt; }
    public void setLastCleanedAt(Instant lastCleanedAt) { this.lastCleanedAt = lastCleanedAt; }
}
