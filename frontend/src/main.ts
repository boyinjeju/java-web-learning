import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { useAuth } from './composables/useAuth'
import './assets/main.css'

useAuth().loadUser()
createApp(App).use(router).mount('#app')
