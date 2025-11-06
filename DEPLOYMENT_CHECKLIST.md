# ✅ Deployment Checklist

Use this checklist to track your deployment progress.

## 📦 Pre-Deployment (COMPLETED ✅)

- [x] Frontend dependencies installed
- [x] Frontend built successfully (`frontend/dist/`)
- [x] Backend JAR built successfully (`target/jobportal-backend-1.0.0.jar`)
- [x] TypeScript errors fixed
- [x] Production API URL configured
- [x] Deployment documentation created

## 🚀 Frontend Deployment

### Upload Files
- [ ] Logged into Hostinger hPanel
- [ ] Opened File Manager
- [ ] Navigated to `domains/apkajarurat.com/public_html/`
- [ ] Created `jobportal` folder (if needed)
- [ ] Uploaded `index.html` from `frontend/dist/`
- [ ] Uploaded entire `assets/` folder from `frontend/dist/`
- [ ] Verified all files uploaded correctly

### Testing
- [ ] Visited `https://jobportal.apkajarurat.com`
- [ ] Frontend loads without errors
- [ ] No console errors in browser
- [ ] SSL certificate is active (HTTPS works)

## 🔧 Backend Deployment

### Choose Deployment Method:
- [ ] **Option A**: Hostinger VPS
- [ ] **Option B**: Railway/Render (Cloud Service)
- [ ] **Option C**: Other service

### If Using VPS:
- [ ] VPS purchased/activated
- [ ] SSH access configured
- [ ] Java 17 installed
- [ ] MySQL installed and configured
- [ ] Database `jobportal` created
- [ ] Database user created with permissions
- [ ] JAR file uploaded to VPS
- [ ] `application.properties` configured
- [ ] Application running as service
- [ ] Backend accessible via URL/IP

### If Using Cloud Service:
- [ ] Account created (Railway/Render/etc.)
- [ ] Project created
- [ ] JAR uploaded or Git connected
- [ ] Environment variables set:
  - [ ] Database URL
  - [ ] Database username
  - [ ] Database password
  - [ ] JWT secret
  - [ ] Email credentials
- [ ] Application deployed
- [ ] Backend URL obtained

## 🗄️ Database Setup

- [ ] MySQL database created
- [ ] Database user created
- [ ] User granted all privileges
- [ ] Connection details noted:
  - [ ] Host
  - [ ] Port (usually 3306)
  - [ ] Database name
  - [ ] Username
  - [ ] Password
- [ ] Database accessible from backend location

## ⚙️ Configuration

### Backend Configuration
- [ ] `application.properties` updated with:
  - [ ] Database connection string
  - [ ] Database credentials
  - [ ] CORS allowed origins (frontend domain)
  - [ ] JWT secret (strong random string)
  - [ ] Email SMTP settings
- [ ] Production profile active

### Frontend Configuration (if needed)
- [ ] API URL updated if backend is on different domain
- [ ] Frontend rebuilt with new API URL
- [ ] New build uploaded

## 🧪 Testing

### Backend API Tests
- [ ] Backend URL accessible
- [ ] `/api/jobs` endpoint returns JSON
- [ ] CORS headers present in response
- [ ] No connection errors

### Frontend Tests
- [ ] Homepage loads
- [ ] Navigation works
- [ ] API calls succeed (check Network tab)
- [ ] No CORS errors in console

### Integration Tests
- [ ] User registration works
- [ ] Email verification received
- [ ] Email verification link works
- [ ] User login successful
- [ ] JWT token stored in localStorage
- [ ] Protected routes accessible after login
- [ ] Job creation works (as employer)
- [ ] Job listing displays
- [ ] Job application works (as user)
- [ ] Application status update works (as employer)

## 🔒 Security

- [ ] SSL certificate active (HTTPS)
- [ ] HTTP redirects to HTTPS
- [ ] JWT secret is strong and secure
- [ ] Database password is strong
- [ ] CORS configured correctly
- [ ] No sensitive data in frontend code
- [ ] Environment variables used for secrets

## 📊 Monitoring

- [ ] Application logs accessible
- [ ] Error monitoring set up (optional)
- [ ] Database backups configured (optional)
- [ ] Uptime monitoring set up (optional)

## 📝 Documentation

- [ ] Deployment notes documented
- [ ] Backend URL saved
- [ ] Database credentials saved securely
- [ ] Admin credentials created (if needed)

## 🎉 Final Verification

- [ ] Full user journey tested:
  1. [ ] Register → Verify Email → Login
  2. [ ] Create Job (Employer)
  3. [ ] Browse Jobs (User)
  4. [ ] Apply for Job (User)
  5. [ ] View Applications (Employer)
  6. [ ] Update Application Status (Employer)
- [ ] All features working as expected
- [ ] No critical errors
- [ ] Performance acceptable

---

## 🆘 Issues Encountered

Document any issues and their solutions here:

1. **Issue**: _______________________
   **Solution**: _______________________

2. **Issue**: _______________________
   **Solution**: _______________________

---

**Status**: ⬜ Not Started | 🟡 In Progress | ✅ Completed

**Last Updated**: _______________________

