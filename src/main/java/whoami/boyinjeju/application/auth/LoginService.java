package whoami.boyinjeju.application.auth;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import whoami.boyinjeju.domain.auth.Credential;
import whoami.boyinjeju.domain.auth.CredentialRepository;
import whoami.boyinjeju.domain.auth.InvalidCredentialsException;
import whoami.boyinjeju.domain.user.User;
import whoami.boyinjeju.domain.user.UserStatus;

@Service
public class LoginService {

    private final CredentialRepository credentialRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenIssuer accessTokenIssuer;
    private final String dummyHash;

    public LoginService(CredentialRepository credentialRepository,
                        PasswordEncoder passwordEncoder,
                        AccessTokenIssuer accessTokenIssuer) {
        this.credentialRepository = credentialRepository;
        this.passwordEncoder = passwordEncoder;
        this.accessTokenIssuer = accessTokenIssuer;
        this.dummyHash = passwordEncoder.encode(UUID.randomUUID().toString());
    }

    @Transactional(readOnly = true)
    public LoginResult login(String email, String password) {
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new InvalidCredentialsException();
        }
        Optional<Credential> credential =
                credentialRepository.findLocalByEmail(User.normalizeEmail(email));
        // 계정이 없어도 해시 비교를 수행해 응답 시간으로 가입 여부가 드러나지 않게 한다.
        boolean matches = passwordEncoder.matches(password,
                credential.map(Credential::getPasswordHash).orElse(dummyHash));
        User user = credential
                .filter(c -> matches)
                .map(Credential::getUser)
                .filter(u -> u.getStatus() == UserStatus.ACTIVE)
                .orElseThrow(InvalidCredentialsException::new);
        return new LoginResult(user.getId(), accessTokenIssuer.issue(user.getId()));
    }
}
