import React, { useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import { Briefcase, Plus, Trash2, Users } from 'lucide-react';
import { jobService, applicationService } from '../../services/api';
import { Job, Application } from '../../types';
import { Card, CardContent, CardHeader, CardTitle } from '../../components/ui/Card';
import { Button } from '../../components/ui/Button';
import { Input } from '../../components/ui/Input';
import { useToast } from '../../components/ui/Toast';

export const EmployerDashboard: React.FC = () => {
  const [jobs, setJobs] = useState<Job[]>([]);
  const [loading, setLoading] = useState(true);
  const [showJobForm, setShowJobForm] = useState(false);
  // const [selectedJob, setSelectedJob] = useState<Job | null>(null);
  const [applications, setApplications] = useState<Record<number, Application[]>>({});
  const [showApplications, setShowApplications] = useState<number | null>(null);
  const [jobForm, setJobForm] = useState({
    title: '',
    description: '',
    location: '',
    salary: '',
    category: '',
  });
  const { showToast } = useToast();

  useEffect(() => {
    loadJobs();
  }, []);

  const loadJobs = async () => {
    try {
      const data = await jobService.getByEmployer();
      setJobs(data);
    } catch (error) {
      console.error('Failed to load jobs:', error);
      showToast('Failed to load jobs', 'error');
    } finally {
      setLoading(false);
    }
  };

  const handleCreateJob = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await jobService.create({
        ...jobForm,
        salary: jobForm.salary ? Number(jobForm.salary) : undefined,
      });
      showToast('Job posted successfully!', 'success');
      setShowJobForm(false);
      setJobForm({ title: '', description: '', location: '', salary: '', category: '' });
      loadJobs();
    } catch (error: any) {
      showToast(error.response?.data?.message || 'Failed to create job', 'error');
    }
  };

  const handleDeleteJob = async (id: number) => {
    if (!window.confirm('Are you sure you want to delete this job?')) return;
    
    try {
      await jobService.delete(id);
      showToast('Job deleted successfully', 'success');
      loadJobs();
    } catch (error: any) {
      showToast('Failed to delete job', 'error');
    }
  };

  const handleViewApplications = async (jobId: number) => {
    if (applications[jobId]) {
      setShowApplications(showApplications === jobId ? null : jobId);
      return;
    }

    try {
      const data = await applicationService.getByJob(jobId);
      setApplications({ ...applications, [jobId]: data });
      setShowApplications(jobId);
    } catch (error) {
      showToast('Failed to load applications', 'error');
    }
  };

  const handleUpdateStatus = async (applicationId: number, status: string) => {
    try {
      await applicationService.updateStatus(applicationId, status);
      showToast('Application status updated', 'success');
      // Reload applications for the current job
      if (showApplications) {
        const data = await applicationService.getByJob(showApplications);
        setApplications({ ...applications, [showApplications]: data });
      }
    } catch (error: any) {
      showToast(error.response?.data?.message || 'Failed to update status', 'error');
    }
  };

  return (
    <div className="min-h-screen bg-gray-50 dark:bg-gray-900 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex items-center justify-between mb-8">
          <div>
            <h1 className="text-3xl font-bold text-gray-900 dark:text-gray-100 mb-2">
              Employer Dashboard
            </h1>
            <p className="text-gray-600 dark:text-gray-400">
              Manage your job postings and applications
            </p>
          </div>
          <Button
            variant="primary"
            onClick={() => setShowJobForm(!showJobForm)}
          >
            <Plus className="h-5 w-5 mr-2" />
            Post New Job
          </Button>
        </div>

        {/* Job Form */}
        {showJobForm && (
          <motion.div
            initial={{ opacity: 0, height: 0 }}
            animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }}
            className="mb-8"
          >
            <Card>
              <CardHeader>
                <CardTitle>Create New Job Posting</CardTitle>
              </CardHeader>
              <CardContent>
                <form onSubmit={handleCreateJob} className="space-y-4">
                  <Input
                    label="Job Title"
                    value={jobForm.title}
                    onChange={(e) => setJobForm({ ...jobForm, title: e.target.value })}
                    required
                  />
                  <div>
                    <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                      Description
                    </label>
                    <textarea
                      value={jobForm.description}
                      onChange={(e) => setJobForm({ ...jobForm, description: e.target.value })}
                      className="w-full px-4 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 text-gray-900 dark:text-gray-100 focus:outline-none focus:ring-2 focus:ring-indigo-500"
                      rows={4}
                      required
                    />
                  </div>
                  <div className="grid grid-cols-2 gap-4">
                    <Input
                      label="Location"
                      value={jobForm.location}
                      onChange={(e) => setJobForm({ ...jobForm, location: e.target.value })}
                    />
                    <Input
                      label="Salary"
                      type="number"
                      value={jobForm.salary}
                      onChange={(e) => setJobForm({ ...jobForm, salary: e.target.value })}
                    />
                  </div>
                  <Input
                    label="Category"
                    value={jobForm.category}
                    onChange={(e) => setJobForm({ ...jobForm, category: e.target.value })}
                  />
                  <div className="flex gap-2">
                    <Button type="submit" variant="primary">Create Job</Button>
                    <Button type="button" variant="secondary" onClick={() => setShowJobForm(false)}>
                      Cancel
                    </Button>
                  </div>
                </form>
              </CardContent>
            </Card>
          </motion.div>
        )}

        {/* Jobs List */}
        {loading ? (
          <div className="flex justify-center py-12">
            <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-indigo-600"></div>
          </div>
        ) : jobs.length === 0 ? (
          <Card>
            <CardContent className="text-center py-12">
              <Briefcase className="h-16 w-16 text-gray-400 mx-auto mb-4" />
              <p className="text-gray-600 dark:text-gray-400 text-lg">
                You haven't posted any jobs yet.
              </p>
            </CardContent>
          </Card>
        ) : (
          <div className="space-y-4">
            {jobs.map((job) => (
              <Card key={job.id}>
                <CardContent className="p-6">
                  <div className="flex items-start justify-between mb-4">
                    <div className="flex-1">
                      <h3 className="text-xl font-semibold text-gray-900 dark:text-gray-100 mb-2">
                        {job.title}
                      </h3>
                      <p className="text-gray-600 dark:text-gray-400 mb-2 line-clamp-2">
                        {job.description}
                      </p>
                      <div className="flex items-center gap-4 text-sm text-gray-600 dark:text-gray-400">
                        <span>{job.location}</span>
                        <span>${job.salary?.toLocaleString()}</span>
                        <span className="px-2 py-1 rounded-full bg-indigo-100 text-indigo-800 dark:bg-indigo-900 dark:text-indigo-200 text-xs">
                          {job.category}
                        </span>
                      </div>
                    </div>
                    <div className="flex gap-2">
                      <Button
                        variant="outline"
                        size="sm"
                        onClick={() => handleViewApplications(job.id)}
                      >
                        <Users className="h-4 w-4 mr-2" />
                        View Applications
                      </Button>
                      <Button
                        variant="destructive"
                        size="sm"
                        onClick={() => handleDeleteJob(job.id)}
                      >
                        <Trash2 className="h-4 w-4" />
                      </Button>
                    </div>
                  </div>

                  {/* Applications for this job */}
                  {showApplications === job.id && applications[job.id] && (
                    <motion.div
                      initial={{ opacity: 0, height: 0 }}
                      animate={{ opacity: 1, height: 'auto' }}
                      className="mt-4 pt-4 border-t border-gray-200 dark:border-gray-700"
                    >
                      <h4 className="font-semibold text-gray-900 dark:text-gray-100 mb-3">
                        Applications ({applications[job.id].length})
                      </h4>
                      {applications[job.id].length === 0 ? (
                        <p className="text-gray-600 dark:text-gray-400">No applications yet.</p>
                      ) : (
                        <div className="space-y-3">
                          {applications[job.id].map((app) => (
                            <div
                              key={app.id}
                              className="bg-gray-50 dark:bg-gray-800 rounded-lg p-4"
                            >
                              <div className="flex items-start justify-between">
                                <div>
                                  <p className="font-semibold text-gray-900 dark:text-gray-100">
                                    {app.userName}
                                  </p>
                                  <p className="text-sm text-gray-600 dark:text-gray-400">
                                    {app.userEmail}
                                  </p>
                                  <p className="text-xs text-gray-500 dark:text-gray-500 mt-1">
                                    Applied on {new Date(app.appliedDate).toLocaleDateString()}
                                  </p>
                                </div>
                                <div className="flex items-center gap-2">
                                  <span className={`px-2 py-1 rounded-full text-xs font-semibold ${
                                    app.status === 'ACCEPTED' ? 'bg-green-100 text-green-800' :
                                    app.status === 'REJECTED' ? 'bg-red-100 text-red-800' :
                                    'bg-yellow-100 text-yellow-800'
                                  }`}>
                                    {app.status}
                                  </span>
                                  {app.status === 'PENDING' && (
                                    <div className="flex gap-1">
                                      <Button
                                        variant="outline"
                                        size="sm"
                                        onClick={() => handleUpdateStatus(app.id, 'ACCEPTED')}
                                      >
                                        Accept
                                      </Button>
                                      <Button
                                        variant="destructive"
                                        size="sm"
                                        onClick={() => handleUpdateStatus(app.id, 'REJECTED')}
                                      >
                                        Reject
                                      </Button>
                                    </div>
                                  )}
                                </div>
                              </div>
                            </div>
                          ))}
                        </div>
                      )}
                    </motion.div>
                  )}
                </CardContent>
              </Card>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

