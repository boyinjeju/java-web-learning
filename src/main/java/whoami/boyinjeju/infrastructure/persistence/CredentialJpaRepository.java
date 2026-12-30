package whoami.boyinjeju.infrastructure.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import whoami.boyinjeju.domain.auth.AuthProvider;
import whoami.boyinjeju.domain.auth.Credential;

interface CredentialJpaRepository extends JpaRepository<Credential, Long> {

    @Query("""
            select c from Credential c join fetch c.user u
            where u.email = :email and c.provider = :provider
            """)
    Optional<Credential> findByEmailAndProvider(@Param("email") String email,
                                                @Param("provider") AuthProvider provider);
}
