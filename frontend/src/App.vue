<script setup lang="ts">
import AppSideMenu from '@/components/AppSideMenu.vue'
</script>

<template>
  <div class="layout">
    <AppSideMenu />
    <main class="content">
      <RouterView />
    </main>
  </div>
</template>
