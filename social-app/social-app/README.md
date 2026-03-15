# Social App — Kafka + Spring Boot

## Описание
Простое приложение с Apache Kafka, Spring Boot, PostgreSQL, Flyway и Swagger.

## Технологии
- Spring Boot 3.2
- Apache Kafka (KRaft mode)
- PostgreSQL 15
- Flyway
- Swagger / OpenAPI

## Структура проекта
```
src/main/java/com/example/social/
├── config/           — Kafka и Swagger конфиги
├── controller/       — REST эндпоинты
├── dto/              — DTO классы
├── entity/           — JPA сущности
├── event/            — Kafka события
├── exception/        — Исключения
├── kafka/
│   ├── producer/     — Kafka Producer
│   └── consumer/     — Kafka Consumers (feed + notification)
├── repository/       — Spring Data репозитории
└── service/          — Бизнес логика
```

## Запуск

### Шаг 1 — Запустить PostgreSQL
```bash
docker run -d --name postgres \
  -p 5432:5432 \
  -e POSTGRES_DB=social_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  postgres:15
```

### Шаг 2 — Запустить Kafka (KRaft mode, без Zookeeper)
```bash
docker run -d --name kafka \
  -p 9092:9092 \
  -e KAFKA_NODE_ID=1 \
  -e KAFKA_PROCESS_ROLES=broker,controller \
  -e KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093 \
  -e KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093 \
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
  -e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=PLAINTEXT:PLAINTEXT,CONTROLLER:PLAINTEXT \
  -e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER \
  -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
  -e CLUSTER_ID=Mk3OEYBSD34fcwNTJENDLw \
  confluentinc/cp-kafka:7.5.0
```

### Шаг 3 — Запустить приложение
```bash
mvn spring-boot:run
```

### Шаг 4 — Открыть Swagger UI
```
http://localhost:8080/swagger-ui.html
```

## Тестирование через curl

### Создать пост
```bash
curl -X POST http://localhost:8080/posts \
  -H "Content-Type: application/json" \
  -d '{"userId":"user-1","content":"Hello Kafka!","hashtags":["kafka","spring"]}'
```

### Получить ленту
```bash
curl http://localhost:8080/feed?userId=user-1
```

### Получить пост по ID
```bash
curl http://localhost:8080/posts/{postId}
```

### Тест валидации (должен вернуть 400)
```bash
curl -X POST http://localhost:8080/posts \
  -H "Content-Type: application/json" \
  -d '{"userId":"","content":""}'
```

### Тест 404
```bash
curl http://localhost:8080/posts/00000000-0000-0000-0000-000000000000
```

## Эндпоинты

| Метод | URL | Описание |
|-------|-----|----------|
| POST | /posts | Создать пост |
| GET | /posts/{postId} | Получить пост по ID |
| GET | /feed?userId= | Получить ленту пользователя |

## Kafka Topics

| Topic | Producer | Consumers |
|-------|----------|-----------|
| posts | PostEventPublisher | FeedEventConsumer (feed-group), NotifyEventConsumer (notification-group) |
