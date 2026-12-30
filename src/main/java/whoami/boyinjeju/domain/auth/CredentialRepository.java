package whoami.boyinjeju.domain.auth;

import java.util.Optional;

public interface CredentialRepository {

    Credential save(Credential credential);

    Optional<Credential> findLocalByEmail(String email);
}
