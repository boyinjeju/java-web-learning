package whoami.boyinjeju.ui.auth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

@SpringBootTest
@AutoConfigureMockMvc
class SignUpApiTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private JdbcTemplate jdbc;

    @AfterEach
    void cleanUp() {
        jdbc.update("delete from user_credentials");
        jdbc.update("delete from users");
    }

    @Test
    void signsUpAndStoresHashedPassword() {
        assertThat(signUp("User@Example.com", "password123!")).hasStatus(HttpStatus.CREATED)
                .bodyJson().extractingPath("$.email").isEqualTo("user@example.com");

        String hash = jdbc.queryForObject("select password_hash from user_credentials", String.class);
        assertThat(hash).startsWith("{bcrypt}").doesNotContain("password123!");
    }

    @Test
    void rejectsDuplicateEmail() {
        assertThat(signUp("user@example.com", "password123!")).hasStatus(HttpStatus.CREATED);
        assertThat(signUp("USER@example.com", "password123!")).hasStatus(HttpStatus.CONFLICT);
    }

    @Test
    void rejectsShortPassword() {
        assertThat(signUp("user@example.com", "short")).hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    void rejectsPasswordOverBcryptByteLimit() {
        assertThat(signUp("user@example.com", "가".repeat(25))).hasStatus(HttpStatus.BAD_REQUEST);
    }

    private MvcTestResult signUp(String email, String password) {
        return mvc.post().uri("/api/v1/auth/sign-up")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"email":"%s","password":"%s","name":"tester"}
                        """.formatted(email, password))
                .exchange();
    }
}
