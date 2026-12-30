<script setup lang="ts">
import { useI18n } from 'vue-i18n'
import { LOCALES } from '@/i18n'
import { useAuth } from '@/composables/useAuth'

const { t, locale } = useI18n()
const { userId } = useAuth()
</script>

<template>
  <nav class="menu">
    <h1>java-web-learning</h1>
    <RouterLink to="/sign-up">{{ t('menu.signUp') }}</RouterLink>
    <RouterLink to="/login">{{ t('menu.login') }}</RouterLink>
    <p v-if="userId !== null">{{ t('menu.loggedIn', { id: userId }) }}</p>
    <label class="language">
      {{ t('menu.language') }}
      <select v-model="locale">
        <option v-for="item in LOCALES" :key="item.code" :value="item.code">{{ item.label }}</option>
      </select>
    </label>
  </nav>
</template>
