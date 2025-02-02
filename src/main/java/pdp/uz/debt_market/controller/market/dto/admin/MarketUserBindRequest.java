package pdp.uz.debt_market.controller.market.dto.admin;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MarketUserBindRequest {
    private int userId;
    private int marketId;
}
