package pdp.uz.debt_market.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pdp.uz.debt_market.entity.DebtorEntity;

import java.util.List;

@Repository
public interface DebtRepository extends JpaRepository<DebtorEntity,Integer> {
    List<DebtorEntity> findAllDebtorsByUser_id(Integer userId);
    List<DebtorEntity> findAllDebtorsByUser_idAndMarket_id(Integer userId, Integer marketId);
    List<DebtorEntity> findAllDebtorsByMarket_Id(Integer marketId);
 }
