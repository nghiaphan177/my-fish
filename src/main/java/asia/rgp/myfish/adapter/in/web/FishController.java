package asia.rgp.myfish.adapter.in.web;

import asia.rgp.myfish.application.port.in.BreedingUseCase;
import asia.rgp.myfish.application.port.in.FeedFishUseCase;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.UUID;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/fishes")
public class FishController {

    private final BreedingUseCase breedingUseCase;
    private final FeedFishUseCase feedFishUseCase;

    public FishController(BreedingUseCase breedingUseCase, FeedFishUseCase feedFishUseCase) {
        this.breedingUseCase = breedingUseCase;
        this.feedFishUseCase = feedFishUseCase;
    }

    @PostMapping("/{fishId}/feed")
    public ResponseEntity<Void> feedFish(
            @PathVariable UUID fishId,
            @RequestBody Map<String, String> request) {
        
        UUID userId = UUID.fromString(request.get("userId"));
        String foodType = request.get("foodType");
        
        feedFishUseCase.feedFish(userId, fishId, foodType);
        return ResponseEntity.ok().build();
    }
}
