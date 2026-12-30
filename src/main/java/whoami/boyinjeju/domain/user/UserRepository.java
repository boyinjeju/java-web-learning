package whoami.boyinjeju.domain.user;

public interface UserRepository {

    boolean existsByEmail(String email);

    /**
     * @throws DuplicateEmailException 이메일이 이미 사용 중인 경우
     */
    User save(User user);
}
