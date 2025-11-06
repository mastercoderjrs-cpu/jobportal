import React from 'react';
import { motion } from 'framer-motion';
import { MapPin, DollarSign, Calendar, Building2 } from 'lucide-react';
import { Card } from './ui/Card';
import { Button } from './ui/Button';
import { Job } from '../types';
import { useNavigate } from 'react-router-dom';

interface JobCardProps {
  job: Job;
  showApplyButton?: boolean;
  onApply?: (jobId: number) => void;
}

export const JobCard: React.FC<JobCardProps> = ({ job, showApplyButton = true, onApply }) => {
  const navigate = useNavigate();

  return (
    <motion.div
      whileHover={{ y: -5, scale: 1.02 }}
      transition={{ duration: 0.2 }}
      className="h-full"
    >
      <Card className="h-full flex flex-col hover:shadow-xl cursor-pointer">
        <div className="p-6 flex-1 flex flex-col">
          <div className="flex items-start justify-between mb-4">
            <div className="flex-1">
              <h3 className="text-xl font-bold text-gray-900 dark:text-gray-100 mb-2 hover:text-indigo-600 dark:hover:text-indigo-400 transition-colors">
                {job.title}
              </h3>
              <div className="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
                <Building2 className="h-4 w-4" />
                <span>{job.employerName}</span>
              </div>
            </div>
            <span className="px-3 py-1 text-xs font-semibold rounded-full bg-indigo-100 text-indigo-800 dark:bg-indigo-900 dark:text-indigo-200">
              {job.category}
            </span>
          </div>

          <p className="text-gray-600 dark:text-gray-400 mb-4 line-clamp-3 flex-1">
            {job.description}
          </p>

          <div className="flex flex-wrap gap-4 mb-4 text-sm text-gray-600 dark:text-gray-400">
            <div className="flex items-center gap-1">
              <MapPin className="h-4 w-4" />
              <span>{job.location}</span>
            </div>
            <div className="flex items-center gap-1">
              <DollarSign className="h-4 w-4" />
              <span>${job.salary?.toLocaleString() || 'Not specified'}</span>
            </div>
            <div className="flex items-center gap-1">
              <Calendar className="h-4 w-4" />
              <span>{new Date(job.createdAt).toLocaleDateString()}</span>
            </div>
          </div>

          <div className="flex gap-2 mt-auto">
            <Button
              variant="outline"
              className="flex-1"
              onClick={() => navigate(`/jobs/${job.id}`)}
            >
              View Details
            </Button>
            {showApplyButton && (
              <Button
                variant="primary"
                className="flex-1"
                onClick={() => onApply ? onApply(job.id) : navigate(`/jobs/${job.id}`)}
              >
                Apply Now
              </Button>
            )}
          </div>
        </div>
      </Card>
    </motion.div>
  );
};

