# Complete Railway Environment Variables Setup Script
# Run this AFTER creating the backend service in Railway dashboard

Write-Host "🚀 Setting Railway Environment Variables..." -ForegroundColor Green
Write-Host ""

# First, make sure you're linked to the BACKEND service (not MySQL)
Write-Host "⚠️  IMPORTANT: Make sure you've selected your BACKEND service!" -ForegroundColor Yellow
Write-Host "Run: railway service (and select backend service)" -ForegroundColor Yellow
Write-Host ""
$confirm = Read-Host "Have you linked to the backend service? (y/n)"
if ($confirm -ne "y" -and $confirm -ne "Y") {
    Write-Host "Please link to backend service first: railway service" -ForegroundColor Red
    exit
}

# Spring Profile
Write-Host "Setting SPRING_PROFILES_ACTIVE..." -ForegroundColor Cyan
railway variables --set "SPRING_PROFILES_ACTIVE=railway"

# MySQL Configuration
Write-Host "Setting MySQL variables..." -ForegroundColor Cyan
railway variables --set "MYSQL_HOST=turntable.proxy.rlwy.net"
railway variables --set "MYSQL_PORT=44696"
railway variables --set "MYSQL_DATABASE=railway"
railway variables --set "MYSQL_USER=root"
railway variables --set "MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi"

# JWT Configuration
Write-Host ""
Write-Host "JWT Configuration:" -ForegroundColor Yellow
$jwtSecret = Read-Host "Enter a strong JWT secret (min 32 chars, or press Enter to generate)"
if ([string]::IsNullOrWhiteSpace($jwtSecret)) {
    # Generate a random 64-character secret
    $chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*"
    $jwtSecret = -join ((1..64) | ForEach-Object { $chars[(Get-Random -Maximum $chars.Length)] })
    Write-Host "Generated JWT Secret: $jwtSecret" -ForegroundColor Green
}
railway variables --set "JWT_SECRET=$jwtSecret"
railway variables --set "JWT_EXPIRATION=86400000"

# Mail Configuration
Write-Host ""
Write-Host "Mail Configuration:" -ForegroundColor Yellow
$mailUser = Read-Host "Enter your Gmail address"
$mailPass = Read-Host "Enter your Gmail App Password" -AsSecureString
$BSTR = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($mailPass)
$mailPassPlain = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto($BSTR)
railway variables --set "MAIL_HOST=smtp.gmail.com"
railway variables --set "MAIL_PORT=587"
railway variables --set "MAIL_USERNAME=$mailUser"
railway variables --set "MAIL_PASSWORD=$mailPassPlain"

# Frontend URL
Write-Host ""
Write-Host "Frontend Configuration:" -ForegroundColor Yellow
$frontendUrl = Read-Host "Enter your frontend URL (e.g., http://localhost:5173 or https://your-frontend.railway.app)"
if ([string]::IsNullOrWhiteSpace($frontendUrl)) {
    $frontendUrl = "http://localhost:5173"
}
railway variables --set "FRONTEND_URL=$frontendUrl"

Write-Host ""
Write-Host "✅ All environment variables set successfully!" -ForegroundColor Green
Write-Host ""
Write-Host "Next steps:" -ForegroundColor Cyan
Write-Host "1. Check Railway dashboard for deployment status" -ForegroundColor White
Write-Host "2. Your backend will be available at: https://your-service.railway.app" -ForegroundColor White
Write-Host "3. Test with: curl https://your-service.railway.app/api/jobs" -ForegroundColor White

