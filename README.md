# Stirling PDF Backend

This directory is an independent Spring Boot backend workspace.
New installations default to no login. Set `SECURITY_ENABLELOGIN=false` when
running with existing settings that previously enabled login.

## Local build

```sh
./gradlew :stirling-pdf:bootJar
```

## Docker

This stack and the frontend stack declare the shared `manage-pdf-internal` network identically, so they can be deployed in any order. Keep the network definition identical in both Compose files.

```sh
docker compose up -d --build
```

The image is built from this repository rather than pulled from Docker Hub. For a Portainer Git stack, use a standalone Docker environment that supports Git builds and redeploy the latest commit without forcing an image pull. If Portainer cannot access the build context, build and deploy with Docker Compose on the Docker host instead, or publish a prebuilt image to a registry.

The API listens on port `8001` inside the container and is published on host port `8002` (`http://<host>:8002`). The frontend still reaches it over the shared network. Login is disabled, so anyone who can reach port `8002` can use the API; firewall it or put it behind a proxy if it should not be public. Only attach trusted frontend and backend containers to this network.

Login remains disabled. Docker administrators and anyone with host/network access can reach the backend, and anyone who can reach the frontend can use its proxy. Restrict frontend access separately if needed. After redeployment, verify the old public API URL is inaccessible and a frontend operation succeeds.
