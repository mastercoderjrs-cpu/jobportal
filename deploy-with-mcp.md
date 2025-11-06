# Automated Deployment Using Opalstack MCP

This document shows the exact MCP tool calls needed to deploy your Job Portal.

## Current Status

⚠️ **No WEB server found in your account.** You need to provision a WEB server first.

## Required Steps (Once WEB Server is Available)

### Step 1: Get WEB Server ID
```bash
# List servers to find WEB server UUID
# Example: web_servers[0].id
```

### Step 2: Create OSUser
```python
mcp_opalstac_osuser(
    action="create",
    payload={
        "server": "WEB_SERVER_UUID",  # From step 1
        "name": "jobportal"
    }
)
```

### Step 3: Create MariaDB Database
```python
mcp_opalstac_mariadb(
    action="create",
    payload={
        "name": "jobportal",
        "server": "WEB_SERVER_UUID"
    }
)
```

### Step 4: Create MariaDB User
```python
mcp_opalstac_mariauser(
    action="create",
    payload={
        "name": "jobportal_user",
        "server": "WEB_SERVER_UUID"
    }
)
```

### Step 5: Grant Database Permissions
```python
# Get database and user UUIDs from previous steps
mcp_opalstac_mariadb(
    action="update",
    payload={
        "id": "DATABASE_UUID",
        "dbusers_readwrite": ["USER_UUID"]
    }
)
```

### Step 6: Create Backend Application (CUS)
```python
mcp_opalstac_application(
    action="create",
    payload={
        "name": "jobportal-backend",
        "osuser": "OSUSER_UUID",
        "type": "CUS",
        "installer_url": None,
        "port": 8080
    }
)
```

### Step 7: Create Frontend Application (STA)
```python
mcp_opalstac_application(
    action="create",
    payload={
        "name": "jobportal-frontend",
        "osuser": "OSUSER_UUID",
        "type": "STA"
    }
)
```

### Step 8: Get IP Address
```python
# Get available IP addresses
# Use ip4[0].id for IPv4
```

### Step 9: Create/Use Domain
```python
# Use existing domain or create new one
mcp_opalstac_domain(
    action="create",
    payload={
        "name": "yourdomain.com"  # or use existing
    }
)
```

### Step 10: Create Site
```python
mcp_opalstac_site(
    action="create",
    payload={
        "name": "jobportal-site",
        "ip4": "IP_UUID",
        "domains": ["DOMAIN_UUID"],
        "routes": [
            {"app": "BACKEND_APP_UUID", "uri": "/api"},
            {"app": "FRONTEND_APP_UUID", "uri": "/"}
        ],
        "generate_le": True,  # Enable Let's Encrypt SSL
        "redirect": True  # Redirect HTTP to HTTPS
    }
)
```

### Step 11: Set Environment Variables
```python
mcp_opalstac_osvar(
    action="create",
    payload={
        "osuser": "OSUSER_UUID",
        "name": "JWT_SECRET",
        "value": "your-secret-key"
    }
)

mcp_opalstac_osvar(
    action="create",
    payload={
        "osuser": "OSUSER_UUID",
        "name": "DB_HOST",
        "value": "external_host_from_mariadb"
    }
)
```


