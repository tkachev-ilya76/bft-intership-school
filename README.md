# Тестовое задание стажёра Java-разработчика для компании БФТ

Сервис для работы с преподавателями, классами и расписанием занятий.

## Стек технологий

- Java 17
- Spring Boot 4.0.6
- Spring Data JPA + Hibernate
- PostgreSQL 16 (в Docker)
- Lombok
- springdoc-openapi
- JUnit 5 + Mockito + AssertJ
- Maven

## Требования

- Java 17 или новее
- Maven (или используйте mvnw из проекта)
- Docker Desktop (для PostgreSQL)

## Запуск

### 1. Клонировать репозиторий:

```bash
git clone https://github.com/tkachev-ilya76/bft-intership-school.git  
cd bft-intership-school
```

### 2. Запустить PostgreSQL в Docker:

```bash
docker compose up -d
```

### 3. Дождаться запуска БД (10-15 секунд). Проверить статус:  

```bash
docker compose ps
```  
Должен быть статус `healthy`.

### 4. Запустить приложение:

```bash
./mvnw spring-boot:run
```  
(или `mvnw.cmd spring-boot:run` на Windows)

Приложение доступно на `http://localhost:8080`. При старте автоматически создаётся схема БД и загружаются тестовые данные из `data.sql`.

## API

### Получить список преподавателей  
`GET /api/teachers`  
Параметры пагинации: `page`, `size`, `sort` (по умолчанию `?page=0&size=20&sort=lastName,asc`).  
Пример:  
```bash 
curl http://localhost:8080/api/teachers
```  
Структура ответа (показан один элемент из четырёх):
```json
{
    "content": [
        
        {
            "id": 1,
            "lastName": "Спиридонов",
            "firstName": "Егор",
            "middleName": "Денисович",
            "fullName": "Спиридонов Егор Денисович"
        }
        
    ],
    
    "totalElements": 4,
    "totalPages": 1
}
```
### Получить список классов
`GET /api/classes`  

Возвращает страницу классов в том же формате, что `/api/teachers`

### Получить расписание для указанного класса на конкретную дату
(формат даты: 2024-01-15)  
`GET /api/classes/{id}/schedule?date={date}`  
Пример:  
```bash
curl http://localhost:8080/api/classes/1/schedule?date=2024-01-15
```
Структура ответа:
```json
[
    {
        "id": 1,
        "subject": "Обществознание",
        "teacherFullName": "Спиридонов Егор Денисович",
        "startTime": "08:00",
        "endTime": "08:40",
        "classroom": "201"
    },
    {
        "id": 2,
        "subject": "Русский язык",
        "teacherFullName": "Горденко Павел Васильевич",
        "startTime": "08:50",
        "endTime": "09:30",
        "classroom": "105"
    },
    {
        "id": 3,
        "subject": "История",
        "teacherFullName": "Панаскин Роман Андреевич",
        "startTime": "10:00",
        "endTime": "10:40",
        "classroom": "312"
    }
]
```
### Обработка ошибок

API возвращает структурированный JSON с описанием ошибки:

```json
{
  "timestamp": "2024-01-15T14:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Class not found: id=9999"
}
```

**Коды:**
- `400 Bad Request` — некорректные параметры (например, отрицательный id или невалидная дата)
- `404 Not Found` — запрашиваемый ресурс не существует
- `500 Internal Server Error` — непредвиденная ошибка сервера

## Документация

OpenAPI 3.0 спецификация автоматически генерируется и доступна по адресу:  
`http://localhost:8080/v3/api-docs`  
Для интерактивного просмотра импортируйте этот URL в Postman или откройте в Swagger Editor.

## Тестирование

Тесты: 8 тестов, разделённых на два слоя:

- Юнит-тесты сервисного слоя (7 тестов): `ScheduleService`, `TeacherService`, `SchoolClassService`. Используют Mockito для изоляции от БД.
- Smoke-тест (`SchoolApplicationTests`): проверяет, что Spring-контекст корректно поднимается. Требует запущенной БД.

Запуск всех тестов:  
```bash
./mvnw test
```

## Структура проекта

```
src/main/java/com/example/school/
├── controller/      — REST контроллеры
├── service/         — бизнес-логика
├── repository/      — Spring Data JPA репозитории
├── entity/          — JPA сущности
├── dto/             — объекты для API
├── exception/       — кастомные исключения + глобальный обработчик
└── config/          — конфигурация Spring (OpenAPI)
```
