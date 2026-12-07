# Stirling PDF Backend

This directory is an independent Spring Boot backend workspace.
New installations default to no login. Set `SECURITY_ENABLELOGIN=false` when
running with existing settings that previously enabled login.

## Local build

```sh
./gradlew :stirling-pdf:bootJar
```

## Docker

Create the shared network once on the Docker host:

```sh
sudo docker network inspect manage-pdf-internal >/dev/null 2>&1 || sudo docker network create --driver bridge manage-pdf-internal
```

```sh
docker compose up -d --build
```

The API listens on port `8001` inside the container but is not published on the host. Deploy the frontend on the same host and shared network, and disable the old public backend proxy host. Only attach trusted frontend and backend containers to this network.

Login remains disabled. Docker administrators and anyone with host/network access can reach the backend, and anyone who can reach the frontend can use its proxy. Restrict frontend access separately if needed. After redeployment, verify the old public API URL is inaccessible and a frontend operation succeeds.
