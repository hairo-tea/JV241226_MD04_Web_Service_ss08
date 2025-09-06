package ra.session08.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session08.model.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRoleName(String roleName);
}
