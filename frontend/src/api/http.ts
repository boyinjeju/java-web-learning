function csrfToken(): string | undefined {
  const value = document.cookie.match(/(?:^|;\s*)XSRF-TOKEN=([^;]+)/)?.[1]
  return value && decodeURIComponent(value)
}

export async function postJson(url: string, body: unknown): Promise<Response> {
  // CSRF 토큰 쿠키가 없으면 공개 API를 한 번 호출해 발급받는다.
  if (!csrfToken()) {
    await fetch('/api/v1/example/hello-world')
  }
  return fetch(url, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'X-XSRF-TOKEN': csrfToken() ?? '',
    },
    body: JSON.stringify(body),
  })
}
