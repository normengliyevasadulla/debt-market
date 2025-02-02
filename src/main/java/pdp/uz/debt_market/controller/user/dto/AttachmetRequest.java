package pdp.uz.debt_market.controller.user.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
public class AttachmetRequest{
     private MultipartFile multipartFile;
}
