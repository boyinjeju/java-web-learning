# java-web-learning

Java 25 / Spring Boot 4.2.1 / Gradle 9.9.4 (Groovy DSL)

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
src/main/java/whoami/boyinjeju
├── Application.java
└── ui/example/HelloWorldController.java
```

`Application`을 최상위 패키지에 두어 하위 패키지가 컴포넌트 스캔에 포함됩니다.
