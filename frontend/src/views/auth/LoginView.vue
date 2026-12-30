<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { login } from '@/api/auth'
import FormField from '@/components/FormField.vue'
import { emailRule, loginPasswordRule } from '@/composables/rules'
import { useAuth } from '@/composables/useAuth'
import { useValidation } from '@/composables/useValidation'

const { t } = useI18n()
const { userId, loadUser } = useAuth()
const form = reactive({ email: '', password: '' })
const { errors, validate } = useValidation(form, { email: emailRule, password: loginPasswordRule })
const error = ref<{ key: string; status?: number } | null>(null)
const submitting = ref(false)

function errorKey(status: number): string {
  if (status === 401) return 'message.invalidCredentials'
  if (status === 400) return 'message.invalidInput'
  return 'message.loginFailed'
}

async function submit() {
  error.value = null
  if (!validate()) return
  submitting.value = true
  try {
    const response = await login(form)
    if (!response.ok) {
      error.value = { key: errorKey(response.status), status: response.status }
      return
    }
    form.password = ''
    await loadUser()
    if (userId.value === null) {
      error.value = { key: 'message.cookieMissing' }
    }
  } catch {
    error.value = { key: 'message.serverUnreachable' }
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <h2>{{ t('menu.login') }}</h2>
  <p v-if="userId !== null" role="status" class="success">{{ t('message.loggedIn', { id: userId }) }}</p>
  <form v-else novalidate @submit.prevent="submit">
    <FormField v-model.trim="form.email" :label="t('field.email')" :error="errors.email" type="email" maxlength="254" autocomplete="username" />
    <FormField v-model="form.password" :label="t('field.password')" :error="errors.password" type="password" maxlength="64" autocomplete="current-password" />
    <button type="submit" :disabled="submitting">{{ t(submitting ? 'button.processing' : 'button.login') }}</button>
    <p v-if="error" role="alert" class="error">{{ t(error.key, { status: error.status }) }}</p>
  </form>
</template>
