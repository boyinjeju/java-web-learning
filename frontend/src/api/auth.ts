import { postJson } from './http'

export interface LoginPayload {
  email: string
  password: string
}

export interface SignUpPayload extends LoginPayload {
  name: string
}

export function signUp(payload: SignUpPayload): Promise<Response> {
  return postJson('/api/v1/auth/sign-up', payload)
}

export function login(payload: LoginPayload): Promise<Response> {
  return postJson('/api/v1/auth/login', payload)
}

/** 로그인하지 않았으면 null */
export async function fetchMe(): Promise<number | null> {
  const response = await fetch('/api/v1/users/me')
  return response.ok ? (await response.json()).userId : null
}
