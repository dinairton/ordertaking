# Order Taking Microservice

A Spring Boot REST microservice for capturing telecommunications orders, validating customer and product information, and publishing orders to RabbitMQ for downstream processing, such as the Care microservice.

## Features

- JWT-based stateless authentication with a 15-minute token lifetime.
- Customer and product validation using Jakarta Bean Validation.
- Product/package compatibility checks.
- Automatic order and client UUID generation and order timestamps.
- Asynchronous JSON messaging through RabbitMQ.
- OpenAPI documentation and Swagger UI.
- File logging and automated tests.

## Technology stack

| Technology | Version / purpose |
|---|---|
| Java | 21 |
| Spring Boot | 4.1.0 (as declared in `pom.xml`) |
| Spring MVC | REST API |
| Spring Security / OAuth2 Resource Server | HS256 JWT authentication |
| Spring AMQP | RabbitMQ messaging |
| Springdoc OpenAPI | 2.8.14 |
| Lombok | DTOs and dependency injection |
| Maven | Build and dependency management |
| JUnit / Testcontainers | Testing |
| Docker Compose | Local infrastructure |

## Architecture

```mermaid
flowchart LR
    A[API client] -->|POST /login| B[Authentication]
    B -->|JWT| A
    A -->|Authenticated order request| C[Order Controller]
    C --> D[Order Service]
    D -->|JSON order| E[RabbitMQ direct exchange]
    E --> F[Durable order queue]
    F -.-> G[Downstream consumer / Care]
```

The service validates the request, checks each product/package combination, generates identifiers and a creation timestamp, publishes the enriched order, and returns it to the caller. It does not persist orders in a local database. Downstream approval or fulfillment is outside this service's responsibility.

## Getting started

### Prerequisites

- JDK 21
- Docker and Docker Compose
- Maven, or the included Maven Wrapper

From the project root, start RabbitMQ, MariaDb, Mailpit:

The supplied Compose file also defines MariaDB and Mailpit for the wider environment. They are not required by the Order Taking application itself. To start the full stack, first create the external `app-network` Docker network if it does not already exist:

```bash
docker network create app-network
docker compose up -d
```

If another microservice already runs the shared infrastructure, reuse it rather than starting duplicate containers on the same ports.

### Configuration

Configuration is located in `src/main/resources/application.properties`.

| Property | Default / description |
|---|---|
| `spring.application.name` | `order-taking` |
| `server.port` | `8085` |
| `spring.profiles.active` | `dev` |
| `security.jwt.secret` | Base64-encoded key, at least 32 decoded bytes |
| `spring.rabbitmq.host` | `localhost` |
| `spring.rabbitmq.port` | `5672` |
| `spring.rabbitmq.username` | Broker username |
| `spring.rabbitmq.password` | Broker password |
| `spring.rabbitmq.virtual-host` | `/` |
| `logging.file.name` | `logs/ordertaking.log` |

For local development, generate a signing key and configure the broker credentials to match your RabbitMQ instance:

```bash
export SECURITY_JWT_SECRET="$(openssl rand -base64 32)"
export SPRING_RABBITMQ_USERNAME=guest
export SPRING_RABBITMQ_PASSWORD=guest
```

The guest credentials above match the local Compose configuration; do not use them in production.

### Run the application

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

| Resource | URL |
|---|---|
| API | http://localhost:8085 |
| Swagger UI | http://localhost:8085/swagger-ui/index.html |
| OpenAPI JSON | http://localhost:8085/v3/api-docs |
| RabbitMQ management | http://localhost:15672 |

## REST API

| Method | Endpoint | Authentication | Description |
|---|---|---|---|
| POST | `/login` | Public | Authenticate and issue a JWT |
| POST | `/api/order-taking/create` | Bearer JWT | Validate and publish an order |
| GET | `/v3/api-docs` | Public | OpenAPI definition |

### Authenticate

