package dev.poom.promoguard.redemption;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/redemptions")
public class RedemptionController {

    public record RedeemRequest(
            @NotBlank String code,
            @NotBlank @Size(max = 50) String userId,
            @NotBlank @Size(max = 50) String orderId) {
    }

    public record RedemptionResponse(long id, String code, String userId, String orderId, long amount) {
    }

    private final RedemptionService service;

    public RedemptionController(RedemptionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RedemptionResponse redeem(@Valid @RequestBody RedeemRequest request) {
        Redemption r = service.redeem(request.code(), request.userId(), request.orderId());
        return new RedemptionResponse(r.getId(), request.code(), r.getUserId(), r.getOrderId(), r.getAmount());
    }
}
