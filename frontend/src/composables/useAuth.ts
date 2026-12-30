import { readonly, ref } from 'vue'
import { fetchMe } from '@/api/auth'

// 모듈 수준 상태: 모든 컴포넌트가 공유한다. 토큰은 HttpOnly 쿠키라 서버에 확인한다.
const userId = ref<number | null>(null)

async function loadUser(): Promise<void> {
  try {
    userId.value = await fetchMe()
  } catch {
    userId.value = null
  }
}

export function useAuth() {
  return { userId: readonly(userId), loadUser }
}
