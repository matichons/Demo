#!/bin/bash

echo "🛑 Stopping Customer Microservices..."
echo ""

# Stop service-api
if [ -f ".service-api.pid" ]; then
    PID=$(cat .service-api.pid)
    if ps -p $PID > /dev/null 2>&1; then
        echo "🛑 Stopping service-api (PID: $PID)..."
        kill $PID
    fi
    rm -f .service-api.pid
fi

# Stop service-thirdparty
if [ -f ".service-thirdparty.pid" ]; then
    PID=$(cat .service-thirdparty.pid)
    if ps -p $PID > /dev/null 2>&1; then
        echo "🛑 Stopping service-thirdparty (PID: $PID)..."
        kill $PID
    fi
    rm -f .service-thirdparty.pid
fi

# Stop service-data
if [ -f ".service-data.pid" ]; then
    PID=$(cat .service-data.pid)
    if ps -p $PID > /dev/null 2>&1; then
        echo "🛑 Stopping service-data (PID: $PID)..."
        kill $PID
    fi
    rm -f .service-data.pid
fi

# Kill all spring-boot processes (fallback)
echo "🧹 Cleaning up any remaining spring-boot processes..."
pkill -f "spring-boot:run"

echo ""
echo "✅ All services stopped!"
