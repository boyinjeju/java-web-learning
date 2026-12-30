import type ko from './ko'

const en: typeof ko = {
  menu: { signUp: 'Sign up', login: 'Log in', loggedIn: 'Logged in (ID: {id})', language: 'Language' },
  field: { email: 'Email', password: 'Password', passwordHint: 'Password (8–64 characters)', name: 'Name' },
  button: { signUp: 'Sign up', login: 'Log in', processing: 'Processing…' },
  validation: {
    emailRequired: 'Please enter your email.',
    emailInvalid: 'Please enter a valid email address.',
    passwordRequired: 'Please enter your password.',
    passwordLength: 'Your password must be 8–64 characters.',
    passwordBytes: 'Your password is too long. Use fewer non-English characters.',
    nameRequired: 'Please enter your name.',
  },
  message: {
    signedUp: 'Your account has been created.',
    loggedIn: 'You are logged in. (User ID: {id})',
    duplicateEmail: 'This email is already in use.',
    invalidInput: 'Please check your input.',
    invalidCredentials: 'Incorrect email or password.',
    signUpFailed: 'Sign-up failed. ({status})',
    loginFailed: 'Login failed. ({status})',
    cookieMissing: 'The login cookie could not be verified. Check your browser settings.',
    serverUnreachable: 'Cannot connect to the server.',
  },
}

export default en
