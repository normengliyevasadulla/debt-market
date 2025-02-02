package pdp.uz.debt_market.controller.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DebtWithdrawRequest {
    private int debtId;
    private double amount;
}
