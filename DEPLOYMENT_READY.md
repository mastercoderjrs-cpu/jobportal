# ✅ Deployment Package Ready!

## 📦 Built Files

### Frontend (React)
- **Location**: `frontend/dist/`
- **Status**: ✅ Built successfully
- **API URL**: `https://api.apkajarurat.com/api`
- **Size**: ~800 KB (minified)

### Backend (Spring Boot)
- **Location**: `target/jobportal-backend-1.0.0.jar`
- **Status**: ✅ Built successfully
- **Size**: ~50-60 MB (with dependencies)

## 🚀 Quick Deployment Guide

### Step 1: Deploy Frontend to Hostinger

**Option A: Via File Manager (Easiest)**
1. Login to Hostinger hPanel: https://hpanel.hostinger.com
2. Go to **File Manager**
3. Navigate to: `domains/apkajarurat.com/public_html/`
4. Create folder: `jobportal` (if it doesn't exist)
5. Upload **ALL files** from `frontend/dist/` to `jobportal/`
6. Ensure `index.html` is directly in `jobportal/` folder

**Option B: Via FTP/SFTP**
```bash
# Using FileZilla or similar FTP client
Host: ftp.apkajarurat.com (or IP from hPanel)
Username: u529002218
Password: [Your FTP password]

# Upload all files from frontend/dist/ to:
/public_html/jobportal/
```

### Step 2: Deploy Backend

**⚠️ IMPORTANT**: Hostinger shared hosting does NOT support Java Spring Boot.

**Choose ONE of these options:**

#### Option 1: Hostinger VPS (Recommended)
1. Purchase/activate Hostinger VPS
2. SSH into your VPS
3. Install Java 17:
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk
   ```
4. Install MySQL:
   ```bash
   sudo apt install mysql-server
   sudo mysql_secure_installation
   ```
5. Create database:
   ```sql
   CREATE DATABASE jobportal;
   CREATE USER 'jobportal_user'@'localhost' IDENTIFIED BY 'your_secure_password';
   GRANT ALL PRIVILEGES ON jobportal.* TO 'jobportal_user'@'localhost';
   FLUSH PRIVILEGES;
   ```
6. Upload JAR file via SCP:
   ```bash
   scp target/jobportal-backend-1.0.0.jar user@your-vps-ip:/home/user/apps/
   ```
7. Create `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
   spring.datasource.username=jobportal_user
   spring.datasource.password=your_secure_password
   spring.web.cors.allowed-origins=https://jobportal.apkajarurat.com
   ```
8. Run application:
   ```bash
   java -jar -Dspring.profiles.active=production jobportal-backend-1.0.0.jar
   ```

#### Option 2: External Cloud Service (Free/Paid)

**Railway (Recommended - Free tier available)**
1. Sign up at https://railway.app
2. Create new project
3. Connect GitHub repository OR upload JAR
4. Set environment variables:
   - `SPRING_DATASOURCE_URL=jdbc:mysql://...`
   - `SPRING_DATASOURCE_USERNAME=...`
   - `SPRING_DATASOURCE_PASSWORD=...`
   - `JWT_SECRET=your-secret-key`
   - `MAIL_USERNAME=your-email@gmail.com`
   - `MAIL_PASSWORD=your-app-password`
5. Deploy and get URL
6. Update frontend API URL if needed

**Render (Alternative)**
1. Sign up at https://render.com
2. Create new Web Service
3. Upload JAR or connect Git
4. Set environment variables
5. Deploy

#### Option 3: Update Frontend API URL

If backend is deployed elsewhere, update the API URL:

1. Edit `frontend/src/config/constants.ts`:
   ```typescript
   export const API_BASE_URL = 'https://your-backend-url.com/api';
   ```
2. Rebuild frontend:
   ```bash
   cd frontend
   npm run build
   ```
3. Re-upload `frontend/dist/` files

### Step 3: Configure Database

**If using Hostinger shared hosting MySQL:**
1. Go to hPanel → **Databases** → **MySQL Databases**
2. Create new database: `jobportal`
3. Create database user with password
4. Grant all privileges
5. Note the connection details:
   - Host: Usually `localhost` or provided hostname
   - Port: `3306`
   - Database: `jobportal`
   - Username: `your_db_user`
   - Password: `your_db_password`

### Step 4: Update Backend Configuration

Edit `src/main/resources/application-production.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://YOUR_DB_HOST:3306/jobportal
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

# CORS - Allow your frontend domain
spring.web.cors.allowed-origins=https://jobportal.apkajarurat.com

# JWT Secret (use a strong random string)
jwt.secret=your-very-secure-jwt-secret-key-here

# Email (Gmail SMTP)
spring.mail.username=your-email@gmail.com
spring.mail.password=your-gmail-app-password
```

### Step 5: Test Deployment

1. **Frontend**: Visit `https://jobportal.apkajarurat.com`
   - Should load the React app
   - Check browser console for errors

2. **Backend**: Test API endpoint
   - `https://your-backend-url.com/api/jobs`
   - Should return JSON (may be empty array `[]`)

3. **Integration**:
   - Register a new user
   - Check email for verification
   - Login
   - Create a job (as employer)
   - Apply for job (as user)

## 📁 File Structure After Deployment

```
Hostinger (public_html/jobportal/)
├── index.html
├── assets/
│   ├── index-*.css
│   └── index-*.js
└── [other static files]

Backend Server
└── jobportal-backend-1.0.0.jar
└── application.properties
```

## 🔧 Troubleshooting

### Frontend not loading?
- ✅ Check file permissions (644 for files, 755 for directories)
- ✅ Verify `index.html` is in correct location
- ✅ Check browser console for errors
- ✅ Ensure SSL certificate is active

### API calls failing?
- ✅ Verify backend is running
- ✅ Check CORS configuration
- ✅ Verify API URL in frontend matches backend
- ✅ Check browser network tab for errors

### Database connection errors?
- ✅ Verify MySQL is running
- ✅ Check database credentials
- ✅ Ensure database exists
- ✅ Check firewall rules (if VPS)

### Email not sending?
- ✅ Verify Gmail App Password is correct
- ✅ Check SMTP settings
- ✅ Ensure 2-Step Verification is enabled on Gmail

## 📞 Support Resources

- **Hostinger Support**: https://www.hostinger.com/contact
- **hPanel**: https://hpanel.hostinger.com
- **Hostinger Docs**: https://support.hostinger.com

## ✅ Deployment Checklist

- [x] Frontend built successfully
- [x] Backend JAR built successfully
- [ ] Frontend files uploaded to Hostinger
- [ ] Backend deployed (VPS or external service)
- [ ] Database created and configured
- [ ] Environment variables set
- [ ] CORS configured
- [ ] SSL certificates active
- [ ] Frontend accessible
- [ ] Backend API accessible
- [ ] Full user flow tested

---

**🎉 Your deployment package is ready!**

All files are built and ready to deploy. Follow the steps above to complete the deployment.

