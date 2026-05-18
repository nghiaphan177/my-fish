package asia.rgp.myfish.adapter.out.messaging;

import asia.rgp.myfish.application.port.out.QuestEventPublisher;
import java.util.UUID;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class QuestEventPublisherImpl implements QuestEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public QuestEventPublisherImpl(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishFishFedEvent(UUID userId, int amount) {
        String message = String.format("{\"action\": \"EVENT_FISH_FED\", \"userId\": \"%s\", \"amount\": %d}", userId, amount);
        kafkaTemplate.send("user-actions", userId.toString(), message);
    }
}
