<script setup lang="ts">
import { reactive, ref } from 'vue'
import { postJson } from '../api'

const form = reactive({ email: '', password: '', name: '' })
const message = ref('')
const failed = ref(false)
const submitting = ref(false)

function errorMessage(status: number): string {
  if (status === 409) return '이미 사용 중인 이메일입니다.'
  if (status === 400) return '입력값을 확인해 주세요.'
  return `가입에 실패했습니다. (${status})`
}

async function submit() {
  submitting.value = true
  message.value = ''
  try {
    const response = await postJson('/api/v1/auth/sign-up', form)
    failed.value = !response.ok
    if (response.ok) {
      message.value = '가입되었습니다.'
      Object.assign(form, { email: '', password: '', name: '' })
    } else {
      message.value = errorMessage(response.status)
    }
  } catch {
    failed.value = true
    message.value = '서버에 연결할 수 없습니다.'
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <h2>회원 가입</h2>
  <form @submit.prevent="submit">
    <label>
      이메일
      <input v-model.trim="form.email" type="email" maxlength="254" autocomplete="email" required />
    </label>
    <label>
      비밀번호 (8~64자)
      <input v-model="form.password" type="password" minlength="8" maxlength="64" autocomplete="new-password" required />
    </label>
    <label>
      이름
      <input v-model.trim="form.name" maxlength="50" autocomplete="name" required />
    </label>
    <button type="submit" :disabled="submitting">{{ submitting ? '처리 중…' : '가입' }}</button>
    <p v-if="message" role="status" :class="failed ? 'error' : 'success'">{{ message }}</p>
  </form>
</template>