The current implementation uses an in-memory development user defined in `SecurityConfig.java`. Replace the placeholders below with configured credentials.

```bash
curl -X POST http://localhost:8085/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"YOUR_USERNAME","password":"YOUR_PASSWORD"}'
```

Response:

```json
{"token":"<JWT>"}
```

### Create an order

```bash
curl -X POST http://localhost:8085/api/order-taking/create \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT' \
  -d '{
    "client": {
      "firstName": "Jane",
      "lastName": "Doe",
      "phoneNumber": "+351910000000",
      "email": "jane@example.com",
      "installationAddress": "Example Street, Lisbon",
      "installationDate": "2027-01-15T10:00:00"
    },
    "products": [
      {"productName": "Internet", "packageName": "Internet_1Gbps"},
      {"productName": "TV", "packageName": "TV_90_Channels"}
    ]
  }'
```

A successful request returns HTTP `200 OK` with the enriched order, including `orderId`, `client.clientId` and `createdOn` (formatted as `yyyy-MM-dd HH:mm:ss`). It does not indicate downstream approval.

### Supported products

Enum values are case-sensitive.

| Product | Packages |
|---|---|
| `Internet` | `Internet_250Mbps`, `Internet_1Gbps` |
| `TV` | `TV_90_Channels`, `TV_140_Channels` |
| `Telephony` | `Telephony_Free_On_net_Calls`, `Telephony_Unlimited_Calls` |
| `Mobile` | `Mobile_Prepaid`, `Mobile_Postpaid` |

### Validation and errors

The client, nonempty products list, first name, last name, valid email, installation address and installation date are required. Phone number is optional. Every product requires both enum fields. The service checks that the package enum name contains the product enum name.

- Invalid product/package combinations return HTTP 400 with `Invalid product.`
- Malformed JSON or invalid enum values return HTTP 400 with an error map.
- Bean validation failures return HTTP 400 through Spring MVC.
- Protected requests without a valid token are rejected by Spring Security.

## RabbitMQ integration

| Setting | Value |
|---|---|
| Exchange | `orders.taking.exchange` |
| Exchange type | Direct |
| Queue | `orders.taking.queue` |
| Queue durability | Durable |
| Routing key | `orders.taking.routing.key` |
| Serialization | Jackson JSON message converter |

The publisher uses `RabbitTemplate.convertAndSend`. The configured template retry policy uses three maximum attempts, an initial interval of 1,000 ms and a multiplier of 2. The payload is the enriched `OrderDto` returned by the API. Consumers should use compatible field names and enum values.

## Testing and building

```bash
./mvnw test
./mvnw clean package
java -jar target/ordertaking-0.0.1-SNAPSHOT.jar
```

The project includes application, service and controller tests. Docker is needed for tests that use RabbitMQ Testcontainers.

## Project structure

```text
ordertaking/
├── docker-compose.yaml
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/ordertaking/
    │   │   ├── config/       # Security, RabbitMQ, OpenAPI
    │   │   ├── controller/   # REST endpoints and exception handling
    │   │   ├── dto/          # Order, client, product and enums
    │   │   ├── service/      # Order publishing and JWT generation
    │   │   └── OrderTakingApplication.java
    │   └── resources/application.properties
    └── test/                 # Application, controller and service tests
```

## Security and production considerations

- Replace the hardcoded development user with a managed identity or credential store.
- Rotate any committed JWT secret and move secrets into environment variables or a secret manager.
- Use HTTPS and restricted RabbitMQ credentials and network access.
- Consider publisher confirms, unroutable-message handling and idempotency before relying on delivery guarantees.
- Restrict access to Swagger and management interfaces in production.
- Protect customer personal data in messages, logs and downstream systems.
- Exclude generated `target/`, logs, IDE metadata and local secrets from version control.

## License

No project license was identified in the inspected source. Add an appropriate license before distributing the project.

---

Documentation is based on the supplied source and configuration. Commands and integration behavior have not been independently executed or verified.
