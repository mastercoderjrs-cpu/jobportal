# Railway Deployment Guide

This guide will help you deploy the Job Portal backend to Railway.

## Prerequisites

1. A Railway account (sign up at [railway.app](https://railway.app))
2. Railway CLI installed (optional, for CLI deployment)
3. A MySQL database (Railway provides MySQL service)

## Deployment Steps

### Option 1: Deploy via Railway Dashboard (Recommended)

1. **Create a New Project**
   - Go to [railway.app](https://railway.app)
   - Click "New Project"
   - Select "Deploy from GitHub repo" (if your code is on GitHub) or "Empty Project"

2. **Add MySQL Database**
   - In your Railway project, click "New" → "Database" → "MySQL"
   - Railway will automatically create a MySQL database
   - Note the connection details (you'll need them for environment variables)

3. **Deploy the Backend**
   - If deploying from GitHub:
     - Connect your GitHub repository
     - Railway will auto-detect it's a Maven project
     - Set the root directory to the project root (not the `src` folder)
   - If deploying manually:
     - Click "New" → "GitHub Repo" or "Empty Service"
     - Upload your code or connect your repository

4. **Configure Environment Variables**
   
   Go to your service → Variables tab and add the following:

   **Required Variables:**
   ```
   SPRING_PROFILES_ACTIVE=railway
   
   # Database Configuration (from Railway MySQL service)
   MYSQL_HOST=<your-mysql-host>
   MYSQL_PORT=3306
   MYSQL_DATABASE=<your-database-name>
   MYSQL_USER=<your-database-user>
   MYSQL_PASSWORD=<your-database-password>
   
   # JWT Configuration (generate a strong secret)
   JWT_SECRET=<your-strong-jwt-secret-key>
   JWT_EXPIRATION=86400000
   
   # Mail Configuration
   MAIL_HOST=smtp.gmail.com
   MAIL_PORT=587
   MAIL_USERNAME=<your-gmail-address>
   MAIL_PASSWORD=<your-gmail-app-password>
   
   # Frontend URL (for CORS)
   FRONTEND_URL=<your-frontend-url>
   ```

   **How to get MySQL credentials:**
   - In Railway, go to your MySQL service
   - Click on the "Variables" tab
   - You'll see `MYSQLHOST`, `MYSQLPORT`, `MYSQLDATABASE`, `MYSQLUSER`, `MYSQLPASSWORD`
   - Use these values for the environment variables above

5. **Set Build Command** (if needed)
   - Railway should auto-detect Maven
   - If not, set build command: `mvn clean package -DskipTests`
   - Start command is already set in `railway.toml`

6. **Deploy**
   - Railway will automatically build and deploy
   - Check the "Deployments" tab for build logs
   - Once deployed, your service will have a public URL

### Option 2: Deploy via Railway CLI

1. **Install Railway CLI**
   ```bash
   npm i -g @railway/cli
   ```

2. **Login to Railway**
   ```bash
   railway login
   ```

3. **Initialize Railway in your project**
   ```bash
   railway init
   ```

4. **Link to existing project or create new**
   ```bash
   railway link
   ```

5. **Add MySQL Database**
   ```bash
   railway add mysql
   ```

6. **Set Environment Variables**
   ```bash
   railway variables set SPRING_PROFILES_ACTIVE=railway
   railway variables set JWT_SECRET=your-secret-key
   railway variables set MAIL_USERNAME=your-email@gmail.com
   railway variables set MAIL_PASSWORD=your-app-password
   railway variables set FRONTEND_URL=https://your-frontend-url.com
   ```

7. **Deploy**
   ```bash
   railway up
   ```

## Environment Variables Reference

| Variable | Description | Required | Default |
|----------|-------------|----------|---------|
| `SPRING_PROFILES_ACTIVE` | Spring profile to use | Yes | `railway` |
| `PORT` | Server port (Railway sets this automatically) | No | `8080` |
| `MYSQL_HOST` | MySQL host address | Yes | - |
| `MYSQL_PORT` | MySQL port | No | `3306` |
| `MYSQL_DATABASE` | Database name | Yes | - |
| `MYSQL_USER` | Database username | Yes | - |
| `MYSQL_PASSWORD` | Database password | Yes | - |
| `JWT_SECRET` | Secret key for JWT tokens | Yes | - |
| `JWT_EXPIRATION` | JWT token expiration in milliseconds | No | `86400000` |
| `MAIL_HOST` | SMTP server host | No | `smtp.gmail.com` |
| `MAIL_PORT` | SMTP server port | No | `587` |
| `MAIL_USERNAME` | Email username | Yes | - |
| `MAIL_PASSWORD` | Email password/app password | Yes | - |
| `FRONTEND_URL` | Frontend URL for CORS | Yes | - |

## Getting MySQL Connection Details from Railway

1. Go to your MySQL service in Railway
2. Click on the "Variables" tab
3. You'll see these variables:
   - `MYSQLHOST` → Use for `MYSQL_HOST`
   - `MYSQLPORT` → Use for `MYSQL_PORT`
   - `MYSQLDATABASE` → Use for `MYSQL_DATABASE`
   - `MYSQLUSER` → Use for `MYSQL_USER`
   - `MYSQLPASSWORD` → Use for `MYSQL_PASSWORD`

## Gmail App Password Setup

If using Gmail for email sending:

1. Go to your Google Account settings
2. Enable 2-Step Verification
3. Go to "App passwords"
4. Generate a new app password for "Mail"
5. Use this app password (not your regular password) for `MAIL_PASSWORD`

## Verifying Deployment

1. Check the deployment logs in Railway dashboard
2. Once deployed, Railway provides a public URL (e.g., `https://your-app.railway.app`)
3. Test the API:
   ```bash
   curl https://your-app.railway.app/api/jobs
   ```
4. Check health endpoint (configured in `railway.toml`):
   ```bash
   curl https://your-app.railway.app/api/jobs
   ```

## Troubleshooting

### Build Fails
- Check Java version (should be 17)
- Verify `pom.xml` is correct
- Check build logs in Railway dashboard

### Application Won't Start
- Verify all required environment variables are set
- Check application logs in Railway dashboard
- Ensure MySQL database is accessible
- Verify JWT_SECRET is set

### Database Connection Issues
- Verify MySQL service is running
- Check MySQL connection variables are correct
- Ensure database exists
- Check network connectivity

### CORS Issues
- Verify `FRONTEND_URL` is set correctly
- Check SecurityConfig CORS configuration
- Ensure frontend URL matches exactly (including protocol and port)

## Post-Deployment

1. **Update Frontend API URL**
   - Update your frontend configuration to point to the Railway backend URL
   - Example: `https://your-app.railway.app/api`

2. **Test All Endpoints**
   - Test authentication endpoints
   - Test job listing and creation
   - Test application submission

3. **Monitor Logs**
   - Use Railway's logs feature to monitor application behavior
   - Set up alerts if needed

## Additional Resources

- [Railway Documentation](https://docs.railway.app)
- [Railway Discord](https://discord.gg/railway)
- [Spring Boot on Railway](https://docs.railway.app/guides/spring-boot)

