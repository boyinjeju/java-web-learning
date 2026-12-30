import { watch } from 'vue'
import { createI18n } from 'vue-i18n'
import en from './locales/en'
import ko from './locales/ko'

export const LOCALES = [
  { code: 'ko', label: '한국어' },
  { code: 'en', label: 'English' },
] as const

type Locale = (typeof LOCALES)[number]['code']

const STORAGE_KEY = 'locale'

function initialLocale(): Locale {
  try {
    const saved = localStorage.getItem(STORAGE_KEY)
    if (saved === 'ko' || saved === 'en') return saved
  } catch {
    // 저장소를 쓸 수 없으면 브라우저 언어를 사용한다.
  }
  return navigator.language.startsWith('ko') ? 'ko' : 'en'
}

const i18n = createI18n({
  legacy: false,
  locale: initialLocale() as Locale,
  fallbackLocale: 'en',
  messages: { ko, en },
})

watch(
  i18n.global.locale,
  (locale) => {
    document.documentElement.lang = locale
    try {
      localStorage.setItem(STORAGE_KEY, locale)
    } catch {
      // 저장 실패는 무시한다.
    }
  },
  { immediate: true },
)

export default i18n
