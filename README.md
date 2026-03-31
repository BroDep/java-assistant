# java-assistant

Персональный AI-ассистент в Telegram, работающий на базе Google Gemini и LangChain4j. Хранит заметки, отвечает на вопросы и выполняет инструментарные задачи через подключённые tools.

## Стек

`Java 21` `Spring Boot 3.2` `LangChain4j 0.36` `Google Gemini Pro` `PostgreSQL 16 + pgvector` `Telegram Bot API` `Docker`

## Возможности

- **Чат через Telegram** — бот принимает сообщения и отвечает с учётом контекста (последние 20 сообщений в памяти)
- **Заметки** — сохранение, поиск по ключевым словам, вывод последних заметок
- **Текущее время** — инструмент для запроса серверного времени
- **Расширяемость** — новые tools подключаются через аннотацию `@Tool` LangChain4j

## Требования

- Java 21+
- Maven 3.9+
- PostgreSQL 16 с расширением pgvector (или Docker)
- API-ключ Google AI (Gemini)
- Токен Telegram-бота (получить у [@BotFather](https://t.me/BotFather))

## Запуск

### 1. Клонировать репозиторий

```bash
git clone <repo-url>
cd java-assistant
```

### 2. Настроить переменные окружения

Скопируйте `.env.example` в `.env` и заполните значения:

```bash
cp .env.example .env
```

```env
TELEGRAM_TOKEN=your_telegram_bot_token_here
GEMINI_KEY=your_gemini_api_key_here
DB_PASSWORD=your_database_password_here
```

### 3a. Запуск через Docker (рекомендуется)

```bash
docker compose up --build -d
```

Контейнеры:
- `assistant-db` — PostgreSQL 16 + pgvector на порту 5432
- `assistant-app` — Spring Boot приложение, подключается к БД автоматически

Проверить логи:

```bash
docker compose logs -f app
```

### 3b. Локальный запуск (без Docker)

Запустите PostgreSQL вручную (или через `docker compose up postgres -d`), затем:

```bash
export TELEGRAM_TOKEN=your_token
export GEMINI_KEY=your_key
export DB_PASSWORD=your_password

mvn spring-boot:run
```

## Использование

1. Найдите бота в Telegram по имени (`@denmonster_assistant_bot`)
2. Напишите любое сообщение — бот ответит с помощью Gemini
3. Попросите запомнить что-нибудь: «Запомни: купить молоко»
4. Спросите время: «Который час?»
5. Поищите заметки: «Что я записал про молоко?»

## Структура проекта

```
src/main/java/com/denmonster/assistant/
├── AssistantApplication.java          # Точка входа
├── bot/
│   └── TelegramBotService.java        # Обработка сообщений Telegram
├── config/
│   └── AssistantConfig.java           # Конфигурация LangChain4j (AiServices)
└── service/
    ├── Assistant.java                 # Интерфейс AI-ассистента
    └── tools/
        ├── TimeTool.java              # Инструмент: текущее время
        └── note/
            ├── Note.java              # Сущность заметки (JPA)
            ├── NoteRepository.java    # Репозиторий заметок
            └── NoteTool.java          # Инструмент: CRUD заметок
```

## Лицензия

MIT
