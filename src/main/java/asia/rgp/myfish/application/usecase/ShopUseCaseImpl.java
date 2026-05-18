package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.adapter.out.persistence.UserInventoryJpaEntity;
import asia.rgp.myfish.adapter.out.persistence.UserInventoryRepository;
import asia.rgp.myfish.application.port.in.WalletUseCase;
import asia.rgp.myfish.domain.enums.CurrencyType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class ShopUseCaseImpl {
    private final WalletUseCase walletUseCase;
    private final UserInventoryRepository inventoryRepository;

    public ShopUseCaseImpl(WalletUseCase walletUseCase, UserInventoryRepository inventoryRepository) {
        this.walletUseCase = walletUseCase;
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public boolean buyItem(UUID userId, String itemId, CurrencyType currencyType, long price, int quantity) {
        // 1. Trừ tiền
        boolean deducted = walletUseCase.deductCurrency(userId, currencyType, price * quantity);
        if (!deducted) return false; // Không đủ tiền
        
        // 2. Thêm vào túi đồ
        var inventoryOpt = inventoryRepository.findByUserIdAndItemTemplateIdAndBound(userId, itemId, true);
        if (inventoryOpt.isPresent()) {
            var inventory = inventoryOpt.get();
            inventory.setQuantity(inventory.getQuantity() + quantity);
            inventoryRepository.save(inventory);
        } else {
            var newInventory = new UserInventoryJpaEntity();
            newInventory.setId(UUID.randomUUID());
            newInventory.setUserId(userId);
            newInventory.setItemTemplateId(itemId);
            newInventory.setCategory("ITEM");
            newInventory.setQuantity(quantity);
            newInventory.setBound(true);
            inventoryRepository.save(newInventory);
        }
        return true;
    }
}
