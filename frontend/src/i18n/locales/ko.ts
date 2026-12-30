export default {
  menu: { signUp: '회원 가입', login: '로그인', loggedIn: '로그인 중 (ID: {id})', language: '언어' },
  field: { email: '이메일', password: '비밀번호', passwordHint: '비밀번호 (8~64자)', name: '이름' },
  button: { signUp: '가입', login: '로그인', processing: '처리 중…' },
  validation: {
    emailRequired: '이메일을 입력해 주세요.',
    emailInvalid: '올바른 이메일 형식으로 입력해 주세요.',
    passwordRequired: '비밀번호를 입력해 주세요.',
    passwordLength: '비밀번호는 8~64자로 입력해 주세요.',
    passwordBytes: '비밀번호가 너무 깁니다. 한글 등은 더 짧게 입력해 주세요.',
    nameRequired: '이름을 입력해 주세요.',
  },
  message: {
    signedUp: '가입되었습니다.',
    loggedIn: '로그인되었습니다. (사용자 ID: {id})',
    duplicateEmail: '이미 사용 중인 이메일입니다.',
    invalidInput: '입력값을 확인해 주세요.',
    invalidCredentials: '이메일 또는 비밀번호가 올바르지 않습니다.',
    signUpFailed: '가입에 실패했습니다. ({status})',
    loginFailed: '로그인에 실패했습니다. ({status})',
    cookieMissing: '로그인 쿠키를 확인할 수 없습니다. 브라우저 설정을 확인해 주세요.',
    serverUnreachable: '서버에 연결할 수 없습니다.',
  },
}
