echo Build the application, then start Postgres DB + application containers

call mvnw.cmd -B package -DskipTests || exit /b 1
docker compose up --build
