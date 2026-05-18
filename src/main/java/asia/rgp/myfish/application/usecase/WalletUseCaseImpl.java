package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.application.port.in.WalletUseCase;
import asia.rgp.myfish.application.port.out.UserWalletPort;
import asia.rgp.myfish.domain.enums.CurrencyType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class WalletUseCaseImpl implements WalletUseCase {
    private final UserWalletPort userWalletPort;

    public WalletUseCaseImpl(UserWalletPort userWalletPort) {
        this.userWalletPort = userWalletPort;
    }

    @Override
    @Transactional
    public void addCurrency(UUID userId, CurrencyType type, long amount) {
        if (amount <= 0) return;
        userWalletPort.addBalance(userId, type.name(), amount);
    }

    @Override
    @Transactional
    public boolean deductCurrency(UUID userId, CurrencyType type, long amount) {
        if (amount <= 0) return true;
        int rowsAffected = userWalletPort.deductBalance(userId, type.name(), amount);
        return rowsAffected > 0;
    }
}
