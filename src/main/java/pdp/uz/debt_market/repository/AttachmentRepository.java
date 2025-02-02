package pdp.uz.debt_market.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pdp.uz.debt_market.entity.AttachmentEntity;

public interface AttachmentRepository extends JpaRepository<AttachmentEntity,Integer> {
}
