export function emailRule(value: string): string | undefined {
  if (!value) return 'validation.emailRequired'
  if (!/^[^\s@]+@[^\s@]+$/.test(value)) return 'validation.emailInvalid'
}

export function loginPasswordRule(value: string): string | undefined {
  if (!value.trim()) return 'validation.passwordRequired'
}

export function newPasswordRule(value: string): string | undefined {
  if (!value.trim()) return 'validation.passwordRequired'
  if (value.length < 8 || value.length > 64) return 'validation.passwordLength'
  // BCrypt 72바이트 제한 (서버와 동일)
  if (new TextEncoder().encode(value).length > 72) return 'validation.passwordBytes'
}

export function nameRule(value: string): string | undefined {
  if (!value) return 'validation.nameRequired'
}
