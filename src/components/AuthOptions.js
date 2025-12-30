import { useNavigate } from 'react-router-dom';
import './AuthOptions.css';

function AuthOptions() {
  const navigate = useNavigate();

  return (
    <div className="auth-options-container">
      <div className="auth-options-content">
        <h1 className="auth-title">Get Started</h1>
        <p className="auth-subtitle">Choose an option to continue</p>

        <div className="auth-buttons">
          <button 
            className="auth-option-btn login-btn"
            onClick={() => navigate('/login')}
          >
            <span className="auth-icon">🔐</span>
            <div className="auth-text">
              <h3>Login</h3>
              <p>Already have an account</p>
            </div>
          </button>

          <button 
            className="auth-option-btn signup-btn"
            onClick={() => navigate('/signup')}
          >
            <span className="auth-icon">✨</span>
            <div className="auth-text">
              <h3>Sign Up</h3>
              <p>Create a new account</p>
            </div>
          </button>
        </div>

        <button 
          className="back-link"
          onClick={() => navigate('/')}
        >
          ← Back to Home
        </button>
      </div>
    </div>
  );
}

export default AuthOptions;
