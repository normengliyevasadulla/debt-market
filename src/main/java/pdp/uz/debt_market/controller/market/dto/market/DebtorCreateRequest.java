package pdp.uz.debt_market.controller.market.dto.market;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DebtorCreateRequest {
    private int userId;
    private int marketId;
    private double amount;
}

