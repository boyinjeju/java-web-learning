<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { signUp } from '@/api/auth'
import FormField from '@/components/FormField.vue'
import { emailRule, nameRule, newPasswordRule } from '@/composables/rules'
import { useValidation } from '@/composables/useValidation'

const { t } = useI18n()
const form = reactive({ email: '', password: '', name: '' })
const { errors, validate } = useValidation(form, {
  email: emailRule,
  password: newPasswordRule,
  name: nameRule,
})
const message = ref<{ key: string; status?: number } | null>(null)
const failed = ref(false)
const submitting = ref(false)

function errorKey(status: number): string {
  if (status === 409) return 'message.duplicateEmail'
  if (status === 400) return 'message.invalidInput'
  return 'message.signUpFailed'
}

async function submit() {
  message.value = null
  if (!validate()) return
  submitting.value = true
  try {
    const response = await signUp(form)
    failed.value = !response.ok
    if (response.ok) {
      message.value = { key: 'message.signedUp' }
      Object.assign(form, { email: '', password: '', name: '' })
    } else {
      message.value = { key: errorKey(response.status), status: response.status }
    }
  } catch {
    failed.value = true
    message.value = { key: 'message.serverUnreachable' }
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <h2>{{ t('menu.signUp') }}</h2>
  <form novalidate @submit.prevent="submit">
    <FormField v-model.trim="form.email" :label="t('field.email')" :error="errors.email" type="email" maxlength="254" autocomplete="email" />
    <FormField v-model="form.password" :label="t('field.passwordHint')" :error="errors.password" type="password" maxlength="64" autocomplete="new-password" />
    <FormField v-model.trim="form.name" :label="t('field.name')" :error="errors.name" maxlength="50" autocomplete="name" />
    <button type="submit" :disabled="submitting">{{ t(submitting ? 'button.processing' : 'button.signUp') }}</button>
    <p v-if="message" role="status" :class="failed ? 'error' : 'success'">{{ t(message.key, { status: message.status }) }}</p>
  </form>
</template>
