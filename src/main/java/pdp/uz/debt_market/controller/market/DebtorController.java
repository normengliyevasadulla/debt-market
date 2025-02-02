package pdp.uz.debt_market.controller.market;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pdp.uz.debt_market.controller.market.dto.market.DebtorCreateRequest;
import pdp.uz.debt_market.controller.market.dto.market.DebtorResponse;
import pdp.uz.debt_market.controller.user.dto.DebtPerUserResponse;
import pdp.uz.debt_market.service.DebtorService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/debtor")
public class DebtorController {
    private final DebtorService debtorService;

    @PostMapping("/add")
    public DebtorResponse addDebtor(@RequestBody DebtorCreateRequest debtorCreateRequest) {
        return debtorService.createDebtor(debtorCreateRequest);
    }

    @GetMapping("/user/{userId}/{marketId}")
    public List<DebtPerUserResponse> getUserMarketDebts(@PathVariable Integer userId, @PathVariable Integer marketId) {
        return debtorService.getMarketDebtors(userId, marketId);
    }

}
