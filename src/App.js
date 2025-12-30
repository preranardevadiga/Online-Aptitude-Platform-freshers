import { Route, BrowserRouter as Router, Routes } from 'react-router-dom';
import './App.css';
import AddQuestions from './components/AddQuestions';
import AdminDashboard from './components/AdminDashboard';
import AllResults from './components/AllResults';
import AuthOptions from './components/AuthOptions';
import CategoryTests from './components/CategoryTests';
import CreateTest from './components/CreateTest';
import Home from './components/Home';
import Layout from './components/Layout';
import Login from './components/Login';
import ProtectedRoute from './components/ProtectedRoute';
import Signup from './components/Signup';
import TakeTest from './components/TakeTest';
import TestResult from './components/TestResult';
import Topics from './components/Topics';
import UserDashboard from './components/UserDashboard';

function App() {
  return (
    <Router>
      <Layout>
        <div className="App">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/auth-options" element={<AuthOptions />} />
          <Route path="/login" element={<Login />} />
          <Route path="/signup" element={<Signup />} />
          <Route path="/topics" element={<Topics />} />
          <Route path="/category/:categoryId/tests" element={<CategoryTests />} />
          
          {/* Admin Routes */}
          <Route 
            path="/admin/dashboard" 
            element={
              <ProtectedRoute requiredRole="ROLE_ADMIN">
                <AdminDashboard />
              </ProtectedRoute>
            } 
          />
          <Route 
            path="/admin/create-test" 
            element={
              <ProtectedRoute requiredRole="ROLE_ADMIN">
                <CreateTest />
              </ProtectedRoute>
            } 
          />
          <Route 
            path="/admin/add-questions/:testId" 
            element={
              <ProtectedRoute requiredRole="ROLE_ADMIN">
                <AddQuestions />
              </ProtectedRoute>
            } 
          />
          <Route 
            path="/admin/results" 
            element={
              <ProtectedRoute requiredRole="ROLE_ADMIN">
                <AllResults />
              </ProtectedRoute>
            } 
          />
          
          {/* User Routes */}
          <Route 
            path="/user/dashboard" 
            element={
              <ProtectedRoute requiredRole="ROLE_USER">
                <UserDashboard />
              </ProtectedRoute>
            } 
          />
          <Route 
            path="/user/test/:testId" 
            element={
              <ProtectedRoute requiredRole="ROLE_USER">
                <TakeTest />
              </ProtectedRoute>
            } 
          />
          <Route 
            path="/user/result/:resultId" 
            element={
              <ProtectedRoute requiredRole="ROLE_USER">
                <TestResult />
              </ProtectedRoute>
            } 
          />
        </Routes>
        </div>
      </Layout>
    </Router>
  );
}

export default App;
