# Sphere Lite API

Демонстрационное backend-приложение по мотивам платформы «Сфера»: управление задачами, базой знаний, Git-репозиториями и просмотром статистики проекта.

## Стек

- Java 17+
- Spring Boot 3
- Spring Security
- Spring Data JPA
- PostgreSQL / MySQL
- Liquibase
- Docker / Docker Compose
- JWT
- Swagger / OpenAPI

## Возможности

- Регистрация и авторизация пользователей.
- JWT-защита API.
- CRUD для задач команды.
- CRUD для статей базы знаний.
- CRUD для Git-репозиториев.
- Дашборд со статистикой по задачам, статьям и репозиториям.
- Миграции БД через Liquibase.
- Swagger UI для тестирования API.

## Запуск через Docker + PostgreSQL

```bash
docker compose up --build
```

API будет доступно по адресу:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Запуск через Docker + MySQL

```bash
docker compose -f docker-compose.mysql.yml up --build
```

## Локальный запуск без Docker

1. Установить Java 17+ и Maven.
2. Поднять PostgreSQL и создать БД `sphere_lite`.
3. Задать переменные окружения или изменить `src/main/resources/application.yml`:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/sphere_lite
export DB_USERNAME=sphere
export DB_PASSWORD=sphere
export JWT_SECRET=sphere-lite-demo-secret-key-should-be-changed-in-production-2026
```

4. Запустить приложение:

```bash
mvn spring-boot:run
```

## Быстрая проверка API

### 1. Регистрация

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"anton","email":"anton@example.com","password":"password123"}'
```

В ответе будет JWT-токен.

### 2. Авторизация

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"anton","password":"password123"}'
```

### 3. Создание задачи

```bash
TOKEN="вставь_сюда_JWT"

curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"title":"Сделать прототип","description":"Подготовить MVP сервиса","status":"TODO","priority":"HIGH","assignee":"Anton","dueDate":"2026-06-30"}'
```

## Основные эндпоинты

- `POST /api/auth/register` — регистрация.
- `POST /api/auth/login` — вход.
- `GET /api/dashboard` — статистика.
- `GET /api/tasks` — список задач.
- `POST /api/tasks` — создание задачи.
- `GET /api/tasks/{id}` — задача по ID.
- `PUT /api/tasks/{id}` — обновление задачи.
- `DELETE /api/tasks/{id}` — удаление задачи.
- `GET /api/knowledge` — список статей базы знаний.
- `POST /api/knowledge` — создание статьи.
- `GET /api/repositories` — список Git-репозиториев.
- `POST /api/repositories` — добавление Git-репозитория.

## Примечание

JWT-секрет в Docker Compose указан для демонстрации. В реальном проекте его нужно заменить и хранить безопасно.
