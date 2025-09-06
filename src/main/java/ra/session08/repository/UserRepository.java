package ra.session08.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.session08.model.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
