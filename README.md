# InsightAssist — Backend

This repository contains the Spring Boot backend for InsightAssist: a small team collaboration and reporting service. It provides REST endpoints for authentication, user settings, reports (upload/download), and team collaboration data (projects, activities, meetings, schedules, deadlines).

**Tech stack:** Java 17, Spring Boot 3.x, Spring Data JPA, MySQL, Lombok, Maven

**Frontend:** The frontend for this project is in a separate repository: https://github.com/nimeshahendahewa/insightassist.git

---

**Prerequisites**
- Java 17
- Maven 3.6+
- MySQL (or a compatible datasource)

**Configuration**
- Application config is in `src/main/resources/application.properties`.
- Default DB settings in that file (example from this repo):

  spring.datasource.url=jdbc:mysql://localhost:3306/insight_assist
  spring.datasource.username=root
  spring.datasource.password=Cdit019@

  Adjust these values for your environment or use environment-specific overrides.

**Build & Run**
- Build the JAR:

  mvn clean package

- Run with Maven:

  mvn spring-boot:run

- Or run the packaged JAR (after `mvn package`):

  java -jar target/insightassist-backend-0.0.1-SNAPSHOT.jar

The server listens on port `8080` by default (see `server.port` in `application.properties`).

**Tests**
- Run unit tests with:

  mvn test

---

**API Summary**
Base path: `/api`

- Auth (`/api/auth`)
  - `POST /login` — body: `{ username, password }` — returns `User` on success
  - `POST /signup` — body: `{ password, name, email }` — creates a new user

- Settings (`/api/settings`)
  - `GET /profile/{userId}` — gets profile by user id
  - `PUT /profile/{userId}` — body: `UpdateProfileRequest` — updates profile
  - `POST /change-password/{userId}` — body: `ChangePasswordRequest` — change password

- Reports (`/api/reports`)
  - `GET /` — list all reports
  - `GET /type/{type}` — list reports by `ReportType`
  - `POST /upload` — multipart upload (`file`, `name`, `description`, `type`, `createdBy`) — uploads a report
  - `GET /download/{reportId}` — download report file
  - `DELETE /{reportId}` — delete report (requires `User-Email` header)

- Team Collaboration (`/api/team-collaboration`)
  - `GET /stats` — optional query param `team` — dashboard statistics
  - `GET /team-members` — optional `team` — list team members
  - `GET /projects` — optional `team` — list projects
  - `GET /activities` — optional `team` — team activities
  - `GET /meetings` — optional `team` — meetings
  - `GET /collaboration-schedules` — optional `team` — collaboration schedules
  - `GET /deadlines` — optional `team` — deadlines

Notes: Controllers enable CORS for `http://localhost:3000` by default. Adjust CORS or allowed origins in `application.properties` if needed.

---

**Database & JPA**
- This project uses Spring Data JPA with Hibernate. DDL auto is set to `update` in `application.properties` (change for production).
- MySQL connector is included; provide proper credentials and ensure the database `insight_assist` exists or change the URL.

**Development tips**
- Lombok is used for model convenience; make sure your IDE has Lombok support enabled.
- Common run command for local dev: `mvn spring-boot:run` (ensure DB is available or use an in-memory DB temporarily).

**Contributing**
- Open issues and PRs on the repository. Follow existing code style and add tests for new functionality.

