package asia.rgp.myfish.adapter.out.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@lombok.RequiredArgsConstructor
public class QuestEventConsumer {
    private final asia.rgp.myfish.application.usecase.QuestUseCaseImpl questUseCase;
    private final com.fasterxml.jackson.databind.ObjectMapper objectMapper = new com.fasterxml.jackson.databind.ObjectMapper();

    @KafkaListener(topics = "user-actions", groupId = "quest-service-group")
    public void consumeUserAction(String message) {
        try {
            var node = objectMapper.readTree(message);
            var action = node.get("action").asText();
            var userId = java.util.UUID.fromString(node.get("userId").asText());
            questUseCase.processAction(userId, action);
        } catch (Exception e) {
            System.err.println("Failed to process quest event: " + e.getMessage());
        }
    }
}
