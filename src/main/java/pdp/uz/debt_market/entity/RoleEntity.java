package pdp.uz.debt_market.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.entity.enums.UserRole;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "roles")
public class RoleEntity {

    @Id
    private int id;

    @Enumerated(EnumType.STRING)
    private UserRole role;
}
