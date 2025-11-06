#!/bin/bash

# Job Portal Frontend Deployment Script for Opalstack
# This script helps build and deploy the React frontend to Opalstack

set -e

echo "🚀 Starting Job Portal Frontend Deployment..."

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js first."
    exit 1
fi

# Check if npm is installed
if ! command -v npm &> /dev/null; then
    echo "❌ npm is not installed. Please install npm first."
    exit 1
fi

echo "✅ Prerequisites check passed"

# Navigate to frontend directory
cd frontend

# Install dependencies
echo "📦 Installing dependencies..."
npm install

# Set environment variable for API URL
# Update this with your production backend URL
export VITE_API_BASE_URL="${VITE_API_BASE_URL:-https://yourdomain.com/api}"

echo "🏗️  Building frontend with API URL: $VITE_API_BASE_URL"

# Build the application
npm run build

# Check if build was successful
if [ ! -d "dist" ]; then
    echo "❌ Build failed. dist directory not found."
    exit 1
fi

echo "✅ Build successful"

# Create deployment package
cd ..
echo "📁 Preparing deployment package..."

# Instructions for manual deployment
echo ""
echo "📋 Deployment Instructions:"
echo "=========================="
echo ""
echo "1. Upload the contents of frontend/dist/ to your Opalstack static app directory:"
echo "   Location: ~/apps/your-frontend-app/"
echo ""
echo "2. Make sure all files are uploaded including:"
echo "   - index.html"
echo "   - assets/ directory"
echo "   - All other static files"
echo ""
echo "3. Verify the API URL in your environment:"
echo "   Current: $VITE_API_BASE_URL"
echo ""
echo "✅ Deployment package ready at: frontend/dist/"
echo ""
echo "📝 Next steps:"
echo "   - Upload dist/ contents to ~/apps/your-frontend-app/"
echo "   - Configure your Site to route / to this static app"
echo "   - Configure your Site to route /api/* to your backend app"
echo ""


