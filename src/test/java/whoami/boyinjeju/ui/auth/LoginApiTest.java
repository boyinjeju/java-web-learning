package whoami.boyinjeju.ui.auth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import whoami.boyinjeju.application.user.SignUpCommand;
import whoami.boyinjeju.application.user.SignUpService;

@SpringBootTest
@AutoConfigureMockMvc
class LoginApiTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private SignUpService signUpService;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void signUp() {
        signUpService.signUp(new SignUpCommand("user@example.com", "password123!", "tester"));
    }

    @AfterEach
    void cleanUp() {
        jdbc.update("delete from user_credentials");
        jdbc.update("delete from users");
    }

    @Test
    void issuesSecureHttpOnlyCookieThatAuthenticates() {
        MvcTestResult result = login("User@Example.com", "password123!");

        assertThat(result).hasStatusOk();
        Cookie cookie = result.getResponse().getCookie("access_token");
        assertThat(cookie).isNotNull();
        assertThat(cookie.isHttpOnly()).isTrue();
        assertThat(cookie.getSecure()).isTrue();
        assertThat(mvc.get().uri("/api/v1/users/me").cookie(cookie)).hasStatusOk();
    }

    @Test
    void rejectsWrongPasswordAndUnknownEmail() {
        assertThat(login("user@example.com", "wrong-password")).hasStatus(HttpStatus.UNAUTHORIZED);
        assertThat(login("nobody@example.com", "password123!")).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void rejectsTamperedCookie() {
        assertThat(mvc.get().uri("/api/v1/users/me").cookie(new Cookie("access_token", "invalid")))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void rejectsLoginWithoutCsrfToken() {
        assertThat(mvc.post().uri("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"email":"user@example.com","password":"password123!"}
                        """))
                .hasStatus(HttpStatus.FORBIDDEN);
    }

    private MvcTestResult login(String email, String password) {
        return mvc.post().uri("/api/v1/auth/login")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"email":"%s","password":"%s"}
                        """.formatted(email, password))
                .exchange();
    }
}
