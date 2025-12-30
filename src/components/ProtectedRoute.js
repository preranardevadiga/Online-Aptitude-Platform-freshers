import React from 'react';
import { Navigate } from 'react-router-dom';

const ProtectedRoute = ({ children, requiredRole }) => {
  const token = localStorage.getItem('token');
  const user = JSON.parse(localStorage.getItem('user') || '{}');
  
  if (!token) {
    return <Navigate to="/login" replace />;
  }
  
  if (requiredRole && user.roles && !user.roles.includes(requiredRole)) {
    return <Navigate to="/login" replace />;
  }
  
  return children;
};

export default ProtectedRoute;
