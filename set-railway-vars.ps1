# PowerShell script to set Railway environment variables
# Run this after creating the backend service in Railway

# First, link to your backend service (not MySQL)
# railway service -> select backend service

Write-Host "Setting Railway environment variables..." -ForegroundColor Green

# Spring Profile
railway variables set SPRING_PROFILES_ACTIVE=railway

# MySQL Configuration
railway variables set MYSQL_HOST=turntable.proxy.rlwy.net
railway variables set MYSQL_PORT=44696
railway variables set MYSQL_DATABASE=railway
railway variables set MYSQL_USER=root
railway variables set MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi

# JWT Configuration - CHANGE THIS!
$jwtSecret = Read-Host "Enter a strong JWT secret (or press Enter to use default - NOT RECOMMENDED)"
if ([string]::IsNullOrWhiteSpace($jwtSecret)) {
    $jwtSecret = "CHANGE_THIS_TO_A_STRONG_SECRET_KEY_AT_LEAST_32_CHARACTERS_LONG"
    Write-Host "Using default JWT secret - PLEASE CHANGE THIS!" -ForegroundColor Yellow
}
railway variables set JWT_SECRET=$jwtSecret
railway variables set JWT_EXPIRATION=86400000

# Mail Configuration
$mailUser = Read-Host "Enter your Gmail address"
$mailPass = Read-Host "Enter your Gmail App Password" -AsSecureString
$mailPassPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto([Runtime.InteropServices.Marshal]::SecureStringToBSTR($mailPass))
railway variables set MAIL_HOST=smtp.gmail.com
railway variables set MAIL_PORT=587
railway variables set MAIL_USERNAME=$mailUser
railway variables set MAIL_PASSWORD=$mailPassPlain

# Frontend URL
$frontendUrl = Read-Host "Enter your frontend URL (e.g., http://localhost:5173 or https://your-frontend.railway.app)"
railway variables set FRONTEND_URL=$frontendUrl

Write-Host "`nEnvironment variables set successfully!" -ForegroundColor Green
Write-Host "Now deploy your service with: railway up" -ForegroundColor Cyan

