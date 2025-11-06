# Job Portal Deployment Guide for Opalstack

This guide will help you deploy your Job Portal application on Opalstack.

## Prerequisites

1. **WEB Server Required**: You need at least one WEB server in your Opalstack account. If you don't have one, you'll need to provision it through the Opalstack control panel.

2. **Domain**: You have a default domain `google-111016918850911708311.opalstacked.com` or you can use your own domain.

## Deployment Architecture

- **Backend**: Spring Boot application (Java 17) running on port 8080
- **Frontend**: React/TypeScript static build served via Nginx
- **Database**: MariaDB (MySQL-compatible)

## Step-by-Step Deployment

### Step 1: Provision WEB Server (if not already done)

1. Log into your Opalstack control panel
2. Navigate to Servers → Add Server
3. Select a WEB server type
4. Wait for the server to be provisioned

### Step 2: Create OSUser

An OSUser is required to host your applications.

```bash
# This will be done via Opalstack MCP tools
# OSUser will be created on your WEB server
```

### Step 3: Create MariaDB Database

Since your backend uses MySQL, we'll use MariaDB (which is MySQL-compatible):

```bash
# Create MariaDB database and user
# Database name: jobportal
# User: jobportal_user
```

### Step 4: Deploy Backend (Spring Boot)

The backend will be deployed as a **CUS (Custom Port)** application:
- Application type: `CUS` (Nginx Proxy Port)
- Port: 8080
- Build tool: Maven
- Java version: 17

### Step 5: Deploy Frontend (React)

The frontend will be deployed as a **STA (Static Only)** application:
- Application type: `STA`
- Build command: `npm run build`
- Serve the `dist` folder

### Step 6: Configure Domain and Site

- Create/use domain for your application
- Create a Site that routes:
  - `/api/*` → Backend application (CUS)
  - `/*` → Frontend application (STA)

### Step 7: Set Up SSL Certificate

Enable Let's Encrypt SSL certificate for HTTPS.

## Configuration Files

### Backend Configuration

The `application.properties` needs to be updated with:
- Database connection details (MariaDB)
- Email configuration (can keep Gmail SMTP)
- JWT secret (keep secure)

### Frontend Configuration

The frontend needs environment variables:
- `VITE_API_BASE_URL` - Should point to your backend API

## Environment Variables

You'll need to set OSVars for:
- Database credentials
- JWT secret
- Email credentials (optional, can use application.properties)

## Deployment Scripts

See `deploy-backend.sh` and `deploy-frontend.sh` for deployment automation.

## Post-Deployment

1. Test backend API endpoints
2. Test frontend UI
3. Verify email functionality
4. Set up monitoring (optional)

---

**Note**: This deployment requires a WEB server. If you don't have one, please provision it first through the Opalstack control panel.


