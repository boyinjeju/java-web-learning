<script setup lang="ts">
import { useAuth } from '@/composables/useAuth'

const { userId } = useAuth()
</script>

<template>
  <nav class="menu">
    <h1>java-web-learning</h1>
    <RouterLink to="/sign-up">회원 가입</RouterLink>
    <RouterLink to="/login">로그인</RouterLink>
    <p v-if="userId !== null">로그인 중 (ID: {{ userId }})</p>
  </nav>
</template>
