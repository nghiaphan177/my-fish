package asia.rgp.myfish.application.port.out;

import java.util.UUID;
import asia.rgp.myfish.domain.model.UserWallet;

public interface UserWalletPort {
    UserWallet getWallet(UUID userId);
    void addBalance(UUID userId, String currencyType, long amount);
    int deductBalance(UUID userId, String currencyType, long amount);
}
