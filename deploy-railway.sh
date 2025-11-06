#!/bin/bash
# Railway deployment script for backend

echo "🚀 Starting Railway deployment..."

# Check if Railway CLI is installed
if ! command -v railway &> /dev/null; then
    echo "❌ Railway CLI not found. Install it with: npm install -g @railway/cli"
    exit 1
fi

# Check if logged in
if ! railway whoami &> /dev/null; then
    echo "❌ Not logged in to Railway. Run: railway login"
    exit 1
fi

echo "✅ Railway CLI ready"

# Link to backend service (user needs to select backend service, not MySQL)
echo "📋 Please select your BACKEND service (not MySQL) when prompted:"
railway service

# Set environment variables
echo "🔧 Setting environment variables..."

railway variables set SPRING_PROFILES_ACTIVE=railway

# MySQL Configuration
railway variables set MYSQL_HOST=turntable.proxy.rlwy.net
railway variables set MYSQL_PORT=44696
railway variables set MYSQL_DATABASE=railway
railway variables set MYSQL_USER=root
railway variables set MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi

# JWT Configuration
read -p "Enter JWT Secret (or press Enter for default - NOT RECOMMENDED): " jwt_secret
if [ -z "$jwt_secret" ]; then
    jwt_secret="CHANGE_THIS_TO_A_STRONG_SECRET_KEY_AT_LEAST_32_CHARACTERS_LONG"
    echo "⚠️  Using default JWT secret - PLEASE CHANGE THIS!"
fi
railway variables set JWT_SECRET="$jwt_secret"
railway variables set JWT_EXPIRATION=86400000

# Mail Configuration
read -p "Enter Gmail address: " mail_user
read -sp "Enter Gmail App Password: " mail_pass
echo
railway variables set MAIL_HOST=smtp.gmail.com
railway variables set MAIL_PORT=587
railway variables set MAIL_USERNAME="$mail_user"
railway variables set MAIL_PASSWORD="$mail_pass"

# Frontend URL
read -p "Enter Frontend URL (e.g., http://localhost:5173): " frontend_url
railway variables set FRONTEND_URL="$frontend_url"

echo "✅ Environment variables set!"

# Deploy
echo "🚀 Deploying to Railway..."
railway up

echo "✅ Deployment complete!"
echo "Check your Railway dashboard for the deployment URL"

