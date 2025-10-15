### Login

**Endpoint:** `POST /api/auth/login`

**Тестовый пользователь:**
- username: `testuser`
- password: `password`
> Этот пользователь создаётся автоматически при первом запуске приложения с балансом 8 USD.

**Пример запроса:**

```json
{
    "username": "testuser",
    "password": "password"
}
