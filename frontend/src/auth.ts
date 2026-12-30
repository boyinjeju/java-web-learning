import { ref } from 'vue'

/** 로그인한 사용자 ID. 토큰은 HttpOnly 쿠키라 스크립트에서 읽을 수 없으므로 서버에 확인한다. */
export const userId = ref<number | null>(null)

export async function loadUser(): Promise<void> {
  try {
    const response = await fetch('/api/v1/users/me')
    userId.value = response.ok ? (await response.json()).userId : null
  } catch {
    userId.value = null
  }
}
