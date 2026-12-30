# CLAUDE.md

Java 25 / Spring Boot 4.2 기반의 Java 웹 학습 프로젝트. Gradle(Groovy DSL), Spring Security, JPA, PostgreSQL, Flyway, springdoc-openapi.

## 명령어

```bash
./gradlew build                                        # 컴파일 + 테스트 + JAR
./gradlew test                                         # 전체 테스트
./gradlew test --tests '*HelloWorldControllerTest'     # 단일 테스트 클래스
./gradlew bootRun                                      # http://localhost:8080
```

- 시스템 `gradle` 대신 항상 `./gradlew`를 사용한다.
- Swagger UI: `/swagger-ui.html`, OpenAPI JSON: `/v3/api-docs`

## 구조

- 루트 패키지: `whoami.boyinjeju` (`Application`은 여기에 둔다)
- DDD 계층: `ui.<기능>`, `application.<기능>`, `domain.<애그리거트>`, `infrastructure.<관심사>`
- 의존 방향: `ui` → `application` → `domain` ← `infrastructure`
- `domain`은 `ui`, `application`, `infrastructure`를 참조하지 않는다. JPA 어노테이션은 허용한다.
- 리포지토리 인터페이스는 `domain`, 구현은 `infrastructure`에 둔다.
- 테스트는 대상 클래스와 같은 패키지에 `*Test`로 둔다.

## 코드 규칙

- API 경로는 `/api/v1/<기능>/<리소스>` 형식, 소문자 kebab-case.
- 의존성은 `final` 필드 + 생성자 주입. 필드 `@Autowired`는 테스트에서만 쓴다.
- 요청/응답 DTO는 `record`를 사용하고, JPA 엔티티를 API에 직접 노출하지 않는다.
- 입력값이 있는 API는 Bean Validation으로 검증한다 (`spring-boot-starter-validation` 추가 필요).
- 새 API에는 `@Tag`, `@Operation`을 붙인다.
- 의존성 버전은 Spring Boot BOM에 맡긴다. BOM에 없는 것만 버전을 명시한다.

## DB

- 로컬 DB: `docker compose up -d` (`DB_PASSWORD` 필요), 실행에는 `JWT_SECRET`도 필요
- 스키마 변경은 새 Flyway 마이그레이션으로만 한다. 적용된 파일은 수정하지 않는다.
- 테스트는 H2(PostgreSQL 모드). PostgreSQL 전용 문법을 쓰면 Testcontainers 전환을 검토한다.

## 인증

- 토큰은 `access_token` HttpOnly·Secure 쿠키로만 주고받는다. 응답 본문이나 로그에 남기지 않는다.
- 쿠키 인증이므로 CSRF 보호를 끄지 않는다. 상태 변경 테스트에는 `.with(csrf())`를 사용한다.
- 공개 API는 `SecurityConfig`의 `publicEndpoints`에 추가한다.

## Spring Boot 4 주의점

Boot 3 예제를 그대로 옮기지 않는다.

- 웹 스타터는 `spring-boot-starter-webmvc`, 테스트는 `spring-boot-starter-webmvc-test`
- `@WebMvcTest`, `@AutoConfigureMockMvc`는 `org.springframework.boot.webmvc.test.autoconfigure` 패키지
- Jackson 3 기준: 핵심 패키지는 `tools.jackson.*` (어노테이션은 `com.fasterxml.jackson.annotation` 유지)

## 테스트

- 컨트롤러는 `@WebMvcTest` + `MockMvcTester`, 전체 연동이 필요할 때만 `@SpringBootTest`.
- 검증은 AssertJ를 사용한다.

## 작업 방식

- 작업 시작 전 `NOTES.md`를 읽고, 끝나면 결정·남은 작업·확인 결과를 갱신한다.
- 동작을 바꾸면 테스트를 함께 추가하거나 수정한다.
- 작업을 마치기 전에 `./gradlew build`를 실행하고, 실패하거나 실행하지 못했다면 그대로 알린다.
- 테스트를 삭제하거나 비활성화해서 통과시키지 않는다.
- 새 의존성 추가나 API 경로 변경은 먼저 확인받는다.
- 비밀번호, 토큰, 키는 코드나 설정 파일에 커밋하지 않는다.
- 실행 방법이나 구조가 바뀌면 `README.md`와 이 파일을 갱신한다.

## 프런트엔드 (`frontend/`)

- Vue 3 + Vite + TypeScript. `<script setup>`을 사용한다.
- `npm run dev`(개발), `npm run build`(타입 검사 + 빌드)
- 구조: `views/<기능>/`(라우트 화면과 해당 기능 전용 컴포넌트), `components/`(여러 기능이 공유하는 UI), `composables/`(`useXxx` 상태·로직), `router/`, `api/`(HTTP 호출), `assets/`
- 컴포넌트에서 `fetch`를 직접 호출하지 않고 `api/`를 사용한다. POST는 `api/http.ts`로 CSRF 헤더를 붙인다.
- `src` 기준 import는 `@/` 별칭을 사용한다.
- 화면 문자열은 하드코딩하지 않고 `i18n/locales/ko.ts`, `en.ts`에 함께 추가한다.
- 입력 검증은 `composables/useValidation`을 사용하고, 오류는 메시지 키로 관리한다.
