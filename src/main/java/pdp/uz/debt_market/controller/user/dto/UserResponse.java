package pdp.uz.debt_market.controller.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.controller.market.dto.admin.MarketResponse;
import pdp.uz.debt_market.entity.AttachmentEntity;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private int id;
    private String name;
    private String phoneNumber;
    private String password;
    private List<RoleResponse> roles = new ArrayList<>();
    private List<MarketResponse> markets = new ArrayList<>();
    private AttachmentEntity attachmentEntity;
}
