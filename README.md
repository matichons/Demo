# Customer Microservices

Java 21 + Spring Boot 3.5.5 Microservices Architecture

## 🏗️ Architecture

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │ REST
       ↓
┌─────────────────────────┐
│   service-api:8081      │
│   (REST + Business)    │
└──────┬──────────────────┘
       │ gRPC
       ↓
┌─────────────────────────┐       ┌──────────────┐
│ service-thirdparty:9090 │ ─────▶│ 3rd Party API│
│   (gRPC + External)     │       └──────────────┘
└─────────────────────────┘

┌─────────────────────────┐       ┌──────────────┐
│   service-data:8083     │ ─────▶│ H2 Database  │
│   (GraphQL + DB)        │       └──────────────┘
└─────────────────────────┘
```

## 📦 Services

| Service | Protocol | Port | Description |
|---------|----------|------|-------------|
| **service-api** | REST | 8081 | REST API endpoints with business logic |
| **service-thirdparty** | gRPC | 9090 | gRPC server for 3rd party integration |
| **service-data** | GraphQL | 8083 | GraphQL API for data operations |

## 🚀 Quick Start

### Prerequisites

- Java 21
- Maven 3.8+
- Git

### Build & Run

```bash
# Build all services
mvn clean install -DskipTests

# Run Service 1: REST API
cd service-api
mvn spring-boot:run

# Run Service 2: gRPC Server (new terminal)
cd service-thirdparty
mvn spring-boot:run

# Run Service 3: GraphQL (new terminal)
cd service-data
mvn spring-boot:run
```

## 📡 API Endpoints

### Service 1: REST API (Port 8081)

**Create Customer**
```bash
curl -X POST http://localhost:8081/api/v1/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "0812345678"
  }'
```

**Get Customer**
```bash
curl http://localhost:8081/api/v1/customers/1
```

**Get All Customers**
```bash
curl http://localhost:8081/api/v1/customers
```

### Service 3: GraphQL (Port 8083)

**GraphiQL Playground**
```
http://localhost:8083/graphiql
```

**Query Example**
```graphql
query {
  allCustomers {
    id
    name
    email
    phone
    status
    createdAt
  }
}
```

**Mutation Example**
```graphql
mutation {
  createCustomer(input: {
    name: "Jane Doe",
    email: "jane@example.com",
    phone: "0898765432",
    status: "ACTIVE",
    externalId: "EXT-123"
  }) {
    id
    name
    email
  }
}
```

### H2 Database Console

```
URL: http://localhost:8083/h2-console
JDBC URL: jdbc:h2:mem:customerdb
Username: sa
Password: password
```

## 🏃 Health Checks

- Service 1: `http://localhost:8081/actuator/health`
- Service 2: `http://localhost:8082/actuator/health`
- Service 3: `http://localhost:8083/actuator/health`

## 🔧 Configuration

Each service can be configured via `application.yml`:

- **service-api**: gRPC client settings
- **service-thirdparty**: gRPC server, 3rd party API URL
- **service-data**: Database, GraphQL settings

## 📝 Tech Stack

- **Java**: 21
- **Spring Boot**: 3.5.5
- **gRPC**: 1.68.0 (via grpc-spring-boot-starter)
- **GraphQL**: spring-boot-starter-graphql
- **Database**: H2 (in-memory)
- **Build Tool**: Maven
- **Lombok**: For reducing boilerplate

## 📚 gRPC Proto Definition

Located at `service-thirdparty/src/main/proto/thirdparty.proto`

```protobuf
service ThirdPartyService {
  rpc VerifyCustomer(VerifyCustomerRequest) returns (VerifyCustomerResponse);
}
```

## 🔄 Service Communication

1. **Client** → **service-api** (REST)
2. **service-api** → **service-thirdparty** (gRPC) → External API
3. **service-api** → **service-data** (GraphQL - to be implemented)

## 🎯 Future Enhancements

- [ ] Connect service-api to service-data via GraphQL
- [ ] Add Spring Cloud Gateway for API Gateway
- [ ] Implement service discovery (Eureka/Consul)
- [ ] Add distributed tracing (Zipkin/Observability)
- [ ] Implement circuit breakers (Resilience4j)
- [ ] Add authentication/authorization (Spring Security)
- [ ] Containerize with Docker
- [ ] Deploy with Kubernetes

## 📄 License

MIT License
