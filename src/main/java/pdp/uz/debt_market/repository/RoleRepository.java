package pdp.uz.debt_market.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pdp.uz.debt_market.entity.RoleEntity;
import pdp.uz.debt_market.entity.enums.UserRole;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Integer> {
    Optional<RoleEntity> findByRole(UserRole role);

    List<RoleEntity> findByRoleContains(UserRole role);

    List<RoleEntity> findAllByRoleContains(UserRole role);
}
