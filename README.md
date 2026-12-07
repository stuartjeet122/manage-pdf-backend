# Stirling PDF Backend

This directory is an independent Spring Boot backend workspace.

## Local build

```sh
./gradlew :stirling-pdf:bootJar
```

## Docker

```sh
docker compose up -d --build
```

The API is published on port `8001`.

## Configuration

The frontend connects to this service by container DNS name or public URL. For an external frontend, set it to:

```text
BACKEND_URL=http://your-backend-host:8001
```
