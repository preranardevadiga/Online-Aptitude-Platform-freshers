import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { authService } from '../services/api';

function Login() {
  const [credentials, setCredentials] = useState({ username: '', password: '' });
  const [error, setError] = useState('');
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    
    try {
      const response = await authService.login(credentials);
      const { token, roles, username, email, fullName, id } = response.data;
      
      // Store all user data in localStorage
      localStorage.setItem('token', token);
      localStorage.setItem('userId', id);
      localStorage.setItem('username', username || credentials.username);
      localStorage.setItem('email', email || '');
      localStorage.setItem('fullName', fullName || username || credentials.username);
      localStorage.setItem('role', roles.includes('ROLE_ADMIN') ? 'ROLE_ADMIN' : 'ROLE_USER');
      localStorage.setItem('user', JSON.stringify(response.data));
      
      // Navigate based on role
      if (roles.includes('ROLE_ADMIN')) {
        navigate('/admin/dashboard');
      } else {
        navigate('/user/dashboard');
      }
    } catch (err) {
      // Handle error response
      if (err.response?.data) {
        const errorData = err.response.data;
        if (typeof errorData === 'object' && errorData.message) {
          setError(errorData.message);
        } else if (typeof errorData === 'string') {
          setError(errorData);
        } else {
          setError('Invalid username or password');
        }
      } else {
        setError('Invalid username or password');
      }
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-box">
        <h2>Quiz Portal Login</h2>
        {error && <div className="error">{error}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Username</label>
            <input
              type="text"
              value={credentials.username}
              onChange={(e) => setCredentials({ ...credentials, username: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Password</label>
            <input
              type="password"
              value={credentials.password}
              onChange={(e) => setCredentials({ ...credentials, password: e.target.value })}
              required
            />
          </div>
          <button type="submit" className="btn btn-primary">Login</button>
        </form>
        <div className="link" onClick={() => navigate('/signup')}>
          Don't have an account? Sign up
        </div>
      </div>
    </div>
  );
}

export default Login;
