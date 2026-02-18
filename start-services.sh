#!/bin/bash

echo "🚀 Starting Customer Microservices..."
echo ""

# Check if build exists
if [ ! -d "service-api/target" ] || [ ! -d "service-thirdparty/target" ] || [ ! -d "service-data/target" ]; then
    echo "⚠️  Project not built yet!"
    echo "Running build first..."
    mvn clean install -DskipTests
fi

echo "📡 Starting Service 1: service-api (Port 8081)..."
cd service-api
mvn spring-boot:run &
API_PID=$!
cd ..

echo "⏳ Waiting for service-api to start..."
sleep 5

echo "📡 Starting Service 2: service-thirdparty (gRPC Port 9090)..."
cd service-thirdparty
mvn spring-boot:run &
THIRDPARTY_PID=$!
cd ..

echo "⏳ Waiting for service-thirdparty to start..."
sleep 5

echo "📡 Starting Service 3: service-data (GraphQL Port 8083)..."
cd service-data
mvn spring-boot:run &
DATA_PID=$!
cd ..

echo ""
echo "✅ All services started!"
echo ""
echo "📍 Service URLs:"
echo "  • REST API:      http://localhost:8081"
echo "  • gRPC Server:   localhost:9090"
echo "  • GraphQL:       http://localhost:8083/graphql"
echo "  • GraphiQL:      http://localhost:8083/graphiql"
echo "  • H2 Console:    http://localhost:8083/h2-console"
echo ""
echo "🔍 Health Checks:"
echo "  • service-api:      http://localhost:8081/actuator/health"
echo "  • service-thirdparty: http://localhost:8082/actuator/health"
echo "  • service-data:     http://localhost:8083/actuator/health"
echo ""
echo "To stop all services, run: kill $API_PID $THIRDPARTY_PID $DATA_PID"
echo ""

# Save PIDs for stopping later
echo "$API_PID" > .service-api.pid
echo "$THIRDPARTY_PID" > .service-thirdparty.pid
echo "$DATA_PID" > .service-data.pid

# Wait for user to stop
read -p "Press Enter to stop all services..."

echo ""
echo "🛑 Stopping all services..."
kill $API_PID $THIRDPARTY_PID $DATA_PID
rm -f .service-api.pid .service-thirdparty.pid .service-data.pid

echo "✅ All services stopped!"
