#!/bin/bash

echo "🔧 Setting up Customer Microservices..."
echo ""

# Make scripts executable
chmod +x build-and-push.sh
chmod +x start-services.sh
chmod +x stop-services.sh
chmod +x setup.sh

echo "✅ Scripts are now executable!"
echo ""
echo "🚀 To build and push to git:"
echo "  ./build-and-push.sh"
echo ""
echo "▶️  To start all services:"
echo "  ./start-services.sh"
echo ""
echo "🛑 To stop all services:"
echo "  ./stop-services.sh"
