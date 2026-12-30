# Новогодние предсказания

Java + Gradle + Spring Boot приложение с карточками предсказаний.

## Запуск в Docker

```bash
./restart.sh
```

Скрипт собирает образ и пересоздаёт контейнер. Приложение будет доступно на http://localhost:12345

Вручную:

```bash
docker build -t game:latest .
docker compose up -d --force-recreate
```

## Локальный запуск

```bash
./gradlew bootRun
```
