# 🚀 Quick Start Guide

## Option 1: Shell Scripts (Recommended)

### 1. Setup (First time only)
```bash
chmod +x setup.sh
./setup.sh
```

### 2. Build and Push to Git
```bash
./build-and-push.sh
```

### 3. Start All Services
```bash
./start-services.sh
```

### 4. Stop All Services
```bash
./stop-services.sh
```

## Option 2: Manual Commands

### Build
```bash
mvn clean install -DskipTests
```

### Run Services (3 terminals)
```bash
# Terminal 1: Service API
cd service-api && mvn spring-boot:run

# Terminal 2: Service ThirdParty
cd service-thirdparty && mvn spring-boot:run

# Terminal 3: Service Data
cd service-data && mvn spring-boot:run
```

### Push to Git
```bash
git init
git add .
git commit -m "Initial commit"
git remote add origin <YOUR_REPO_URL>
git push -u origin main
```

## 📍 Access Points

- **REST API**: http://localhost:8081
- **GraphQL**: http://localhost:8083/graphql
- **GraphiQL**: http://localhost:8083/graphiql
- **H2 Console**: http://localhost:8083/h2-console

## 🧪 Test Endpoints

### Create Customer (REST)
```bash
curl -X POST http://localhost:8081/api/v1/customers \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","phone":"0812345678"}'
```

### Get All Customers (REST)
```bash
curl http://localhost:8081/api/v1/customers
```

### GraphQL Query
```graphql
query {
  allCustomers {
    id
    name
    email
    status
  }
}
```

## 📊 Check Health

```bash
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:8083/actuator/health
```
