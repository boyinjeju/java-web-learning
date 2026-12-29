# hello-world

Java 25 / Spring Boot 4.2.1 / Gradle 9.9.4 (Groovy DSL)

## 실행

JDK 25가 필요합니다.

```bash
./gradlew bootRun
curl http://localhost:8080/api/v1/example/hello-world
# Hello, World
```

## 테스트 / 빌드

```bash
./gradlew test
./gradlew bootJar
java -jar build/libs/hello-world-0.0.1-SNAPSHOT.jar
```

## 구조

```
src/main/java/whoami/boyinjeju
├── Application.java
└── ui/example/HelloWorldController.java
```

`Application`을 최상위 패키지에 두어 하위 패키지가 컴포넌트 스캔에 포함됩니다.
