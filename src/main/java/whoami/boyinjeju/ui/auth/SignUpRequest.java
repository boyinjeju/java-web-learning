package whoami.boyinjeju.ui.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.nio.charset.StandardCharsets;
import whoami.boyinjeju.application.user.SignUpCommand;

public record SignUpRequest(
        @NotBlank @Email @Size(max = 254) String email,
        @NotBlank @Size(min = 8, max = 64) String password,
        @NotBlank @Size(max = 50) String name) {

    public SignUpRequest {
        email = email == null ? null : email.strip();
    }

    /** BCrypt는 72바이트까지만 처리한다. */
    @Schema(hidden = true)
    @AssertTrue(message = "비밀번호는 UTF-8 기준 72바이트 이하여야 합니다.")
    public boolean isPasswordWithinByteLimit() {
        return password == null || password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }

    SignUpCommand toCommand() {
        return new SignUpCommand(email, password, name);
    }

    @Override
    public String toString() {
        return "SignUpRequest[password=****]";
    }
}
