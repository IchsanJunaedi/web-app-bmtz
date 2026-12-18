# BMTZ Web Application

Base project setup for **BMTZ** using a traditional server-rendered web app architecture.

## Tech Stack

- **Backend**: Java 17, Spring Boot (Spring MVC, Spring Data JPA, JDBC)
- **Frontend**: HTML5, CSS3, JavaScript, Thymeleaf
- **Database**: PostgreSQL 17
- **Build Tool**: Maven (with Maven Wrapper `./mvnw`)
- **Containerization**: Docker & Docker Compose

## Project Structure

```
src/main/java/com/bmtz/
├── controller/   # Spring MVC controllers (Model & View)
├── service/      # Business logic layer
├── dao/          # Data access layer (PostgreSQL queries)
└── model/        # Domain models & DTOs

src/main/resources/
├── templates/    # Thymeleaf HTML5 templates
└── static/       # CSS & JavaScript assets
```

## Running with Docker Compose

```bash
cp .env.example .env
docker compose up --build
```

Open `http://localhost:8080` in your browser.

## Running Locally (without Docker for the app)

Start PostgreSQL 17 via Docker:

```bash
docker compose up -d db
```

Then run the Spring Boot app using Maven Wrapper:

```bash
./mvnw spring-boot:run
```
