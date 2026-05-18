package asia.rgp.myfish.application.port.in;

import java.util.UUID;

public interface FeedFishUseCase {
    void feedFish(UUID userId, UUID fishId, String foodType);
}
