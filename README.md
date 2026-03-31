# Java Assistant — AI Telegram Bot

AI-powered Telegram бот на Spring Boot + LangChain4j (Google Gemini). Умеет работать с заметками, отвечать на вопросы и использовать инструменты.

## Стек

- Java 21
- Spring Boot 3.2
- LangChain4j 0.36 (Google Gemini)
- Telegram Bot API
- PostgreSQL
- Docker

## Запуск

### Требования
- Java 21+
- PostgreSQL
- Telegram Bot Token (от @BotFather)
- Google Gemini API Key

### Переменные окружения

```bash
cp .env.example .env
# Заполните: TELEGRAM_TOKEN, GEMINI_KEY, DB_PASSWORD
```

### Docker

```bash
docker-compose up -d
```

### Локально

```bash
./mvnw spring-boot:run
```

## Возможности

- 💬 Чат с AI (Google Gemini)
- 📝 Сохранение и поиск заметок
- 🕐 Проверка времени
- 🔌 Расширяемая архитектура tools (LangChain4j)
