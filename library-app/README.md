# Student Library App

Final project for my Spring Boot course. It's a small library management
system where you can list, add, edit and delete books. I tried to cover
everything from the week 7 - week 14 topics.

## Tech stack
- Java 17
- Spring Boot 3.2
- Spring MVC + Thymeleaf + Bootstrap 5
- Spring Data JPA + H2 (in-memory db)
- Spring Security
- Spring Cache
- Spring Boot Actuator
- JUnit 5 + Mockito
- Docker

## How each requirement was covered

| Week | Topic | Where |
|------|-------|-------|
| 7 | Testing | `src/test/java/.../service/BookServiceTest.java` - 5 unit tests with JUnit 5, `BookRepository` is mocked with Mockito |
| 8 | Security | `config/SecurityConfig.java` - form login + HTTP Basic, role-based access (`ADMIN` vs `USER`), passwords hashed with `BCryptPasswordEncoder` |
| 9 | i18n & l10n | `messages.properties` / `messages_es.properties`, `#{...}` used in all templates, `LocaleChangeInterceptor` configured in `config/WebConfig.java` (switch with `?lang=en` / `?lang=es`, also has EN/ES buttons in the navbar) |
| 10 | Caching | `service/BookService.java` - `getAllBooks()` is `@Cacheable("books")`, evicted with `@CacheEvict` on add/update/delete |
| 11 | Monitoring | Actuator added, `/actuator/health` is public, see `application.properties` |
| 12 | Messaging & Async | `scheduler/LibraryStatsScheduler.java` - `@Scheduled` job that logs the book count every 60s, enabled with `@EnableScheduling` |
| 14 | Deployment | `Dockerfile` + `docker-compose.yml` |

## Users (in-memory, for demo only)

| Username | Password | Role |
|----------|----------|------|
| student | student123 | USER (can only view books) |
| admin | admin123 | ADMIN (can add/edit/delete books) |

## How to run

### Option 1 - Maven
```bash
mvn spring-boot:run
```
Then open http://localhost:8080

### Option 2 - Docker
```bash
docker compose up --build
```
Then open http://localhost:8080

## Useful URLs
- App home: `/`
- Book list: `/books`
- Login page: `/login`
- REST API: `/api/books` (GET is open to logged-in users, POST/DELETE need ADMIN)
- Health check: `/actuator/health`
- H2 console (dev only): `/h2-console` (JDBC URL: `jdbc:h2:mem:librarydb`, user `sa`, no password)

## Running the tests
```bash
mvn test
```

## Notes
- The database is in-memory (H2), so data resets every time the app restarts. A few sample books are loaded automatically from `data.sql`.
- This was built as a course assignment, so some parts (like the in-memory users) are simplified on purpose.
