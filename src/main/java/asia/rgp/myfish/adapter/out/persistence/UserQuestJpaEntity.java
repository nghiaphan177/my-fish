package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "user_quests")
public class UserQuestJpaEntity {
    @Id
    private UUID id;
    private UUID userId;
    private String questId;
    private int progress;
    private String status; // e.g. IN_PROGRESS, COMPLETED, REWARDED
    private Instant resetAt;

    public UserQuestJpaEntity() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getQuestId() { return questId; }
    public void setQuestId(String questId) { this.questId = questId; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Instant getResetAt() { return resetAt; }
    public void setResetAt(Instant resetAt) { this.resetAt = resetAt; }
}
