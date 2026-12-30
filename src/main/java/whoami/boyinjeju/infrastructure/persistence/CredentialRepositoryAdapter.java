package whoami.boyinjeju.infrastructure.persistence;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import whoami.boyinjeju.domain.auth.AuthProvider;
import whoami.boyinjeju.domain.auth.Credential;
import whoami.boyinjeju.domain.auth.CredentialRepository;

@Repository
class CredentialRepositoryAdapter implements CredentialRepository {

    private final CredentialJpaRepository jpaRepository;

    CredentialRepositoryAdapter(CredentialJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Credential save(Credential credential) {
        return jpaRepository.save(credential);
    }

    @Override
    public Optional<Credential> findLocalByEmail(String email) {
        return jpaRepository.findByEmailAndProvider(email, AuthProvider.LOCAL);
    }
}
