# java-web-learning

Java 25 / Spring Boot 4.2.1 / Gradle 9.9.4 (Groovy DSL)

## 데이터베이스

PostgreSQL을 사용하며 스키마는 Flyway(`src/main/resources/db/migration`)가 관리합니다. 테스트는 H2(PostgreSQL 모드)를 사용합니다.

```bash
export DB_PASSWORD=원하는_비밀번호
docker compose up -d
```

`bootRun`도 같은 `DB_PASSWORD`가 필요합니다.

## 회원 가입

```bash
curl -i -X POST http://localhost:8080/api/v1/auth/sign-up \
  -H 'Content-Type: application/json' \
  -d '{"email":"user@example.com","password":"password123!","name":"홍길동"}'
```

성공 201, 입력 오류 400, 이메일 중복 409.

| 테이블 | 내용 |
|---|---|
| `users` | 기본 정보 (이메일, 이름, 상태) |
| `user_credentials` | 인증 정보 (provider, 비밀번호 해시 또는 외부 사용자 ID) |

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
