#!/bin/bash

# Job Portal Deployment Script for Hostinger
# This script builds and prepares files for deployment to jobportal.apkajarurat.com

set -e

echo "🚀 Starting Job Portal Deployment to Hostinger..."
echo ""

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Configuration
DOMAIN="jobportal.apkajarurat.com"
BACKEND_API_URL="https://api.apkajarurat.com/api"  # Update this with your backend URL
FRONTEND_DIR="frontend"
BACKEND_DIR="."

echo -e "${YELLOW}Configuration:${NC}"
echo "  Domain: $DOMAIN"
echo "  Backend API: $BACKEND_API_URL"
echo ""

# ============================================
# FRONTEND DEPLOYMENT
# ============================================
echo -e "${GREEN}📦 Building Frontend...${NC}"

cd $FRONTEND_DIR

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo -e "${RED}❌ Node.js is not installed. Please install Node.js first.${NC}"
    exit 1
fi

# Install dependencies
echo "Installing dependencies..."
npm install

# Build with production API URL
echo "Building with API URL: $BACKEND_API_URL"
VITE_API_BASE_URL=$BACKEND_API_URL npm run build

if [ ! -d "dist" ]; then
    echo -e "${RED}❌ Build failed. dist directory not found.${NC}"
    exit 1
fi

echo -e "${GREEN}✅ Frontend build successful${NC}"
cd ..

# ============================================
# BACKEND DEPLOYMENT PREPARATION
# ============================================
echo ""
echo -e "${YELLOW}📦 Preparing Backend...${NC}"

# Check if Maven is installed
if command -v mvn &> /dev/null; then
    echo "Building Spring Boot JAR..."
    mvn clean package -DskipTests
    
    if [ -f "target/jobportal-backend-1.0.0.jar" ]; then
        echo -e "${GREEN}✅ Backend JAR built successfully${NC}"
    else
        echo -e "${YELLOW}⚠️  Backend JAR not found, but continuing...${NC}"
    fi
else
    echo -e "${YELLOW}⚠️  Maven not found. Skipping backend build.${NC}"
fi

# ============================================
# DEPLOYMENT SUMMARY
# ============================================
echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}✅ Deployment Package Ready!${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""
echo -e "${YELLOW}📋 Deployment Instructions:${NC}"
echo ""
echo -e "${GREEN}1. FRONTEND DEPLOYMENT (Required):${NC}"
echo "   - Upload contents of: ${FRONTEND_DIR}/dist/"
echo "   - To Hostinger directory: /home/u529002218/domains/apkajarurat.com/public_html/jobportal/"
echo "   - Or via FTP/SFTP to: public_html/jobportal/"
echo ""
echo -e "${GREEN}2. BACKEND DEPLOYMENT (Choose one option):${NC}"
echo ""
echo -e "${YELLOW}   Option A: Hostinger VPS (Recommended)${NC}"
echo "   - Purchase/use Hostinger VPS"
echo "   - Upload JAR: target/jobportal-backend-1.0.0.jar"
echo "   - Install Java 17, MySQL, and run the application"
echo ""
echo -e "${YELLOW}   Option B: Cloud Service${NC}"
echo "   - Deploy to Railway, Render, or Heroku"
echo "   - Update BACKEND_API_URL in this script"
echo ""
echo -e "${YELLOW}   Option C: Different Subdomain${NC}"
echo "   - Deploy backend to api.apkajarurat.com"
echo "   - Use Hostinger's Node.js hosting (if available)"
echo ""
echo -e "${GREEN}3. CONFIGURE BACKEND API URL:${NC}"
echo "   Current setting: $BACKEND_API_URL"
echo "   Update this in the script if your backend is at a different URL"
echo ""
echo -e "${GREEN}4. DATABASE SETUP:${NC}"
echo "   - Create MySQL database in Hostinger hPanel"
echo "   - Update application.properties with database credentials"
echo ""
echo -e "${YELLOW}⚠️  IMPORTANT:${NC}"
echo "   Hostinger shared hosting does NOT support Java Spring Boot."
echo "   You need VPS or external service for the backend."
echo ""
echo -e "${GREEN}✅ Frontend files ready at: ${FRONTEND_DIR}/dist/${NC}"
if [ -f "target/jobportal-backend-1.0.0.jar" ]; then
    echo -e "${GREEN}✅ Backend JAR ready at: target/jobportal-backend-1.0.0.jar${NC}"
fi
echo ""

