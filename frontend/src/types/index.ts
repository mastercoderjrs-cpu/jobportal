export interface User {
  id: number;
  name: string;
  email: string;
  role: 'USER' | 'EMPLOYER' | 'ADMIN';
  verified: boolean;
  skills?: string;
  resumePath?: string;
}

export interface Job {
  id: number;
  title: string;
  description: string;
  location: string;
  salary: number;
  category: string;
  status: 'ACTIVE' | 'CLOSED';
  employerId: number;
  employerName: string;
  createdAt: string;
}

export interface Application {
  id: number;
  userId: number;
  userName: string;
  userEmail: string;
  jobId: number;
  jobTitle: string;
  status: 'PENDING' | 'ACCEPTED' | 'REJECTED';
  appliedDate: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  name: string;
  email: string;
  password: string;
  role?: string;
  skills?: string;
}

export interface ApiResponse<T = any> {
  success: boolean;
  message: string;
  data?: T;
}

export interface JwtResponse {
  token: string;
  type: string;
  id: number;
  email: string;
  name: string;
  role: string;
}

