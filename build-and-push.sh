#!/bin/bash

REPO_URL="https://github.com/matichons/Demo.git"

echo "🚀 Building Customer Microservices..."
echo ""

# Build project
echo "📦 Running Maven build..."
mvn clean install -DskipTests

if [ $? -ne 0 ]; then
    echo "❌ Build failed!"
    exit 1
fi

echo ""
echo "✅ Build successful!"
echo ""

# Check if git is initialized
if [ ! -d ".git" ]; then
    echo "🔧 Initializing git repository..."
    git init
    git branch -M main
fi

# Add all files
echo "📝 Adding files to git..."
git add .

# Commit
echo "💾 Committing changes..."
git commit -m "Initial commit: Customer microservices with Java 21 Spring Boot 3.5.5

- service-api: REST API + Business Logic + gRPC Client
- service-thirdparty: gRPC Server + 3rd Party Integration
- service-data: GraphQL API + H2 Database
- Java 21 + Spring Boot 3.5.5
- Full microservices architecture"

# Set or update remote
echo "📡 Setting git remote..."
git remote remove origin 2>/dev/null
git remote add origin $REPO_URL

# Push
echo "⬆️  Pushing to git remote..."
echo "   Repo: $REPO_URL"
echo ""

git push -u origin main

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Successfully pushed to git!"
    echo "   View at: $REPO_URL"
else
    echo ""
    echo "❌ Push failed. Check your credentials and try again."
    echo "   You may need to authenticate with GitHub."
    exit 1
fi
