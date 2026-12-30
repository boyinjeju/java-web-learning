package whoami.boyinjeju.infrastructure.persistence;

import java.util.Locale;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;
import whoami.boyinjeju.domain.user.DuplicateEmailException;
import whoami.boyinjeju.domain.user.User;
import whoami.boyinjeju.domain.user.UserRepository;

@Repository
class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;

    UserRepositoryAdapter(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        try {
            return jpaRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException e) {
            // 동시 가입 요청은 사전 검사를 통과할 수 있으므로 DB 제약 위반을 변환한다.
            String cause = String.valueOf(e.getMostSpecificCause().getMessage()).toLowerCase(Locale.ROOT);
            if (cause.contains("uk_users_email")) {
                throw new DuplicateEmailException();
            }
            throw e;
        }
    }
}
