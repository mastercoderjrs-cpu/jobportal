# Job Portal Frontend

A modern, responsive React + TypeScript frontend for the Job Portal application.

## 🚀 Getting Started

### Prerequisites
- Node.js 18+ and npm/yarn

### Installation

1. Install dependencies:
```bash
npm install
```

2. Create `.env` file:
```bash
cp .env.example .env
```

3. Start development server:
```bash
npm run dev
```

The app will be available at `http://localhost:5173`

## 🛠️ Build

```bash
npm run build
```

## 🧪 Testing

1. Make sure the backend is running on `http://localhost:8080`
2. Open `http://localhost:5173` in your browser
3. Register a new user
4. Check email for verification link
5. Login and explore the dashboard

## 📁 Project Structure

```
src/
├── components/     # Reusable UI components
├── context/        # React Context (Auth)
├── pages/          # Page components
├── services/       # API service functions
├── types/          # TypeScript types
├── config/         # Configuration files
└── lib/            # Utility functions
```

## 🎨 Features

- ✅ Modern, responsive UI with Tailwind CSS
- ✅ Dark mode support
- ✅ JWT authentication
- ✅ Protected routes
- ✅ Job listings with filters
- ✅ User and Employer dashboards
- ✅ Admin dashboard with analytics
- ✅ Smooth animations with Framer Motion
- ✅ Toast notifications

