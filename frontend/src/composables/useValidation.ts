import { reactive, watch } from 'vue'

/** 규칙은 메시지 키를 반환한다. 화면에서 번역하므로 언어를 바꾸면 메시지도 바뀐다. */
type Rules<T> = { [K in keyof T]: (value: T[K]) => string | undefined }

export function useValidation<T extends Record<string, string>>(form: T, rules: Rules<T>) {
  const errors = reactive<Record<string, string | undefined>>({})

  for (const key of Object.keys(rules) as (keyof T & string)[]) {
    // 입력을 수정하면 해당 항목의 오류를 지운다.
    watch(
      () => form[key],
      () => (errors[key] = undefined),
    )
  }

  function validate(): boolean {
    let valid = true
    for (const key of Object.keys(rules) as (keyof T & string)[]) {
      errors[key] = rules[key](form[key])
      if (errors[key]) valid = false
    }
    return valid
  }

  return { errors, validate }
}
