import { useEffect, useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import { userService } from '../services/api';
import './UserDashboard.css';

function UserDashboard() {
  const [stats, setStats] = useState(null);
  const [recentAttempts, setRecentAttempts] = useState([]);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();
  const location = useLocation();

  useEffect(() => {
    loadDashboardData();
  }, [location]);

  const loadDashboardData = async () => {
    try {
      const [statsResponse, attemptsResponse] = await Promise.all([
        userService.getUserStats(),
        userService.getRecentAttempts()
      ]);
      setStats(statsResponse.data);
      setRecentAttempts(attemptsResponse.data);
    } catch (err) {
      console.error('Error loading dashboard data:', err);
    } finally {
      setLoading(false);
    }
  };

  const getGreeting = () => {
    const hour = new Date().getHours();
    if (hour < 12) return 'Good Morning';
    if (hour < 18) return 'Good Afternoon';
    return 'Good Evening';
  };

  if (loading) {
    return (
      <div className="modern-dashboard">
        <div className="loading-container">
          <div className="loading-spinner"></div>
          <p>Loading your dashboard...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="modern-dashboard">
      {/* Hero Header */}
      <div className="dashboard-hero">
        <div className="hero-content">
          <div className="greeting-section">
            <h1 className="greeting-title">{getGreeting()}, {localStorage.getItem('username') || 'User'}! 👋</h1>
            <p className="greeting-subtitle">Ready to continue your learning journey?</p>
          </div>
          <div className="hero-actions">
            <button className="hero-btn primary" onClick={() => navigate('/topics')}>
              <svg className="btn-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M13 10V3L4 14h7v7l9-11h-7z" />
              </svg>
              Start Test
            </button>
            <button className="hero-btn secondary" onClick={() => navigate('/topics')}>
              <svg className="btn-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
              </svg>
              Browse Topics
            </button>
          </div>
        </div>
      </div>

      {/* Stats Grid */}
      <div className="stats-container">
        <div className="stat-card purple">
          <div className="stat-icon-wrapper">
            <svg className="stat-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
            </svg>
          </div>
          <div className="stat-details">
            <p className="stat-label">Tests Taken</p>
            <h3 className="stat-value">{stats?.totalTestsTaken || 0}</h3>
            <p className="stat-change">Keep it up! 🎯</p>
          </div>
        </div>

        <div className="stat-card blue">
          <div className="stat-icon-wrapper">
            <svg className="stat-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
            </svg>
          </div>
          <div className="stat-details">
            <p className="stat-label">Average Score</p>
            <h3 className="stat-value">{stats?.averageScore || 0}%</h3>
            <p className="stat-change">
              {stats?.averageScore >= 70 ? '🔥 Excellent!' : stats?.averageScore >= 50 ? '📈 Good progress' : '💪 Keep practicing'}
            </p>
          </div>
        </div>

        <div className="stat-card green">
          <div className="stat-icon-wrapper">
            <svg className="stat-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div className="stat-details">
            <p className="stat-label">Correct Answers</p>
            <h3 className="stat-value">{stats?.correctAnswers || 0}</h3>
            <p className="stat-change">Great accuracy! ✨</p>
          </div>
        </div>

        <div className="stat-card orange">
          <div className="stat-icon-wrapper">
            <svg className="stat-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div className="stat-details">
            <p className="stat-label">Time Invested</p>
            <h3 className="stat-value">{stats?.hoursPracticed || 0}h</h3>
            <p className="stat-change">Time well spent! ⏰</p>
          </div>
        </div>
      </div>

      {/* Recent Activity */}
      <div className="activity-section">
        <div className="section-header">
          <div>
            <h2 className="section-title">Recent Activity</h2>
            <p className="section-subtitle">Your latest test attempts and performance</p>
          </div>
        </div>

        {recentAttempts.length === 0 ? (
          <div className="empty-state-card">
            <svg className="empty-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
            </svg>
            <h3>No tests taken yet</h3>
            <p>Start your first test to see your progress here</p>
            <button className="empty-action-btn" onClick={() => navigate('/topics')}>
              Browse Topics
            </button>
          </div>
        ) : (
          <div className="attempts-grid">
            {recentAttempts.map((attempt) => (
              <div key={attempt.id} className="attempt-card">
                <div className="attempt-header">
                  <div className="attempt-topic">
                    <h4>{attempt.testTitle}</h4>
                    <span className="topic-badge">{attempt.categoryName}</span>
                  </div>
                  <div className={`score-circle ${attempt.percentage >= 70 ? 'excellent' : attempt.percentage >= 50 ? 'good' : 'needs-work'}`}>
                    <span className="score-number">{attempt.percentage}</span>
                    <span className="score-percent">%</span>
                  </div>
                </div>
                
                <div className="attempt-stats">
                  <div className="attempt-stat">
                    <svg className="stat-mini-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                    </svg>
                    <span>{attempt.correctAnswers}/{attempt.totalQuestions} Correct</span>
                  </div>
                  <div className="attempt-stat">
                    <svg className="stat-mini-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                    </svg>
                    <span>{new Date(attempt.completedAt).toLocaleDateString('en-US', { month: 'short', day: 'numeric' })}</span>
                  </div>
                </div>

                <button 
                  className="view-details-btn"
                  onClick={() => navigate(`/user/result/${attempt.resultId}`)}
                >
                  View Details
                  <svg className="btn-arrow" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" />
                  </svg>
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}

export default UserDashboard;
