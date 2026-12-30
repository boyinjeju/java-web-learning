package whoami.boyinjeju.infrastructure.security;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.util.WebUtils;
import whoami.boyinjeju.application.auth.AuthCookieNames;

/** 액세스 토큰 쿠키를 인증 요청으로 변환한다. */
class CookieBearerTokenConverter implements AuthenticationConverter {

    private final RequestMatcher publicEndpoints;

    CookieBearerTokenConverter(RequestMatcher publicEndpoints) {
        this.publicEndpoints = publicEndpoints;
    }

    @Override
    public Authentication convert(HttpServletRequest request) {
        // 만료된 쿠키가 남아 있어도 공개 API(재로그인 등)는 막지 않는다.
        if (publicEndpoints.matches(request)) {
            return null;
        }
        Cookie cookie = WebUtils.getCookie(request, AuthCookieNames.ACCESS_TOKEN);
        if (cookie == null || cookie.getValue().isBlank()) {
            return null;
        }
        return new BearerTokenAuthenticationToken(cookie.getValue());
    }
}
