package asia.rgp.myfish.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.Optional;

public interface UserInventoryRepository extends JpaRepository<UserInventoryJpaEntity, UUID> {
    Optional<UserInventoryJpaEntity> findByUserIdAndItemTemplateIdAndBound(UUID userId, String itemTemplateId, boolean bound);
}
