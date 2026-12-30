# NOTES

결정의 이유와 진행 상황을 기록한다. 실행 방법은 `README.md`, 작업 규칙은 `CLAUDE.md`를 본다.

## 결정

- **구조:** DDD 계층. 도메인 클래스에 JPA 어노테이션을 허용한다.
- **테이블:** 직접 가입과 OAuth2를 함께 지원하기 위해 `users`(기본 정보)와 `user_credentials`(인증 정보)를 분리했다.
- **인증:** JWT(30분)를 HttpOnly·Secure·SameSite=Lax 쿠키로 전달한다. 스크립트가 토큰을 읽지 못하게 하기 위해서다.
- **CSRF:** 쿠키 인증이므로 활성화한다. `oauth2ResourceServer()` DSL은 Bearer 요청을 CSRF 검사에서 제외하므로 인증 필터를 직접 등록했다.
- **테스트 DB:** Docker 없이 실행하도록 H2(PostgreSQL 모드)를 사용한다.
- **프런트엔드:** 공유 상태가 적어 Pinia 없이 composable을 사용한다. 개발 환경은 Vite 프록시로 같은 출처를 유지한다.

## 다음 작업

- [ ] Refresh Token Rotation
- [ ] 로그아웃
- [ ] 로그인 시도 제한
- [ ] 이메일 소유 확인
- [ ] OAuth2 가입과 계정 연결 (이메일 소유 확인 후)

## 알려진 제한

- 발급한 JWT는 만료 전까지 폐기할 수 없다.
- 가입 즉시 `ACTIVE`가 된다. 이메일 소유 확인이 없다.
- 로컬 HTTP에서는 일부 브라우저가 `Secure` 쿠키를 저장하지 않을 수 있다.

## 확인 필요

- [ ] 백엔드 컴파일과 테스트 (`./gradlew build`)
- [ ] PostgreSQL에서 Flyway 마이그레이션
- [ ] 프런트엔드와 백엔드 연동 (가입, 로그인, 언어 전환, 입력 오류 표시)
