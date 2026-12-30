package whoami.boyinjeju.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import whoami.boyinjeju.domain.auth.Credential;

interface CredentialJpaRepository extends JpaRepository<Credential, Long> {
}
