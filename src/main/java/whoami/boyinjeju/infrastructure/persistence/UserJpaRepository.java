package whoami.boyinjeju.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import whoami.boyinjeju.domain.user.User;

interface UserJpaRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
}
