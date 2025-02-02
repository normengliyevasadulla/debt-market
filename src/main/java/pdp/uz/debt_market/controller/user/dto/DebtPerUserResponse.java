package pdp.uz.debt_market.controller.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.entity.enums.DebtState;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DebtPerUserResponse {
    private int id;
    private double takenAmount;
    private double currentAmount;
    private DebtState state;
}
