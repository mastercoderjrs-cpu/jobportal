# Job Portal Deployment to Hostinger

## 🎯 Target Domain
**jobportal.apkajarurat.com**

## 📋 Overview

This guide explains how to deploy the Job Portal application to Hostinger hosting.

### Architecture
- **Frontend**: React static files → Deployed to `jobportal.apkajarurat.com`
- **Backend**: Spring Boot Java application → Requires VPS or external service

## ⚠️ Important Limitation

**Hostinger shared hosting does NOT support Java Spring Boot applications.**

You have three options for the backend:

### Option 1: Hostinger VPS (Recommended)
- Purchase/use a Hostinger VPS instance
- Full control over Java runtime environment
- Can run Spring Boot directly

### Option 2: External Cloud Service
- Deploy backend to Railway, Render, or Heroku
- Free tiers available
- Easy deployment via Git

### Option 3: Node.js Proxy (Advanced)
- Create a Node.js proxy on Hostinger
- Proxy requests to external backend
- More complex setup

## 🚀 Deployment Steps

### Step 1: Build and Prepare

Run the deployment script:
```bash
chmod +x deploy-hostinger.sh
./deploy-hostinger.sh
```

This will:
- ✅ Build React frontend with production API URL
- ✅ Build Spring Boot JAR file
- ✅ Prepare files for upload

### Step 2: Deploy Frontend

#### Via FTP/SFTP:
1. Connect to your Hostinger account via FTP/SFTP
2. Navigate to: `/home/u529002218/domains/apkajarurat.com/public_html/`
3. Create directory: `jobportal/` (if it doesn't exist)
4. Upload ALL contents from `frontend/dist/` to `jobportal/`
5. Ensure `index.html` is in the root of `jobportal/`

#### Via File Manager:
1. Login to Hostinger hPanel
2. Go to File Manager
3. Navigate to `public_html/jobportal/`
4. Upload all files from `frontend/dist/`

### Step 3: Configure Backend API URL

Before building, update the backend API URL in `deploy-hostinger.sh`:
```bash
BACKEND_API_URL="https://your-backend-url.com/api"
```

Or set environment variable:
```bash
export VITE_API_BASE_URL="https://your-backend-url.com/api"
npm run build
```

### Step 4: Deploy Backend

#### If using Hostinger VPS:

1. **Connect to VPS via SSH**
2. **Install Java 17:**
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk
   ```

3. **Install MySQL:**
   ```bash
   sudo apt install mysql-server
   ```

4. **Create Database:**
   ```sql
   CREATE DATABASE jobportal;
   CREATE USER 'jobportal_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON jobportal.* TO 'jobportal_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

5. **Upload JAR file:**
   ```bash
   # Via SCP
   scp target/jobportal-backend-1.0.0.jar user@your-vps-ip:/home/user/apps/
   ```

6. **Create application.properties:**
   ```bash
   cd /home/user/apps/
   mkdir jobportal-backend
   cd jobportal-backend
   # Create application.properties with production settings
   ```

7. **Run Application:**
   ```bash
   java -jar -Dspring.profiles.active=production jobportal-backend-1.0.0.jar
   ```

8. **Setup as Service (systemd):**
   ```bash
   sudo nano /etc/systemd/system/jobportal.service
   ```
   
   Add:
   ```ini
   [Unit]
   Description=Job Portal Backend
   After=network.target

   [Service]
   Type=simple
   User=your-user
   WorkingDirectory=/home/user/apps/jobportal-backend
   ExecStart=/usr/bin/java -jar -Dspring.profiles.active=production /home/user/apps/jobportal-backend/jobportal-backend-1.0.0.jar
   Restart=always

   [Install]
   WantedBy=multi-user.target
   ```

   Enable and start:
   ```bash
   sudo systemctl enable jobportal
   sudo systemctl start jobportal
   ```

#### If using External Service (Railway/Render):

1. **Create account** on Railway or Render
2. **Connect GitHub repository**
3. **Set environment variables:**
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`
   - `JWT_SECRET`
   - `MAIL_USERNAME`
   - `MAIL_PASSWORD`
4. **Deploy** - Service will auto-build and deploy
5. **Get backend URL** and update frontend API URL

### Step 5: Configure DNS (if needed)

If backend is on different subdomain:
1. Go to Hostinger DNS settings
2. Add A record: `api.apkajarurat.com` → Backend IP
3. Update `BACKEND_API_URL` in deployment script

### Step 6: SSL Certificate

Hostinger automatically provides SSL for your domain. Ensure:
- ✅ Frontend is accessible via HTTPS
- ✅ Backend API is accessible via HTTPS
- ✅ CORS is configured for your frontend domain

## 🔧 Configuration Files

### Frontend Environment
Create `.env.production` in `frontend/`:
```env
VITE_API_BASE_URL=https://your-backend-url.com/api
```

### Backend Production Properties
Update `src/main/resources/application-production.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
spring.datasource.username=your_db_user
spring.datasource.password=your_db_password

spring.web.cors.allowed-origins=https://jobportal.apkajarurat.com
```

## 📝 Current Website Details

- **Domain**: jobportal.apkajarurat.com
- **Type**: Subdomain
- **Username**: u529002218
- **Root Directory**: `/home/u529002218/domains/apkajarurat.com/public_html`
- **Status**: Active ✅

## 🧪 Testing

After deployment:

1. **Test Frontend:**
   - Visit: `https://jobportal.apkajarurat.com`
   - Should load React app

2. **Test Backend:**
   - Visit: `https://your-backend-url.com/api/jobs`
   - Should return JSON (may be empty array)

3. **Test Integration:**
   - Register a new user
   - Check email verification
   - Login and test features

## 🐛 Troubleshooting

### Frontend not loading?
- Check file permissions (should be 644 for files, 755 for directories)
- Verify `index.html` is in correct location
- Check browser console for errors

### API calls failing?
- Verify `VITE_API_BASE_URL` is correct
- Check CORS configuration in backend
- Verify backend is running and accessible

### Database connection errors?
- Verify MySQL is running
- Check database credentials
- Ensure database exists

## 📞 Support

For Hostinger-specific issues:
- Hostinger Support: https://www.hostinger.com/contact
- hPanel: https://hpanel.hostinger.com

## ✅ Deployment Checklist

- [ ] Built frontend with correct API URL
- [ ] Uploaded frontend files to Hostinger
- [ ] Backend deployed (VPS or external service)
- [ ] Database created and configured
- [ ] Environment variables set
- [ ] SSL certificates active
- [ ] CORS configured correctly
- [ ] Tested frontend access
- [ ] Tested backend API
- [ ] Tested full user flow

---

**Ready to deploy?** Run `./deploy-hostinger.sh` to get started!

