package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.adapter.out.persistence.UserFishRepository;
import asia.rgp.myfish.adapter.out.persistence.UserAquariumRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LifecycleEngineUseCaseImpl {
    
    private static final Logger logger = LoggerFactory.getLogger(LifecycleEngineUseCaseImpl.class);
    private final UserFishRepository userFishRepository;
    private final UserAquariumRepository userAquariumRepository;

    public LifecycleEngineUseCaseImpl(UserFishRepository userFishRepository, UserAquariumRepository userAquariumRepository) {
        this.userFishRepository = userFishRepository;
        this.userAquariumRepository = userAquariumRepository;
    }

    // Chạy mỗi 1 phút để xử lý sinh thái của bể cá
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void processFishLifecycle() {
        logger.info("Running Lifecycle Engine...");

        // Giảm điểm đói (Hunger) của tất cả cá còn sống đi 5 điểm mỗi phút
        int hungryFishes = userFishRepository.decreaseHungerForAliveFishes(5);
        logger.info("Decreased hunger for {} fishes", hungryFishes);
        
        // Tăng EXP cho tất cả cá không bị đói (Hunger > 0)
        // Khi cá đầy bụng, cá mới lớn lên và sản sinh vàng
        int expIncreasedFishes = userFishRepository.increaseExpForFedFishes(10);
        logger.info("Increased EXP for {} well-fed fishes", expIncreasedFishes);
        
        // Giảm độ sạch của hồ cá đi 1 điểm mỗi phút
        int dirtiedAquariums = userAquariumRepository.decreaseCleanlinessForAll(1);
        logger.info("Decreased cleanliness for {} aquariums", dirtiedAquariums);
    }
}
