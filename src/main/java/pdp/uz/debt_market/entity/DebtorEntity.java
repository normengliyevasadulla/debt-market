package pdp.uz.debt_market.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import pdp.uz.debt_market.entity.enums.DebtState;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "debtor")
public class DebtorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private MarketEntity market;
    private double takenAmount;
    private double currentAmount;

    @Enumerated(EnumType.STRING)
    private DebtState debtState;

    public DebtorEntity(UserEntity user, MarketEntity market, double amount, DebtState debtState) {
        this.user = user;
        this.market = market;
        this.takenAmount = amount;
        this.currentAmount = amount;
        this.debtState = debtState;
    }
}
