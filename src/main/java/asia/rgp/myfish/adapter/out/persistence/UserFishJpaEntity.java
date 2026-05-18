package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "user_fishes")
public class UserFishJpaEntity {
    @Id
    private UUID id;
    private UUID userId;
    private int tier;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    private String dnaSequence;
    private int currentLevel;
    private int currentExp;
    private int hungerPoints;
    private int fedCount;
    private int breedCount;
    private Instant lastFedAt;
    private Instant lastHarvest;
    private String status;

    // Default constructor
    public UserFishJpaEntity() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public int getTier() { return tier; }
    public void setTier(int tier) { this.tier = tier; }
    public String getDnaSequence() { return dnaSequence; }
    public void setDnaSequence(String dnaSequence) { this.dnaSequence = dnaSequence; }
    public int getCurrentLevel() { return currentLevel; }
    public void setCurrentLevel(int currentLevel) { this.currentLevel = currentLevel; }
    public int getCurrentExp() { return currentExp; }
    public void setCurrentExp(int currentExp) { this.currentExp = currentExp; }
    public int getHungerPoints() { return hungerPoints; }
    public void setHungerPoints(int hungerPoints) { this.hungerPoints = hungerPoints; }
    public int getFedCount() { return fedCount; }
    public void setFedCount(int fedCount) { this.fedCount = fedCount; }
    public int getBreedCount() { return breedCount; }
    public void setBreedCount(int breedCount) { this.breedCount = breedCount; }
    public Instant getLastFedAt() { return lastFedAt; }
    public void setLastFedAt(Instant lastFedAt) { this.lastFedAt = lastFedAt; }
    public Instant getLastHarvest() { return lastHarvest; }
    public void setLastHarvest(Instant lastHarvest) { this.lastHarvest = lastHarvest; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
