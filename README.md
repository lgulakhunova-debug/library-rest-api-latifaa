# Spring Boot REST API «Библиотека»

Реализация задания: Java 17, Spring Boot 3, Maven, Spring Web, Spring Data JPA, Validation, PostgreSQL, JUnit 5, Mockito, MockMvc и Swagger UI.

## Требования
- JDK 17 или новее
- Maven 3.8+
- PostgreSQL 14+

## Запуск PostgreSQL
Создайте базу данных `library_db` в PostgreSQL. Настройте переменные окружения (значения по умолчанию предназначены только для локального запуска):

```bash
export DB_URL=jdbc:postgresql://localhost:5432/library_db
export DB_USERNAME=postgres
export DB_PASSWORD=your_password
```

В Windows PowerShell:
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/library_db"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_password"
```

## Запуск
```bash
mvn clean test
mvn spring-boot:run
```
Swagger UI: http://localhost:8080/swagger-ui.html

## Основные endpoint-ы
- `/api/authors` — CRUD авторов
- `/api/books` — CRUD книг, параметры `page`, `size`, `sort`, `title`, `authorId`
- `/api/readers` — CRUD читателей
- `/api/loans` — выдача, фильтрация по `readerId` и `active`
- `/api/loans/{id}/return` — возврат
- `/api/loans/overdue` — просроченные выдачи

## Пример запросов
Создать автора:
```json
{"fullName":"Антуан де Сент-Экзюпери","birthYear":1900}
```
Создать книгу:
```json
{"title":"Маленький принц","isbn":"978-5-699-12345-6","publishYear":1943,"totalCopies":5,"availableCopies":5,"authorId":1}
```
Зарегистрировать читателя:
```json
{"fullName":"Иван Иванов","email":"ivan@example.com","phone":"+77001234567"}
```
Выдать книгу:
```json
{"readerId":1,"bookId":1}
```

## Реализованные правила
1. Нельзя выдать книгу без доступных экземпляров (409).
2. Не более трёх невозвращённых книг на читателя (409).
3. Читатель с просроченной выдачей не может получить новую книгу (409).
4. Выдача уменьшает, возврат увеличивает `availableCopies`.
5. Повторный возврат запрещён (409).
6. `totalCopies` нельзя уменьшить ниже количества выданных экземпляров (400).
7. Повторяющиеся ISBN и email отклоняются (409).
8. Нельзя удалить книгу или читателя с невозвращёнными выдачами (409).

Список книг использует `EntityGraph` для загрузки автора без N+1. Все контроллеры работают только с DTO. Ошибки формируются единым `@RestControllerAdvice`.

## Тесты
`LoanServiceTest` содержит unit-тесты Mockito для бизнес-правил; `AuthorControllerTest` содержит MockMvc-тесты успешного создания и ошибки валидации. Тестовый профиль использует H2, поэтому тесты не требуют запущенного PostgreSQL.

## Git
История содержит отдельные тематические коммиты реализации. Перед сдачей создайте собственный GitHub-репозиторий и отправьте туда проект. Проверьте `mvn clean test` в своей среде.
