import { useNavigate } from 'react-router-dom';
import './Home.css';

function Home() {
  const navigate = useNavigate();

  return (
    <div className="home-container">
      <div className="home-content">
        <div className="hero-section">
          <h1 className="hero-title">Quantitative Aptitude Portal</h1>
          <p className="hero-subtitle">Master your skills with practice tests and challenges</p>
        </div>

        <div className="home-buttons">
          <button 
            className="home-btn get-started-btn"
            onClick={() => navigate('/auth-options')}
          >
            <span className="btn-icon">🚀</span>
            Get Started
          </button>
          
          <button 
            className="home-btn explore-btn"
            onClick={() => navigate('/topics')}
          >
            <span className="btn-icon">📚</span>
            Explore Topics
          </button>
        </div>

        <div className="features-grid">
          <div className="feature-card">
            <div className="feature-icon">⏱️</div>
            <h3>Timed Tests</h3>
            <p>Practice with real exam conditions</p>
          </div>
          <div className="feature-card">
            <div className="feature-icon">📊</div>
            <h3>Track Progress</h3>
            <p>Monitor your improvement over time</p>
          </div>
          <div className="feature-card">
            <div className="feature-icon">🎯</div>
            <h3>Topic-wise Practice</h3>
            <p>Focus on specific areas</p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Home;
