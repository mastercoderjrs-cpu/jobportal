import React, { useEffect, useState } from 'react';
import { useSearchParams, Link } from 'react-router-dom';
import { motion } from 'framer-motion';
import { CheckCircle2, XCircle, Loader2 } from 'lucide-react';
import api from '../config/axios';
import { useToast } from '../components/ui/Toast';
import { Button } from '../components/ui/Button';
import { Card, CardContent } from '../components/ui/Card';

export const VerifyEmail: React.FC = () => {
  const [searchParams] = useSearchParams();
  const [status, setStatus] = useState<'loading' | 'success' | 'error'>('loading');
  const { showToast } = useToast();

  useEffect(() => {
    const token = searchParams.get('token');
    if (token) {
      verifyEmail(token);
    } else {
      setStatus('error');
    }
  }, [searchParams]);

  const verifyEmail = async (token: string) => {
    try {
      await api.get(`/auth/verify?token=${token}`);
      setStatus('success');
      showToast('Email verified successfully!', 'success');
    } catch (error: any) {
      setStatus('error');
      showToast(error.response?.data?.message || 'Verification failed', 'error');
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-gradient-to-br from-indigo-50 via-white to-purple-50 dark:from-gray-900 dark:via-gray-800 dark:to-gray-900 py-12 px-4">
      <motion.div
        initial={{ opacity: 0, scale: 0.9 }}
        animate={{ opacity: 1, scale: 1 }}
        transition={{ duration: 0.5 }}
        className="w-full max-w-md"
      >
        <Card className="shadow-2xl text-center">
          <CardContent className="p-8">
            {status === 'loading' && (
              <>
                <Loader2 className="h-16 w-16 text-indigo-600 mx-auto mb-4 animate-spin" />
                <h2 className="text-2xl font-bold mb-2">Verifying your email...</h2>
                <p className="text-gray-600 dark:text-gray-400">Please wait while we verify your email address.</p>
              </>
            )}

            {status === 'success' && (
              <>
                <motion.div
                  initial={{ scale: 0 }}
                  animate={{ scale: 1 }}
                  transition={{ type: 'spring', stiffness: 200, damping: 15 }}
                >
                  <CheckCircle2 className="h-16 w-16 text-green-500 mx-auto mb-4" />
                </motion.div>
                <h2 className="text-2xl font-bold mb-2 text-green-600">Email Verified!</h2>
                <p className="text-gray-600 dark:text-gray-400 mb-6">
                  Your email has been successfully verified. You can now log in to your account.
                </p>
                <Link to="/login">
                  <Button variant="primary">Go to Login</Button>
                </Link>
              </>
            )}

            {status === 'error' && (
              <>
                <XCircle className="h-16 w-16 text-red-500 mx-auto mb-4" />
                <h2 className="text-2xl font-bold mb-2 text-red-600">Verification Failed</h2>
                <p className="text-gray-600 dark:text-gray-400 mb-6">
                  The verification link is invalid or has expired. Please try registering again.
                </p>
                <Link to="/register">
                  <Button variant="primary">Register Again</Button>
                </Link>
              </>
            )}
          </CardContent>
        </Card>
      </motion.div>
    </div>
  );
};

