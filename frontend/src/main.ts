import { createApp } from 'vue'
import { createRouter, createWebHistory } from 'vue-router'
import App from './App.vue'
import SignUpView from './views/SignUpView.vue'
import './style.css'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/sign-up' },
    { path: '/sign-up', component: SignUpView },
  ],
})

createApp(App).use(router).mount('#app')
