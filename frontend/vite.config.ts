import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    // 같은 출처로 요청해 CORS 설정 없이 쿠키(CSRF 토큰)를 사용한다.
    proxy: { '/api': 'http://localhost:8080' },
  },
})
