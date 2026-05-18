package asia.rgp.myfish.application.port.in;

import java.util.UUID;
import asia.rgp.myfish.domain.enums.CurrencyType;

public interface WalletUseCase {
    void addCurrency(UUID userId, CurrencyType type, long amount);
    boolean deductCurrency(UUID userId, CurrencyType type, long amount);
}
