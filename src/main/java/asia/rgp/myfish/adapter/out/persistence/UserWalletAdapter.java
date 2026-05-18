package asia.rgp.myfish.adapter.out.persistence;

import asia.rgp.myfish.application.port.out.UserWalletPort;
import asia.rgp.myfish.domain.model.UserWallet;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class UserWalletAdapter implements UserWalletPort {
    
    private final UserWalletRepository repository;

    public UserWalletAdapter(UserWalletRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserWallet getWallet(UUID userId) {
        return repository.findById(userId)
                .map(entity -> new UserWallet(entity.getUserId(), entity.getGold(), entity.getGem(), entity.getHeart(), entity.getPearl()))
                .orElseGet(() -> {
                    // Auto-create if not exists
                    UserWalletJpaEntity newEntity = new UserWalletJpaEntity(userId, 1000, 100, 0, 0);
                    repository.save(newEntity);
                    return new UserWallet(userId, 1000, 100, 0, 0);
                });
    }

    @Override
    public void addBalance(UUID userId, String currencyType, long amount) {
        // Ensure wallet exists
        getWallet(userId);
        
        switch (currencyType) {
            case "GOLD" -> repository.addGold(userId, amount);
            case "GEM" -> repository.addGem(userId, amount);
            case "HEART" -> repository.addHeart(userId, amount);
            case "PEARL" -> repository.addPearl(userId, amount);
            default -> throw new IllegalArgumentException("Unknown currency: " + currencyType);
        }
    }

    @Override
    public int deductBalance(UUID userId, String currencyType, long amount) {
        // Ensure wallet exists
        getWallet(userId);

        return switch (currencyType) {
            case "GOLD" -> repository.deductGold(userId, amount);
            case "GEM" -> repository.deductGem(userId, amount);
            case "HEART" -> repository.deductHeart(userId, amount);
            case "PEARL" -> repository.deductPearl(userId, amount);
            default -> throw new IllegalArgumentException("Unknown currency: " + currencyType);
        };
    }
}
