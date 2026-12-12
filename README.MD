# Spring Boot app with example of Postgres JSONB data type usage

![Java CI with Maven](https://github.com/andrei-punko/spring-boot-2-jsonb/workflows/Java%20CI%20with%20Maven/badge.svg)
[![Coverage](.github/badges/jacoco.svg)](https://github.com/andrei-punko/spring-boot-2-jsonb/actions/workflows/test-coverage.yml)
[![Branches](.github/badges/branches.svg)](https://github.com/andrei-punko/spring-boot-2-jsonb/actions/workflows/test-coverage.yml)

Includes web-server on port 9080 with `/articles` endpoint exposed.  
Supports CRUD set of operations and R operation with pagination.

The project intentionally stays on Spring Boot 2.7 — the last 2.x line, whose OSS support ended in November 2023 — to show JSONB usage on Boot 2. A Spring Boot 3 version is available [here](https://github.com/andrei-punko/spring-boot-3-jsonb).

## Prerequisites:

- Maven 3
- JDK 21
- Docker with Compose plugin (for integration tests and the containerized run)

## Build an application:

    mvn clean install

## Start Postgres DB and application in Docker:

    mvn clean package
    docker compose up --build

The image packages the jar from `target/`, so build the application first. Compose builds the image, waits for Postgres to become healthy and only then starts the app.
To rebuild the image from scratch, run `docker compose build --no-cache`.

Postgres 18 uses a different data directory inside the image than the previously used Postgres 14, so when upgrading an existing local setup drop the old volume once: `docker compose down -v`.

## Run the jar locally:

    java -jar target/spring-boot-2-jsonb-0.0.1-SNAPSHOT.jar

By default it connects to `jdbc:postgresql://localhost:5432/articlesdb` with the same credentials as the Compose stack; override them with `DB_URL`, `DB_USER`, `DB_PASSWORD`.
Add `--spring.profiles.active=dev` to log generated SQL queries.

## Link for quick check:

http://localhost:9080/articles/all

## Swagger documentation

http://localhost:9080/swagger-ui/index.html


## Postman requests

Placed in appropriate [folder](postman)

## Useful CURL commands

### New article addition:

```bash
curl -i -H "Accept: application/json" -H "Content-Type: application/json" \
  -d '{ "title": "Some tittle", "text": "Some text", "author": "Pushkin", "location": { "country": "BY", "city": "Minsk" } }' \
  -X POST "http://localhost:9080/articles"
```

### Get existing article:

```bash
curl -i http://localhost:9080/articles/10
```

### Update existing article:

```bash
curl -i -H "Accept: application/json" -H "Content-Type: application/json" -d '{ "title": "Another tittle" }' \
  -X PATCH http://localhost:9080/articles/2
```

### Search articles by an inner field of JSONB type:

```bash
curl -i 'http://localhost:9080/articles?country=RU'
```

```bash
curl -i 'http://localhost:9080/articles?country=RU&city=Moscow'
```

At least one of `country` / `city` parameters is required: a request without both returns `400 Bad Request`.

### Get list of articles with pagination support:

```bash
curl -i 'http://localhost:9080/articles/all?size=2&page=4&sort=title,DESC'
```

### Deletion of article:

```bash
curl -i -X DELETE http://localhost:9080/articles/1
```

## Run functional tests:

Start the application stack first (see the section above), then:

    cd func-test
    ./gradlew clean build

The tests call `http://localhost:9080` and expect the database seeded by the Flyway migrations.
Check the functional test report at `func-test/build/spock-reports/index.html`.

## Video with description of the project

[//]: # ([YouTube link]&#40;https://youtu.be/AzvJe9ij53o&#41;)
[![YouTube link](https://markdown-videos-api.jorgenkh.no/url?url=https%3A%2F%2Fyoutu.be%2FAzvJe9ij53o)](https://youtu.be/AzvJe9ij53o)

## Related project

Same project but with usage of Spring Boot 3 available [here](https://github.com/andrei-punko/spring-boot-3-jsonb)
