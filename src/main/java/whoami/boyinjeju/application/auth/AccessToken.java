package whoami.boyinjeju.application.auth;

import java.time.Duration;

public record AccessToken(String value, Duration ttl) {

    @Override
    public String toString() {
        return "AccessToken[value=****, ttl=" + ttl + "]";
    }
}
