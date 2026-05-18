package asia.rgp.myfish.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;

public interface UserQuestRepository extends JpaRepository<UserQuestJpaEntity, UUID> {
    List<UserQuestJpaEntity> findByUserIdAndStatus(UUID userId, String status);
}
