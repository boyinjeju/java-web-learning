package whoami.boyinjeju.application.auth;

public record LoginResult(Long userId, AccessToken token) {
}
