import api from '../config/axios';
import { Job, Application, ApiResponse } from '../types';

export const jobService = {
  getAll: async (category?: string, location?: string): Promise<Job[]> => {
    const params = new URLSearchParams();
    if (category) params.append('category', category);
    if (location) params.append('location', location);
    
    const response = await api.get<ApiResponse<Job[]>>(`/jobs?${params.toString()}`);
    return response.data.data || [];
  },
  
  getById: async (id: number): Promise<Job> => {
    const response = await api.get<ApiResponse<Job>>(`/jobs/${id}`);
    return response.data.data!;
  },
  
  create: async (job: Partial<Job>): Promise<Job> => {
    const response = await api.post<ApiResponse<Job>>('/jobs', job);
    return response.data.data!;
  },
  
  update: async (id: number, job: Partial<Job>): Promise<Job> => {
    const response = await api.put<ApiResponse<Job>>(`/jobs/${id}`, job);
    return response.data.data!;
  },
  
  delete: async (id: number): Promise<void> => {
    await api.delete(`/jobs/${id}`);
  },
  
  getByEmployer: async (): Promise<Job[]> => {
    const response = await api.get<ApiResponse<Job[]>>('/jobs/employer/my-jobs');
    return response.data.data || [];
  },
};

export const applicationService = {
  apply: async (jobId: number): Promise<Application> => {
    const response = await api.post<ApiResponse<Application>>('/apply', { jobId });
    return response.data.data!;
  },
  
  getMyApplications: async (): Promise<Application[]> => {
    const response = await api.get<ApiResponse<Application[]>>('/apply/my-applications');
    return response.data.data || [];
  },
  
  getByJob: async (jobId: number): Promise<Application[]> => {
    const response = await api.get<ApiResponse<Application[]>>(`/apply/job/${jobId}`);
    return response.data.data || [];
  },
  
  updateStatus: async (applicationId: number, status: string): Promise<Application> => {
    const response = await api.put<ApiResponse<Application>>(`/apply/${applicationId}/status`, { status });
    return response.data.data!;
  },
};

