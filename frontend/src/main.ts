import { createApp } from 'vue'
import { createRouter, createWebHistory } from 'vue-router'
import App from './App.vue'
import SignUpView from './views/SignUpView.vue'
import LoginView from './views/LoginView.vue'
import { loadUser } from './auth'
import './style.css'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/sign-up' },
    { path: '/sign-up', component: SignUpView },
    { path: '/login', component: LoginView },
  ],
})

loadUser()
createApp(App).use(router).mount('#app')
