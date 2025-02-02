package pdp.uz.debt_market.controller.user.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.entity.enums.UserRole;

@Data
@NoArgsConstructor
public class RoleResponse {
    private int id;
    private UserRole role;
}
