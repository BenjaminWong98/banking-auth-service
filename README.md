# Banking Auth Service

The auth service registers users and issues bearer JWTs. It stores users in SQL Server through Spring Data R2DBC, hashes passwords with BCrypt, and checks credentials before issuing a token. The gateway uses the same signing secret to validate those tokens.

## API

The service listens on port `8081` by default. Through the gateway, add the `/auths` prefix.

| Method and service path | Purpose | JSON input |
| --- | --- | --- |
| `POST /register` | Register a new username | `username`, `password`, `email` |
| `POST /login` | Authenticate and return a bearer token in `data.token` | `username`, `password` |

Responses use the shared `ApiResponse<T>` envelope with `serviceId: auth-service`. Invalid credentials return HTTP `401` with code `B-1001`; a duplicate username returns HTTP `409` with code `B-1004`.

## Build and run

Use **JDK 21**, Maven, and **Spring Boot 4.0.5** as managed by the banking parent and BOM. For sibling checkouts, follow the [local dependency build order](../banking-common-utils/docs/webflux-feature-rollout.md#local-build).

- Set `JWT_SECRET` to the same value as the gateway (at least 32 UTF-8 bytes). `JWT_EXPIRATION_MS` defaults to `3600000` (one hour).
- Configure `spring.r2dbc` in [application.yml](src/main/resources/application.yml) or a profile override. Local defaults target SQL Server on `localhost:1433`, database `maybank_demo_db`. A live flow requires an existing `users` table.

```sh
mvn package
java -jar target/banking-auth-service-0.0.1-SNAPSHOT.jar
```

The auth tests use a mocked user repository to check login success, invalid credentials, and request validation without a live database.
