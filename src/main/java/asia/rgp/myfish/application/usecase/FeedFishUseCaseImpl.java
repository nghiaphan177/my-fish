package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.application.port.in.FeedFishUseCase;
import asia.rgp.myfish.application.port.out.QuestEventPublisher;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeedFishUseCaseImpl implements FeedFishUseCase {

    private final QuestEventPublisher questEventPublisher;

    public FeedFishUseCaseImpl(QuestEventPublisher questEventPublisher) {
        this.questEventPublisher = questEventPublisher;
    }

    @Override
    @Transactional
    public void feedFish(UUID userId, UUID fishId, String foodType) {
        // Logic to update fish hunger points in DB goes here.
        // For example: fishRepository.feedFish(fishId, foodType);

        // Publish event to Kafka
        questEventPublisher.publishFishFedEvent(userId, 1);
    }
}
