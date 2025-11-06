# Railway Setup - Complete Steps

## ✅ Already Completed:
1. ✅ Railway CLI installed
2. ✅ Logged in as: mastercoderjrs@gmail.com
3. ✅ Project created: "jobportal"
4. ✅ MySQL database added and configured

## 📋 Next Steps (Via Railway Dashboard):

### Step 1: Open Your Railway Project
Go to: https://railway.com/project/b370c187-e30f-4c52-b2fc-869f5f9ae062

### Step 2: Add Backend Service
1. In your Railway project dashboard, click **"+ New"** button
2. Select **"GitHub Repo"** (if your code is on GitHub) OR **"Empty Service"**
3. If using GitHub:
   - Connect your repository
   - Railway will auto-detect it's a Maven/Java project
4. If using Empty Service:
   - Click "Deploy from GitHub repo" or upload your code
   - Railway will detect the `pom.xml` and `railway.toml`

### Step 3: Set Environment Variables
Go to your **backend service** → **Variables** tab and add these:

```
SPRING_PROFILES_ACTIVE=railway

MYSQL_HOST=turntable.proxy.rlwy.net
MYSQL_PORT=44696
MYSQL_DATABASE=railway
MYSQL_USER=root
MYSQL_PASSWORD=kiXgXljTTQntHYEYRNmQjwNxUgXMXxUi

JWT_SECRET=<generate-a-strong-secret-key>
JWT_EXPIRATION=86400000

MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=<your-gmail@gmail.com>
MAIL_PASSWORD=<your-gmail-app-password>

FRONTEND_URL=<your-frontend-url>
```

**Important:**
- Replace `<generate-a-strong-secret-key>` with a random strong string (at least 32 characters)
- Replace `<your-gmail@gmail.com>` with your Gmail address
- Replace `<your-gmail-app-password>` with a Gmail App Password (not your regular password)
- Replace `<your-frontend-url>` with your frontend deployment URL

### Step 4: Deploy
1. Railway will automatically detect your Maven project
2. It will build using: `mvn clean package -DskipTests`
3. It will start with: `java -Dspring.profiles.active=railway -jar target/jobportal-backend-1.0.0.jar`
4. Check the **Deployments** tab for build logs
5. Once deployed, your backend will have a public URL like: `https://your-app.railway.app`

### Step 5: Verify Deployment
1. Check the deployment logs for any errors
2. Test the API endpoint:
   ```bash
   curl https://your-app.railway.app/api/jobs
   ```
3. Update your frontend to use the new backend URL

## 🔑 Getting Gmail App Password:
1. Go to your Google Account settings
2. Enable 2-Step Verification (if not already enabled)
3. Go to "App passwords" section
4. Generate a new app password for "Mail"
5. Use this 16-character password (not your regular Gmail password)

## 📝 Notes:
- The MySQL database is already set up and ready
- All configuration files (`railway.toml`, `application-railway.properties`) are ready
- CORS is configured to work with your frontend
- The backend will automatically create database tables on first run

## 🆘 Troubleshooting:
- If build fails: Check Java version (should be 17)
- If app won't start: Verify all environment variables are set
- If database connection fails: Check MySQL variables match
- Check logs in Railway dashboard → Deployments → View Logs

