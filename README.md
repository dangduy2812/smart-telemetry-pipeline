# Smart Vehicle Telemetry & Notification Pipeline

Personal study project — ingest vehicle telemetry via Kafka, cache latest state in Redis.

**Stack:** Java 17, Spring Boot, Spring Kafka, Redis, Docker Compose

## Prerequisites

- Java 17+
- Maven
- Docker Desktop

## 1. Start Kafka + Redis

```bash
docker compose up -d
```

## 2. Run the app

```bash
mvn spring-boot:run
```

Server: `http://localhost:8081`

## API examples

```bash
# Publish telemetry event (goes to Kafka -> consumer -> Redis)
curl -X POST http://localhost:8081/api/pipeline/events \
  -H "Content-Type: application/json" \
  -d '{"vehicleId":"VF800001","speed":72,"temperature":38}'

# Read latest cached state
curl http://localhost:8081/api/pipeline/vehicles/VF800001/latest
```

## Tests

```bash
mvn test
```

## Push to GitHub

```bash
cd web-projects/smart-telemetry-pipeline
git init
git add .
git commit -m "Initial commit: Kafka + Redis telemetry pipeline"
git branch -M main
git remote add origin https://github.com/dangduy2812/smart-telemetry-pipeline.git
git push -u origin main
```

Create an empty public repo `smart-telemetry-pipeline` on GitHub first (no README).
