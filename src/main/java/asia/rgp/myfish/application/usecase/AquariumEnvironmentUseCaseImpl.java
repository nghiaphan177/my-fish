package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.adapter.out.persistence.UserAquariumRepository;
import asia.rgp.myfish.application.port.in.WalletUseCase;
import asia.rgp.myfish.domain.enums.CurrencyType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class AquariumEnvironmentUseCaseImpl {
    private final UserAquariumRepository repository;
    private final WalletUseCase walletUseCase;

    public AquariumEnvironmentUseCaseImpl(UserAquariumRepository repository, WalletUseCase walletUseCase) {
        this.repository = repository;
        this.walletUseCase = walletUseCase;
    }

    @Transactional
    public void cleanAquarium(UUID userId) {
        int updated = repository.cleanAquarium(userId);
        if (updated > 0) {
            // Reward the user with Hearts when they clean their aquarium
            walletUseCase.addCurrency(userId, CurrencyType.HEART, 1);
        }
    }
}
