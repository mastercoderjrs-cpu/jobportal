# Job Portal Backend

A complete Spring Boot backend application for a Job Portal System with MySQL database integration and Gmail SMTP email functionality.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Web**
- **Spring Data JPA**
- **Spring Security** (JWT Authentication)
- **MySQL Driver**
- **Spring Boot Starter Mail** (Gmail SMTP)
- **Lombok**
- **Validation API**
- **JWT (JJWT 0.12.3)**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Gmail account with App Password enabled

## 🔧 Setup Instructions

### 1. Database Setup

Create MySQL database:
```sql
CREATE DATABASE jobportal;
```

The application will automatically create tables using JPA `ddl-auto=update`.

### 2. Configuration

Update `src/main/resources/application.properties` if needed:
- Database credentials (currently: root/Jyoti@2003)
- Gmail SMTP credentials (currently configured)

### 3. Gmail App Password Setup

1. Go to your Google Account settings
2. Enable 2-Step Verification
3. Generate an App Password for "Mail"
4. Use the generated password in `application.properties`

## 🏃 Running the Application

### Using Maven:
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Authentication APIs

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register new user/employer | No |
| POST | `/api/auth/login` | Login and get JWT token | No |
| GET | `/api/auth/verify?token=...` | Verify email address | No |
| GET | `/api/auth/profile` | Get user profile | Yes |

### Job APIs

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/jobs` | Create new job | Yes (Employer) |
| GET | `/api/jobs` | Get all jobs (with optional filters: ?category=X&location=Y) | No |
| GET | `/api/jobs/{id}` | Get job by ID | No |
| PUT | `/api/jobs/{id}` | Update job | Yes (Employer) |
| DELETE | `/api/jobs/{id}` | Delete job | Yes (Employer) |
| GET | `/api/jobs/employer/my-jobs` | Get employer's posted jobs | Yes (Employer) |

### Application APIs

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/apply` | Apply for a job | Yes (User) |
| GET | `/api/apply/user/{id}` | Get user's applications | No |
| GET | `/api/apply/my-applications` | Get current user's applications | Yes (User) |
| GET | `/api/apply/job/{id}` | Get applicants for a job | Yes (Employer) |
| PUT | `/api/apply/{id}/status` | Update application status (ACCEPTED/REJECTED) | Yes (Employer) |

## 🔐 Authentication

The API uses JWT (JSON Web Token) for authentication.

### Login Flow:
1. POST to `/api/auth/login` with email and password
2. Receive JWT token in response
3. Include token in subsequent requests: `Authorization: Bearer <token>`

### Example Request:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password123"}'
```

### Example Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "id": 1,
    "email": "user@example.com",
    "name": "John Doe",
    "role": "USER"
  }
}
```

## 📝 Sample API Requests

### 1. Register User
```bash
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "USER",
  "skills": "Java, Spring Boot, MySQL"
}
```

### 2. Register Employer
```bash
POST /api/auth/register
Content-Type: application/json

{
  "name": "Tech Corp",
  "email": "employer@techcorp.com",
  "password": "password123",
  "role": "EMPLOYER"
}
```

### 3. Create Job (with JWT)
```bash
POST /api/jobs
Authorization: Bearer <your-jwt-token>
Content-Type: application/json

{
  "title": "Senior Java Developer",
  "description": "We are looking for an experienced Java developer...",
  "location": "New York",
  "salary": 120000,
  "category": "Software Development"
}
```

### 4. Apply for Job (with JWT)
```bash
POST /api/apply
Authorization: Bearer <your-jwt-token>
Content-Type: application/json

{
  "jobId": 1
}
```

### 5. Update Application Status (with JWT)
```bash
PUT /api/apply/1/status
Authorization: Bearer <your-employer-jwt-token>
Content-Type: application/json

{
  "status": "ACCEPTED"
}
```

## 📊 Database Schema

### Users Table
- `id` (PK)
- `name`
- `email` (unique)
- `password` (encrypted)
- `role` (USER/EMPLOYER/ADMIN)
- `verified` (boolean)
- `skills`
- `resume_path`
- `verification_token`
- `created_at`

### Jobs Table
- `id` (PK)
- `title`
- `description`
- `location`
- `salary`
- `category`
- `employer_id` (FK → users.id)
- `status` (ACTIVE/CLOSED)
- `created_at`

### Applications Table
- `id` (PK)
- `user_id` (FK → users.id)
- `job_id` (FK → jobs.id)
- `status` (PENDING/ACCEPTED/REJECTED)
- `applied_date`

## ✉️ Email Features

The application sends emails for:
1. **Email Verification** - When user registers, a verification link is sent
2. **Application Status Updates** - When employer accepts/rejects an application

## 🧪 Testing with Postman

### Testing Flow:
1. **Register** → POST `/api/auth/register`
2. **Check Email** → Click verification link
3. **Login** → POST `/api/auth/login` → Save JWT token
4. **Use Token** → Add to Authorization header: `Bearer <token>`
5. **Create Job** → POST `/api/jobs` (as Employer)
6. **Apply** → POST `/api/apply` (as User)
7. **View Applications** → GET `/api/apply/job/{id}` (as Employer)
8. **Update Status** → PUT `/api/apply/{id}/status` (as Employer)

## 🔒 Security Features

- JWT-based authentication
- Password encryption using BCrypt
- Email verification required before login
- Role-based access control (USER/EMPLOYER)
- CORS enabled for frontend integration

## 📦 Project Structure

```
src/
├── main/
│   ├── java/com/jobportal/
│   │   ├── config/          # Security configuration
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Exception handlers
│   │   ├── repository/      # JPA repositories
│   │   ├── security/        # Security filters
│   │   ├── service/         # Business logic
│   │   └── util/            # Utilities (JWT)
│   └── resources/
│       └── application.properties
└── test/
```

## 🛠️ Troubleshooting

### Email Not Sending?
- Verify Gmail App Password is correct
- Ensure 2-Step Verification is enabled
- Check Gmail account security settings

### Database Connection Error?
- Ensure MySQL is running
- Verify database credentials
- Check if database `jobportal` exists

### JWT Token Invalid?
- Ensure token is included: `Bearer <token>`
- Check if token has expired (24 hours default)
- Verify user email is verified

## 📄 License

This project is open source and available for educational purposes.

## 👤 Author

Job Portal Backend Team

---

**Happy Coding! 🚀**

