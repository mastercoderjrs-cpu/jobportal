# Complete Railway Deployment - Step by Step

## 🎯 Quick Actions Needed:

### Step 1: Create Backend Service (In Railway Dashboard)

1. **Open Railway Dashboard:**
   - Go to: https://railway.com/project/b370c187-e30f-4c52-b2fc-869f5f9ae062
   - Or run: `railway open`

2. **Add Backend Service:**
   - Click **"+ New"** button (top right)
   - Select **"GitHub Repo"** (if your code is on GitHub)
     - Connect your GitHub account if needed
     - Select your `jobportal` repository
     - Railway will auto-detect it's a Maven project
   - **OR** Select **"Empty Service"** and upload your code

3. **Service will be created automatically**
   - Railway detects `pom.xml` and `railway.toml`
   - It will start building automatically

### Step 2: Set Environment Variables

Once the backend service is created, run this PowerShell script:

```powershell
# Link to backend service first
railway service
# Select your backend service (not MySQL)

# Then set variables
railway variables --set "SPRING_PROFILES_ACTIVE=railway"
railway variables --set "MYSQL_HOST=turntable.proxy.rlwy.net"
railway variables --set "MYSQL_PORT=44696"
railway variables --set "MYSQL_DATABASE=railway"
railway variables --set "MYSQL_USER=root"
railway variables --set "MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi"
railway variables --set "JWT_SECRET=CHANGE_THIS_TO_STRONG_SECRET_32_CHARS_MIN"
railway variables --set "JWT_EXPIRATION=86400000"
railway variables --set "MAIL_HOST=smtp.gmail.com"
railway variables --set "MAIL_PORT=587"
railway variables --set "MAIL_USERNAME=your-email@gmail.com"
railway variables --set "MAIL_PASSWORD=your-gmail-app-password"
railway variables --set "FRONTEND_URL=http://localhost:5173"
```

**OR** set them in the Railway Dashboard:
- Go to your **backend service** → **Variables** tab
- Add each variable one by one

### Step 3: Generate Strong JWT Secret

Run this to generate a secure JWT secret:
```powershell
-join ((48..57) + (65..90) + (97..122) | Get-Random -Count 64 | ForEach-Object {[char]$_})
```

Copy the output and use it for `JWT_SECRET`

### Step 4: Get Gmail App Password

1. Go to: https://myaccount.google.com/
2. Security → 2-Step Verification (enable if not enabled)
3. App passwords → Generate new app password
4. Select "Mail" and your device
5. Copy the 16-character password
6. Use it for `MAIL_PASSWORD`

### Step 5: Deploy

Railway will automatically deploy when:
- Service is created
- Code is pushed (if using GitHub)
- Variables are updated (unless `--skip-deploys` is used)

**OR** manually trigger deployment:
```bash
railway up
```

### Step 6: Verify Deployment

1. Check deployment logs in Railway dashboard
2. Your backend URL will be: `https://your-service-name.railway.app`
3. Test the API:
   ```bash
   curl https://your-service-name.railway.app/api/jobs
   ```

## 📋 Current Status:

✅ Railway CLI installed  
✅ Logged in as: mastercoderjrs@gmail.com  
✅ Project created: jobportal  
✅ MySQL database configured  
✅ Configuration files ready  
⏳ Backend service needs to be created (via dashboard)  
⏳ Environment variables need to be set  
⏳ Deployment pending  

## 🔗 Important Links:

- **Project Dashboard:** https://railway.com/project/b370c187-e30f-4c52-b2fc-869f5f9ae062
- **MySQL Host:** turntable.proxy.rlwy.net:44696
- **Database:** railway
- **User:** root

## 🚨 Important Notes:

1. **JWT_SECRET:** Must be changed from default! Use at least 32 characters.
2. **MAIL_PASSWORD:** Use Gmail App Password, NOT your regular password.
3. **FRONTEND_URL:** Update this when you deploy your frontend.
4. **MySQL Connection:** Uses external proxy URL for connection from backend service.

## 🆘 If Something Goes Wrong:

1. Check build logs in Railway dashboard
2. Check deployment logs
3. Verify all environment variables are set correctly
4. Ensure MySQL service is running
5. Check Java version (should be 17)

