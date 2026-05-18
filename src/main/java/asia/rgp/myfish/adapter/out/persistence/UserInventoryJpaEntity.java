package asia.rgp.myfish.adapter.out.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.UUID;

@Entity
@Table(name = "user_inventories")
public class UserInventoryJpaEntity {
    @Id
    private UUID id;
    private UUID userId;
    private String itemTemplateId;
    private String category;
    private int quantity;
    @jakarta.persistence.Column(name = "is_bound")
    private boolean bound;
    
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    private String decorState;

    public UserInventoryJpaEntity() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getItemTemplateId() { return itemTemplateId; }
    public void setItemTemplateId(String itemTemplateId) { this.itemTemplateId = itemTemplateId; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public boolean isBound() { return bound; }
    public void setBound(boolean bound) { this.bound = bound; }
    public String getDecorState() { return decorState; }
    public void setDecorState(String decorState) { this.decorState = decorState; }
}
