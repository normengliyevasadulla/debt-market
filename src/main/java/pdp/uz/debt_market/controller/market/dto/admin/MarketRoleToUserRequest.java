package pdp.uz.debt_market.controller.market.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarketRoleToUserRequest {
    int userId;
    int marketId;
}
