package pdp.uz.debt_market.controller.user.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.entity.enums.UserRole;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class UserRequest {
    private String name;
    private String phoneNumber;
    private String password;
    private List<UserRole> roles = new ArrayList<>();
}
