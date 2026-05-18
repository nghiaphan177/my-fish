package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "quest_templates")
public class QuestTemplateJpaEntity {
    @Id
    private String id;
    private String questType;
    private String actionType;
    private int targetValue;
    
    @JdbcTypeCode(SqlTypes.JSON)
    private String rewards; // JSON string for rewards

    public QuestTemplateJpaEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getQuestType() { return questType; }
    public void setQuestType(String questType) { this.questType = questType; }
    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }
    public int getTargetValue() { return targetValue; }
    public void setTargetValue(int targetValue) { this.targetValue = targetValue; }
    public String getRewards() { return rewards; }
    public void setRewards(String rewards) { this.rewards = rewards; }
}
