# Установка и запуск

1. **Установить Docker.**

2. **Зарегистрироваться на [Ollama](https://ollama.com)**  
   - Можно войти через Google или GitHub.  
   - Зайти в свой профиль → **Settings** → **Keys**.  
   - Добавить API Key (можно выбрать любое имя) и скопировать его.  
   - Вставить ключ в файл `/backend/.env`:
     ```env
     OLLAMA_API_KEY=ключ
     ```

3. **Из корня приложения запустить команду:**
   ```bash
   docker compose up --build


**Доступ:**

- Клиент: http://localhost:3000  
- Сервер: http://localhost:8080