# URL Shortener

A URL shortening service built with **Spring Boot 4** and **Hexagonal Architecture** (Ports & Adapters). Supports custom short codes, expiry times, and hit limits.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Runtime | Java 21 |
| Framework | Spring Boot 4 (Web MVC + Data JPA) |
| Build | Maven |
| Boilerplate | Lombok |

## Architecture

The project follows **Hexagonal Architecture**, keeping the domain model completely isolated from infrastructure concerns.

```
src/main/java/com/dani/urlshortener/
├── domain/
│   ├── model/          # ShortLink, ShortCode (pure domain objects)
│   └── exception/      # Domain exceptions
├── application/
│   ├── port/
│   │   ├── in/         # Use case interfaces (ShortenUrl, ResolveUrl, GetStats)
│   │   └── out/        # Repository & generator interfaces
│   └── service/        # Use case implementations
└── adapter/
    ├── in/web/         # REST controllers, request/response DTOs
    ├── out/persistence/ # JPA entities, repository adapter
    └── out/generator/  # Random short code generator
```

## API Reference

All endpoints are prefixed with `/api`. The server runs on port **8090** by default.

### Shorten a URL

```http
POST /api/shorten
Content-Type: application/json

{
  "targetUrl": "https://example.com/very/long/path",
  "code":      "my-alias",        // optional — auto-generated if omitted
  "expiresAt": "2026-12-31T23:59:59Z", // optional
  "maxHits":   100               // optional — 0 means unlimited
}
```

**Response** `201 Created`

```json
{
  "code":      "my-alias",
  "targetUrl": "https://example.com/very/long/path"
}
```

### Resolve a Short Link

```http
GET /api/{code}
```

**Response** `302 Found` — redirects to the target URL.

Returns `404` if the code does not exist, `410` if the link is expired or the hit limit has been reached.

### Get Link Stats

```http
GET /api/{code}/stats
```

**Response** `200 OK`

```json
{
  "code":         "my-alias",
  "targetUrl":    "https://example.com/very/long/path",
  "maxHits":      100,
  "remainingHits": 97,
  "expiresAt":    "2026-12-31T23:59:59Z",
  "expired":      false,
  "limitReached": false
}
```

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- A relational database (PostgreSQL, MySQL, H2, etc.)

### Configuration

Edit `src/main/resources/application.yaml` and fill in the datasource properties:

```yaml
spring:
  datasource:
    url:      jdbc:postgresql://localhost:5432/urlshortener
    username: your_username
    password: your_password
server:
  port: 8090
```

### Run

```bash
./mvnw spring-boot:run
```

### Build

```bash
./mvnw clean package
java -jar target/urlshortener-0.0.1-SNAPSHOT.jar
```

## Domain Rules

| Rule | Behaviour |
|------|-----------|
| `maxHits = 0` | Unlimited access |
| `maxHits > 0` | Access count is decremented on every redirect; returns `410` when `remainingHits` reaches 0 |
| `expiresAt` set | Returns `410` after the expiry timestamp |
| Custom `code` | Used as-is; must be unique |
| No `code` provided | A random short code is generated automatically |
