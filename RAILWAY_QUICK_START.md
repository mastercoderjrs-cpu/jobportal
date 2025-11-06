# Railway Quick Start Guide

## Quick Deployment Steps

1. **Create Railway Account & Project**
   - Go to [railway.app](https://railway.app) and sign up
   - Create a new project

2. **Add MySQL Database**
   - Click "New" → "Database" → "MySQL"
   - Railway will create the database automatically

3. **Deploy Backend**
   - Click "New" → "GitHub Repo" (or upload code)
   - Railway will auto-detect Maven project

4. **Set Environment Variables**
   
   In your service → Variables tab, add:
   
   ```
   SPRING_PROFILES_ACTIVE=railway
   ```
   
   Then get MySQL credentials from your MySQL service → Variables tab:
   - Copy `MYSQLHOST` → Set as `MYSQL_HOST`
   - Copy `MYSQLPORT` → Set as `MYSQL_PORT` (usually 3306)
   - Copy `MYSQLDATABASE` → Set as `MYSQL_DATABASE`
   - Copy `MYSQLUSER` → Set as `MYSQL_USER`
   - Copy `MYSQLPASSWORD` → Set as `MYSQL_PASSWORD`
   
   Add these required variables:
   ```
   JWT_SECRET=<generate-a-strong-secret-key>
   MAIL_USERNAME=<your-gmail@gmail.com>
   MAIL_PASSWORD=<gmail-app-password>
   FRONTEND_URL=<your-frontend-url>
   ```

5. **Deploy**
   - Railway will automatically build and deploy
   - Your backend will be available at: `https://your-app.railway.app`

## Required Environment Variables Checklist

- [ ] `SPRING_PROFILES_ACTIVE=railway`
- [ ] `MYSQL_HOST` (from Railway MySQL service)
- [ ] `MYSQL_PORT` (usually 3306)
- [ ] `MYSQL_DATABASE` (from Railway MySQL service)
- [ ] `MYSQL_USER` (from Railway MySQL service)
- [ ] `MYSQL_PASSWORD` (from Railway MySQL service)
- [ ] `JWT_SECRET` (generate a strong random string)
- [ ] `MAIL_USERNAME` (your Gmail address)
- [ ] `MAIL_PASSWORD` (Gmail app password, not regular password)
- [ ] `FRONTEND_URL` (your frontend deployment URL)

## Testing Deployment

Once deployed, test with:
```bash
curl https://your-app.railway.app/api/jobs
```

Should return a JSON response with jobs (or empty array).

## Need Help?

See `DEPLOY_RAILWAY.md` for detailed instructions and troubleshooting.

