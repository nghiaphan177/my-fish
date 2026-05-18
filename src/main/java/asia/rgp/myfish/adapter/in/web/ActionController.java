package asia.rgp.myfish.adapter.in.web;

import asia.rgp.myfish.adapter.out.persistence.UserFishRepository;
import asia.rgp.myfish.adapter.out.persistence.UserAquariumRepository;
import asia.rgp.myfish.application.port.out.UserWalletPort;
import asia.rgp.myfish.domain.enums.CurrencyType;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.time.Instant;

@RestController
@RequestMapping("/api/v1/actions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ActionController {

    private final UserFishRepository fishRepository;
    private final UserAquariumRepository aquariumRepository;
    private final UserWalletPort walletPort;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping("/feed")
    @Transactional
    public ResponseEntity<?> feedFishes(@RequestBody ActionRequest request) {
        // Cho ăn tốn 10 Vàng
        int deducted = walletPort.deductBalance(request.getUserId(), CurrencyType.GOLD.name(), 10);
        if (deducted == 0) {
            return ResponseEntity.badRequest().body("Not enough GOLD to feed fishes");
        }

        // Tăng độ no cho tất cả cá của user
        var fishes = fishRepository.findByUserId(request.getUserId());
        for (var fish : fishes) {
            fish.setHungerPoints(Math.min(100, fish.getHungerPoints() + 50));
            fishRepository.save(fish);
        }

        // Bắn event Kafka cho hệ thống Quest
        sendQuestEvent(request.getUserId(), "EVENT_FISH_FED");

        return ResponseEntity.ok(new ActionResponse("SUCCESS", "Fishes fed successfully"));
    }

    @PostMapping("/clean")
    @Transactional
    public ResponseEntity<?> cleanAquarium(@RequestBody ActionRequest request) {
        var aquariumOpt = aquariumRepository.findById(request.getUserId());
        if (aquariumOpt.isPresent()) {
            var aquarium = aquariumOpt.get();
            aquarium.setCleanliness(100);
            aquarium.setLastCleanedAt(Instant.now());
            aquariumRepository.save(aquarium);

            // Bắn event Kafka cho hệ thống Quest
            sendQuestEvent(request.getUserId(), "EVENT_AQUARIUM_CLEANED");

            return ResponseEntity.ok(new ActionResponse("SUCCESS", "Aquarium cleaned"));
        }
        return ResponseEntity.badRequest().body("Aquarium not found");
    }

    @PostMapping("/collect-gold")
    @Transactional
    public ResponseEntity<?> collectGold(@RequestBody ActionRequest request) {
        // Cộng 5 Vàng
        walletPort.addBalance(request.getUserId(), CurrencyType.GOLD.name(), 5);
        
        // Bắn event
        sendQuestEvent(request.getUserId(), "EVENT_GOLD_COLLECTED");
        
        return ResponseEntity.ok(new ActionResponse("SUCCESS", "Gold collected"));
    }

    private void sendQuestEvent(UUID userId, String actionType) {
        String message = String.format("{\"userId\":\"%s\", \"action\":\"%s\"}", userId, actionType);
        kafkaTemplate.send("user-actions", message);
    }

    @Data
    public static class ActionRequest {
        private UUID userId;
    }

    @Data
    public static class ActionResponse {
        private final String status;
        private final String message;
    }
}
