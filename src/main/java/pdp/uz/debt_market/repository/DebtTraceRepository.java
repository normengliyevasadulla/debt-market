package pdp.uz.debt_market.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pdp.uz.debt_market.entity.DebtorTraceEntity;

@Repository
public interface DebtTraceRepository extends JpaRepository<DebtorTraceEntity,Integer> {

}
