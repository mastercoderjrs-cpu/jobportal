export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api';

export const ROUTES = {
  HOME: '/',
  LOGIN: '/login',
  REGISTER: '/register',
  VERIFY: '/verify',
  JOBS: '/jobs',
  JOB_DETAIL: '/jobs/:id',
  USER_DASHBOARD: '/dashboard/user',
  EMPLOYER_DASHBOARD: '/dashboard/employer',
  ADMIN_DASHBOARD: '/dashboard/admin',
  PROFILE: '/profile',
};

export const USER_ROLES = {
  USER: 'USER',
  EMPLOYER: 'EMPLOYER',
  ADMIN: 'ADMIN',
} as const;

