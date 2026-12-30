<script setup lang="ts">
import { reactive, ref } from 'vue'
import { login } from '@/api/auth'
import { useAuth } from '@/composables/useAuth'

const { userId, loadUser } = useAuth()
const form = reactive({ email: '', password: '' })
const error = ref('')
const submitting = ref(false)

function errorMessage(status: number): string {
  if (status === 401) return '이메일 또는 비밀번호가 올바르지 않습니다.'
  if (status === 400) return '입력값을 확인해 주세요.'
  return `로그인에 실패했습니다. (${status})`
}

async function submit() {
  submitting.value = true
  error.value = ''
  try {
    const response = await login(form)
    if (!response.ok) {
      error.value = errorMessage(response.status)
      return
    }
    form.password = ''
    await loadUser()
    if (userId.value === null) {
      error.value = '로그인 쿠키를 확인할 수 없습니다. 브라우저 설정을 확인해 주세요.'
    }
  } catch {
    error.value = '서버에 연결할 수 없습니다.'
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <h2>로그인</h2>
  <p v-if="userId !== null" role="status" class="success">로그인되었습니다. (사용자 ID: {{ userId }})</p>
  <form v-else @submit.prevent="submit">
    <label>
      이메일
      <input v-model.trim="form.email" type="email" maxlength="254" autocomplete="username" required />
    </label>
    <label>
      비밀번호
      <input v-model="form.password" type="password" maxlength="64" autocomplete="current-password" required />
    </label>
    <button type="submit" :disabled="submitting">{{ submitting ? '처리 중…' : '로그인' }}</button>
    <p v-if="error" role="alert" class="error">{{ error }}</p>
  </form>
</template>
