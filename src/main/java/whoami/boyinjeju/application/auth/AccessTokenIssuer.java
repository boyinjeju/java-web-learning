package whoami.boyinjeju.application.auth;

public interface AccessTokenIssuer {

    AccessToken issue(Long userId);
}
