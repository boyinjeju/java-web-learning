package whoami.boyinjeju.application.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import whoami.boyinjeju.domain.auth.Credential;
import whoami.boyinjeju.domain.auth.CredentialRepository;
import whoami.boyinjeju.domain.user.DuplicateEmailException;
import whoami.boyinjeju.domain.user.User;
import whoami.boyinjeju.domain.user.UserRepository;

@Service
public class SignUpService {

    private final UserRepository userRepository;
    private final CredentialRepository credentialRepository;
    private final PasswordEncoder passwordEncoder;

    public SignUpService(UserRepository userRepository,
                         CredentialRepository credentialRepository,
                         PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.credentialRepository = credentialRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public SignUpResult signUp(SignUpCommand command) {
        if (userRepository.existsByEmail(User.normalizeEmail(command.email()))) {
            throw new DuplicateEmailException();
        }
        User user = userRepository.save(User.register(command.email(), command.name()));
        credentialRepository.save(Credential.local(user, passwordEncoder.encode(command.password())));
        return new SignUpResult(user.getId(), user.getEmail(), user.getName());
    }
}
