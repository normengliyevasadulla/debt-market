package pdp.uz.debt_market.controller.user.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class UserDebtResponse {
    private Integer marketId;
    private String marketName;
    private List<DebtPerUserResponse> debts;
    private double totalTakenAmount;
    private double totalCurrentAmount;
}
