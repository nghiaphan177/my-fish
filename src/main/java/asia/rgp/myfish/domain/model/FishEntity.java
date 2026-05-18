package asia.rgp.myfish.domain.model;

import asia.rgp.myfish.domain.enums.FishStatus;
import java.time.Instant;
import java.util.UUID;

public record FishEntity(
    UUID id,
    UUID userId,
    int tier,
    FishDNA dna,
    int currentLevel,
    int currentExp,
    int hungerPoints,
    int fedCount,
    int breedCount,
    Instant lastFedAt,
    Instant lastHarvest,
    FishStatus status
) {
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private UUID id;
        private UUID userId;
        private int tier;
        private FishDNA dna;
        private int currentLevel = 1;
        private int currentExp = 0;
        private int hungerPoints = 100;
        private int fedCount = 0;
        private int breedCount = 0;
        private Instant lastFedAt;
        private Instant lastHarvest;
        private FishStatus status = FishStatus.NORMAL;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder tier(int tier) { this.tier = tier; return this; }
        public Builder dna(FishDNA dna) { this.dna = dna; return this; }
        public Builder currentLevel(int currentLevel) { this.currentLevel = currentLevel; return this; }
        public Builder currentExp(int currentExp) { this.currentExp = currentExp; return this; }
        public Builder hungerPoints(int hungerPoints) { this.hungerPoints = hungerPoints; return this; }
        public Builder fedCount(int fedCount) { this.fedCount = fedCount; return this; }
        public Builder breedCount(int breedCount) { this.breedCount = breedCount; return this; }
        public Builder lastFedAt(Instant lastFedAt) { this.lastFedAt = lastFedAt; return this; }
        public Builder lastHarvest(Instant lastHarvest) { this.lastHarvest = lastHarvest; return this; }
        public Builder status(FishStatus status) { this.status = status; return this; }

        public FishEntity build() {
            return new FishEntity(id, userId, tier, dna, currentLevel, currentExp, hungerPoints, fedCount, breedCount, lastFedAt, lastHarvest, status);
        }
    }
}
