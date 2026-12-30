package whoami.boyinjeju.ui.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import whoami.boyinjeju.application.auth.AuthCookieNames;
import whoami.boyinjeju.application.auth.LoginResult;
import whoami.boyinjeju.application.auth.LoginService;
import whoami.boyinjeju.application.user.SignUpResult;
import whoami.boyinjeju.application.user.SignUpService;

@Tag(name = "Auth", description = "인증 API")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final SignUpService signUpService;

    private final LoginService loginService;

    public AuthController(SignUpService signUpService, LoginService loginService) {
        this.signUpService = signUpService;
        this.loginService = loginService;
    }

    @Operation(summary = "로그인", description = "성공하면 액세스 토큰을 HttpOnly, Secure 쿠키로 발급합니다.")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResult result = loginService.login(request.email(), request.password());
        ResponseCookie cookie = ResponseCookie.from(AuthCookieNames.ACCESS_TOKEN, result.token().value())
                .httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .path("/")
                .maxAge(result.token().ttl())
                .build();
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .header(HttpHeaders.CACHE_CONTROL, "no-store")
                .body(new LoginResponse(result.userId()));
    }

    @Operation(summary = "회원 가입", description = "이메일과 비밀번호로 직접 가입합니다.")
    @PostMapping("/sign-up")
    @ResponseStatus(HttpStatus.CREATED)
    public SignUpResult signUp(@Valid @RequestBody SignUpRequest request) {
        return signUpService.signUp(request.toCommand());
    }
}
