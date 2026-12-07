# Stirling PDF Backend

This directory is an independent Spring Boot backend workspace.
New installations default to no login. Set `SECURITY_ENABLELOGIN=false` when
running with existing settings that previously enabled login.

## Local build

```sh
./gradlew :stirling-pdf:bootJar
```

## Docker

```sh
docker compose up -d --build
```

The API is published on port `8001`.
Login is disabled by the Compose configuration and Docker image. Anyone who can reach the API can
use it, so restrict network access if the service should not be public.
Redeploy the backend stack after updating the image or environment.

## Configuration

The frontend connects to this service by container DNS name or public URL. For an external frontend, set it to:

```text
BACKEND_URL=http://your-backend-host:8001
```
