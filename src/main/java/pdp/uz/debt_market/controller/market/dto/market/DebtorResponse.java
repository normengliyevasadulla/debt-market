package pdp.uz.debt_market.controller.market.dto.market;

import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.controller.market.dto.admin.MarketResponse;
import pdp.uz.debt_market.controller.user.dto.UserResponse;
import pdp.uz.debt_market.entity.enums.DebtState;

@Data
@NoArgsConstructor
public class DebtorResponse {
     private int id;
     private UserResponse user;
     private MarketResponse market;
     private double takenAmount;
     private double currentAmount;
     private DebtState debtState;
}
