import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '@/views/auth/LoginView.vue'
import SignUpView from '@/views/auth/SignUpView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/sign-up' },
    { path: '/sign-up', name: 'sign-up', component: SignUpView },
    { path: '/login', name: 'login', component: LoginView },
  ],
})

export default router
