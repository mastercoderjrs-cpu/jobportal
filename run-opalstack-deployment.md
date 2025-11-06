# Opalstack MCP Deployment - Execution Plan

## Current Issue
⚠️ **No WEB server available in your Opalstack account.**

## What the MCP Tools Will Do Once WEB Server is Available

The following MCP tool sequence will be executed:

### 1. Server Verification
```python
# Check for WEB servers
servers = mcp_opalstac_server(action="list")
if not servers["web_servers"]:
    # ERROR: Need WEB server
    return
web_server_id = servers["web_servers"][0]["id"]
```

### 2. Create OSUser
```python
osuser = mcp_opalstac_osuser(
    action="create",
    payload={"server": web_server_id, "name": "jobportal"}
)
osuser_id = osuser["id"]
```

### 3. Create Database
```python
database = mcp_opalstac_mariadb(
    action="create",
    payload={"name": "jobportal", "server": web_server_id}
)
db_id = database["id"]
```

### 4. Create Database User
```python
db_user = mcp_opalstac_mariauser(
    action="create",
    payload={"name": "jobportal_user", "server": web_server_id}
)
db_user_id = db_user["id"]
db_password = db_user["default_password"]  # Save this!
```

### 5. Grant Permissions
```python
mcp_opalstac_mariadb(
    action="update",
    payload={
        "id": db_id,
        "dbusers_readwrite": [db_user_id]
    }
)
```

### 6. Get IP Address
```python
ips = mcp_opalstac_ip(action="list")
ip4_id = ips["ip4"][0]["id"]
```

### 7. Use Existing Domain
```python
# Your existing domain
domain_id = "3c5e31af-47e7-4d75-a53e-7936a0105dc2"
```

### 8. Create Backend App (CUS)
```python
backend_app = mcp_opalstac_application(
    action="create",
    payload={
        "name": "jobportal-backend",
        "osuser": osuser_id,
        "type": "CUS",
        "installer_url": None  # Manual deployment
    }
)
backend_app_id = backend_app["id"]
```

### 9. Create Frontend App (STA)
```python
frontend_app = mcp_opalstac_application(
    action="create",
    payload={
        "name": "jobportal-frontend",
        "osuser": osuser_id,
        "type": "STA"
    }
)
frontend_app_id = frontend_app["id"]
```

### 10. Create Site with Routing
```python
site = mcp_opalstac_site(
    action="create",
    payload={
        "name": "jobportal-site",
        "ip4": ip4_id,
        "domains": [domain_id],
        "routes": [
            {"app": backend_app_id, "uri": "/api"},
            {"app": frontend_app_id, "uri": "/"}
        ],
        "generate_le": True,  # SSL certificate
        "redirect": True  # HTTP → HTTPS
    }
)
```

### 11. Set Environment Variables
```python
mcp_opalstac_osvar(
    action="create",
    payload={
        "osuser": osuser_id,
        "name": "JWT_SECRET",
        "value": "your-secure-jwt-secret"
    }
)

mcp_opalstac_osvar(
    action="create",
    payload={
        "osuser": osuser_id,
        "name": "DB_HOST",
        "value": database["external_host"]
    }
)
```

## Next Steps After MCP Deployment

1. **Build Backend**: Run `./deploy-backend.sh` to create JAR file
2. **Build Frontend**: Run `./deploy-frontend.sh` to create static build
3. **Upload Files**: 
   - Upload JAR to `~/apps/jobportal-backend/`
   - Upload frontend `dist/` to `~/apps/jobportal-frontend/`
4. **Configure**: Update `application.properties` with database credentials
5. **Start**: Run `start-backend.sh` in the backend app directory

## To Execute Now

Say "proceed with deployment" once you have a WEB server, or I can help you provision one first.


