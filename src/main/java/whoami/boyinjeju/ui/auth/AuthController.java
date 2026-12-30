package whoami.boyinjeju.ui.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import whoami.boyinjeju.application.user.SignUpResult;
import whoami.boyinjeju.application.user.SignUpService;

@Tag(name = "Auth", description = "인증 API")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final SignUpService signUpService;

    public AuthController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    @Operation(summary = "회원 가입", description = "이메일과 비밀번호로 직접 가입합니다.")
    @PostMapping("/sign-up")
    @ResponseStatus(HttpStatus.CREATED)
    public SignUpResult signUp(@Valid @RequestBody SignUpRequest request) {
        return signUpService.signUp(request.toCommand());
    }
}
