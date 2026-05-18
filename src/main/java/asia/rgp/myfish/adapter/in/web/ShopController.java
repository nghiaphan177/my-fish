package asia.rgp.myfish.adapter.in.web;

import asia.rgp.myfish.application.usecase.ShopUseCaseImpl;
import asia.rgp.myfish.domain.enums.CurrencyType;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/shop")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ShopController {

    private final ShopUseCaseImpl shopUseCase;

    @PostMapping("/buy")
    public ResponseEntity<?> buyItem(@RequestBody BuyRequest request) {
        boolean success = shopUseCase.buyItem(
            request.getUserId(), 
            request.getItemId(), 
            request.getCurrencyType(), 
            request.getPrice(), 
            request.getQuantity()
        );
        
        if (success) {
            return ResponseEntity.ok(new BuyResponse("SUCCESS", "Item purchased successfully"));
        } else {
            return ResponseEntity.badRequest().body(new BuyResponse("FAILED", "Not enough currency"));
        }
    }
    
    @Data
    public static class BuyRequest {
        private UUID userId;
        private String itemId;
        private CurrencyType currencyType;
        private long price;
        private int quantity;
    }
    
    @Data
    public static class BuyResponse {
        private final String status;
        private final String message;
    }
}
