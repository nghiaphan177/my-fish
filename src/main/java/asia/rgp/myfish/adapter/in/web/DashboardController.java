package asia.rgp.myfish.adapter.in.web;

import asia.rgp.myfish.application.port.out.UserWalletPort;
import asia.rgp.myfish.adapter.out.persistence.UserFishRepository;
import asia.rgp.myfish.adapter.out.persistence.UserAquariumRepository;
import asia.rgp.myfish.adapter.out.persistence.UserQuestRepository;
import asia.rgp.myfish.adapter.out.persistence.UserInventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DashboardController {

    private final UserWalletPort walletPort;
    private final UserFishRepository fishRepository;
    private final UserAquariumRepository aquariumRepository;
    private final UserQuestRepository questRepository;
    private final UserInventoryRepository inventoryRepository;

    @GetMapping("/{userId}")
    public DashboardResponse getDashboard(@PathVariable UUID userId) {
        var wallet = walletPort.getWallet(userId);
        var fishes = fishRepository.findByUserId(userId);
        if (fishes.isEmpty()) {
            for (int i = 0; i < 3; i++) {
                var f = new asia.rgp.myfish.adapter.out.persistence.UserFishJpaEntity();
                f.setId(UUID.randomUUID());
                f.setUserId(userId);
                f.setTier(i + 1);
                f.setDnaSequence("{\"sequence\": \"11" + i + "11\"}");
                f.setCurrentLevel(1);
                f.setCurrentExp(0);
                f.setHungerPoints(100);
                f.setFedCount(0);
                f.setBreedCount(0);
                f.setLastFedAt(java.time.Instant.now());
                f.setStatus("ALIVE");
                fishRepository.save(f);
            }
            fishes = fishRepository.findByUserId(userId);
        }

        var aquarium = aquariumRepository.findById(userId).orElseGet(() -> {
            var newAq = new asia.rgp.myfish.adapter.out.persistence.UserAquariumJpaEntity();
            newAq.setUserId(userId);
            newAq.setLevel(1);
            newAq.setCleanliness(100);
            newAq.setDecoScore(0);
            newAq.setLastCleanedAt(java.time.Instant.now());
            return aquariumRepository.save(newAq);
        });

        var quests = questRepository.findByUserIdAndStatus(userId, "IN_PROGRESS");
        if (quests.isEmpty()) {
            var q = new asia.rgp.myfish.adapter.out.persistence.UserQuestJpaEntity();
            q.setId(UUID.randomUUID());
            q.setUserId(userId);
            q.setQuestId("Cho cá ăn 5 lần");
            q.setProgress(0);
            q.setStatus("IN_PROGRESS");
            q.setResetAt(java.time.Instant.now().plusSeconds(86400));
            questRepository.save(q);
            quests = questRepository.findByUserIdAndStatus(userId, "IN_PROGRESS");
        }

        var inventory = inventoryRepository.findAll(); // Simplified for MVP
        
        return new DashboardResponse(wallet, fishes, aquarium, quests, inventory);
    }
    
    @Data
    public static class DashboardResponse {
        private final Object wallet;
        private final Object fishes;
        private final Object aquarium;
        private final Object quests;
        private final Object inventory;
    }
}
