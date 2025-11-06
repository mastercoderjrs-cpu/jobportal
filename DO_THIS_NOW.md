# 🚀 DO THIS NOW - Railway Deployment

## Step 1: Create Backend Service (2 minutes)

**Option A: Via Railway Dashboard (Easiest)**
1. Open: https://railway.com/project/b370c187-e30f-4c52-b2fc-869f5f9ae062
2. Click **"+ New"** → **"GitHub Repo"**
3. Connect your GitHub and select `jobportal` repo
4. Railway will auto-detect and start building

**Option B: Via CLI (If you have GitHub repo)**
```powershell
railway add --service backend --repo your-github-username/jobportal
```

## Step 2: Link to Backend Service

```powershell
railway service
# Select your BACKEND service (not MySQL)
```

## Step 3: Set All Variables (Run this script)

```powershell
.\set-all-variables.ps1
```

**OR manually set each:**

```powershell
railway variables --set "SPRING_PROFILES_ACTIVE=railway"
railway variables --set "MYSQL_HOST=turntable.proxy.rlwy.net"
railway variables --set "MYSQL_PORT=44696"
railway variables --set "MYSQL_DATABASE=railway"
railway variables --set "MYSQL_USER=root"
railway variables --set "MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi"

# Generate JWT Secret (run this first):
$jwtSecret = -join ((48..57) + (65..90) + (97..122) | Get-Random -Count 64 | ForEach-Object {[char]$_})
railway variables --set "JWT_SECRET=$jwtSecret"
railway variables --set "JWT_EXPIRATION=86400000"

railway variables --set "MAIL_HOST=smtp.gmail.com"
railway variables --set "MAIL_PORT=587"
railway variables --set "MAIL_USERNAME=your-email@gmail.com"
railway variables --set "MAIL_PASSWORD=your-gmail-app-password"
railway variables --set "FRONTEND_URL=http://localhost:5173"
```

## Step 4: Deploy

Railway will auto-deploy, or manually:
```powershell
railway up
```

## ✅ That's It!

Your backend will be live at: `https://your-service-name.railway.app`

---

## 📝 Quick Reference:

**MySQL Credentials (Already Set Up):**
- Host: turntable.proxy.rlwy.net
- Port: 44696
- Database: railway
- User: root
- Password: kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi

**Project URL:** https://railway.com/project/b370c187-e30f-4c52-b2fc-869f5f9ae062

