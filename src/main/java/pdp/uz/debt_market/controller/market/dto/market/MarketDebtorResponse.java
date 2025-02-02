package pdp.uz.debt_market.controller.market.dto.market;

import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.controller.user.dto.DebtPerUserResponse;

import java.util.List;

@Data
@NoArgsConstructor
public class MarketDebtorResponse {
    private double takenAmount;
    private double currentAmount;
    private int id;
    private String name;
    private String phoneNumber;
    private List<DebtPerUserResponse> debts;
}
