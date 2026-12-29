package whoami.boyinjeju.ui.example;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Example", description = "예제 API")
@RestController
@RequestMapping("/api/v1/example")
public class HelloWorldController {

    @Operation(summary = "Hello, World", description = "\"Hello, World\" 문자열을 반환합니다.")
    @GetMapping("/hello-world")
    public String helloWorld() {
        return "Hello, World";
    }
}
