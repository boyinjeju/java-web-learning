package whoami.boyinjeju.ui.example;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import whoami.boyinjeju.infrastructure.security.JwtConfig;
import whoami.boyinjeju.infrastructure.security.SecurityConfig;

@WebMvcTest(HelloWorldController.class)
@Import({SecurityConfig.class, JwtConfig.class})
class HelloWorldControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void returnsHelloWorld() {
        assertThat(mvc.get().uri("/api/v1/example/hello-world"))
                .hasStatusOk()
                .hasBodyTextEqualTo("Hello, World");
    }
}
