package asia.rgp.myfish.application.port.out;

import java.util.UUID;

public interface QuestEventPublisher {
    void publishFishFedEvent(UUID userId, int amount);
}
