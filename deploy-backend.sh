#!/bin/bash

# Job Portal Backend Deployment Script for Opalstack
# This script helps deploy the Spring Boot backend to Opalstack

set -e

echo "🚀 Starting Job Portal Backend Deployment..."

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven first."
    exit 1
fi

# Check if Java 17 is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 first."
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | sed '/^1\./s///' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java 17 or higher is required. Current version: $JAVA_VERSION"
    exit 1
fi

echo "✅ Prerequisites check passed"

# Build the application
echo "📦 Building Spring Boot application..."
mvn clean package -DskipTests

# Check if build was successful
if [ ! -f "target/jobportal-backend-1.0.0.jar" ]; then
    echo "❌ Build failed. JAR file not found."
    exit 1
fi

echo "✅ Build successful"

# Create deployment directory structure
echo "📁 Preparing deployment files..."

# Instructions for manual deployment
echo ""
echo "📋 Deployment Instructions:"
echo "=========================="
echo ""
echo "1. Upload the JAR file to your Opalstack server:"
echo "   Location: ~/apps/your-backend-app/"
echo ""
echo "2. Create a startup script (start.sh) in the app directory:"
echo "   #!/bin/bash"
echo "   cd ~/apps/your-backend-app"
echo "   java -jar -Dspring.profiles.active=production jobportal-backend-1.0.0.jar"
echo ""
echo "3. Make the script executable:"
echo "   chmod +x start.sh"
echo ""
echo "4. Create a systemd service or use nohup to run in background:"
echo "   nohup ./start.sh > app.log 2>&1 &"
echo ""
echo "5. Configure your application.properties with production database credentials"
echo ""
echo "✅ Deployment package ready at: target/jobportal-backend-1.0.0.jar"
echo ""


