# java-web-learning

Java 25 / Spring Boot 4.2.1 / Gradle 9.9.4 (Groovy DSL)

## 데이터베이스

PostgreSQL을 사용하며 스키마는 Flyway(`src/main/resources/db/migration`)가 관리합니다. 테스트는 H2(PostgreSQL 모드)를 사용합니다.

```bash
export DB_PASSWORD=원하는_비밀번호
docker compose up -d
```

`bootRun`에는 `DB_PASSWORD`와 `JWT_SECRET`이 필요합니다.

```bash
export JWT_SECRET=$(openssl rand -base64 32)
```

## 회원 가입

POST 요청에는 CSRF 토큰이 필요합니다. 먼저 `XSRF-TOKEN` 쿠키를 받습니다.

```bash
curl -s -c jar http://localhost:8080/api/v1/users/me
TOKEN=$(awk '$6=="XSRF-TOKEN"{print $7}' jar)
```

```bash
curl -i -X POST http://localhost:8080/api/v1/auth/sign-up \
  -b jar -H "X-XSRF-TOKEN: $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{"email":"user@example.com","password":"password123!","name":"홍길동"}'
```

성공 201, 입력 오류 400, 이메일 중복 409.

| 테이블 | 내용 |
|---|---|
| `users` | 기본 정보 (이메일, 이름, 상태) |
| `user_credentials` | 인증 정보 (provider, 비밀번호 해시 또는 외부 사용자 ID) |

## 로그인

```bash
curl -i -X POST http://localhost:8080/api/v1/auth/login \
  -b jar -c jar -H "X-XSRF-TOKEN: $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{"email":"user@example.com","password":"password123!"}'

curl -b jar http://localhost:8080/api/v1/users/me
```

- 액세스 토큰(JWT, 30분)은 `access_token` 쿠키(HttpOnly, Secure, SameSite=Lax)로만 전달합니다.
- `Secure` 쿠키이므로 운영 환경은 HTTPS가 필수입니다. 로컬 HTTP에서는 브라우저나 curl 버전에 따라 쿠키가 전송되지 않을 수 있습니다.

## 실행

JDK 25가 필요합니다.

```bash
./gradlew bootRun
curl http://localhost:8080/api/v1/example/hello-world
# Hello, World
```

## API 문서

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

springdoc-openapi 3.3.1을 사용합니다. 기본적으로 인증 없이 열리므로 운영 환경에서는 `springdoc.api-docs.enabled=false`, `springdoc.swagger-ui.enabled=false`로 끄는 것을 권장합니다.

## 테스트 / 빌드

```bash
./gradlew test
./gradlew bootJar
java -jar build/libs/java-web-learning-0.0.1-SNAPSHOT.jar
```

## 구조

```
whoami.boyinjeju
├── ui              # 컨트롤러, 요청 DTO, 예외 처리
├── application     # 유스케이스, 트랜잭션
├── domain          # 엔티티, 리포지토리 인터페이스
└── infrastructure  # JPA 구현, Security 설정
```

`Application`을 최상위 패키지에 두어 하위 패키지가 컴포넌트 스캔에 포함됩니다.

## 프런트엔드

Vue 3 + Vite (`frontend/`). Node 20.19 이상 또는 22.12 이상이 필요합니다.

```bash
cd frontend
npm install
npm run dev   # http://localhost:5173
```

`/api` 요청은 `http://localhost:8080`으로 프록시하므로 백엔드를 먼저 실행합니다.
