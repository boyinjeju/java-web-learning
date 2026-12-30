package whoami.boyinjeju.infrastructure.security;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.jwt")
public record JwtProperties(String secret, Duration accessTokenTtl) {

    @Override
    public String toString() {
        return "JwtProperties[accessTokenTtl=" + accessTokenTtl + "]";
    }
}
