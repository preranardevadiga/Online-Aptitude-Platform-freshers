import { useEffect, useRef, useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import './Navbar.css';

function Navbar() {
  const [isMenuOpen, setIsMenuOpen] = useState(false);
  const [isProfileOpen, setIsProfileOpen] = useState(false);
  const location = useLocation();
  const navigate = useNavigate();
  const profileRef = useRef(null);

  // Get user data from localStorage
  const username = localStorage.getItem('username') || localStorage.getItem('fullName') || 'User';
  const email = localStorage.getItem('email') || 'user@example.com';
  const fullName = localStorage.getItem('fullName') || username;
  const role = localStorage.getItem('role') || '';
  const isAdmin = role.includes('ADMIN');

  // Close profile dropdown when clicking outside
  useEffect(() => {
    const handleClickOutside = (event) => {
      if (profileRef.current && !profileRef.current.contains(event.target)) {
        setIsProfileOpen(false);
      }
    };

    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  const handleLogout = () => {
    localStorage.clear();
    navigate('/login');
    setIsMenuOpen(false);
    setIsProfileOpen(false);
  };

  const isActive = (path) => {
    return location.pathname === path || location.pathname.startsWith(path);
  };

  const closeMenu = () => {
    setIsMenuOpen(false);
  };

  const toggleProfile = () => {
    setIsProfileOpen(!isProfileOpen);
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        {/* Logo/Brand */}
        <Link to={isAdmin ? '/admin/dashboard' : '/user/dashboard'} className="navbar-brand" onClick={closeMenu}>
          <img src="/logo.png" alt="Aptivise Logo" className="brand-logo" onError={(e) => {
            e.target.style.display = 'none';
          }} />
          <span className="brand-text">Aptivise</span>
        </Link>

        {/* Hamburger Menu Button */}
        <button 
          className={`hamburger ${isMenuOpen ? 'active' : ''}`}
          onClick={() => setIsMenuOpen(!isMenuOpen)}
          aria-label="Toggle menu"
        >
          <span></span>
          <span></span>
          <span></span>
        </button>

        {/* Navigation Links */}
        <div className={`navbar-menu ${isMenuOpen ? 'active' : ''}`}>
          <div className="navbar-links">
            <Link 
              to={isAdmin ? '/admin/dashboard' : '/user/dashboard'}
              className={`nav-link ${isActive(isAdmin ? '/admin/dashboard' : '/user/dashboard') ? 'active' : ''}`}
              onClick={closeMenu}
            >
              <svg className="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6" />
              </svg>
              Home
            </Link>

            {!isAdmin && (
              <Link 
                to="/topics"
                className={`nav-link ${isActive('/topics') ? 'active' : ''}`}
                onClick={closeMenu}
              >
                <svg className="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
                </svg>
                Topics
              </Link>
            )}

            {isAdmin && (
              <>
                <Link 
                  to="/admin/create-test"
                  className={`nav-link ${isActive('/admin/create-test') ? 'active' : ''}`}
                  onClick={closeMenu}
                >
                  <svg className="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 4v16m8-8H4" />
                  </svg>
                  Create Test
                </Link>
                <Link 
                  to="/admin/results"
                  className={`nav-link ${isActive('/admin/results') ? 'active' : ''}`}
                  onClick={closeMenu}
                >
                  <svg className="nav-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
                  </svg>
                  All Results
                </Link>
              </>
            )}
          </div>

          {/* User Profile Section */}
          <div className="navbar-user" ref={profileRef}>
            <div className="profile-trigger" onClick={toggleProfile}>
              <div className="user-avatar">
                {fullName.charAt(0).toUpperCase()}
              </div>
              <svg className={`dropdown-arrow ${isProfileOpen ? 'open' : ''}`} fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 9l-7 7-7-7" />
              </svg>
            </div>

            {/* Profile Dropdown */}
            {isProfileOpen && (
              <div className="profile-dropdown">
                <div className="profile-header">
                  <div className="profile-avatar-large">
                    {fullName.charAt(0).toUpperCase()}
                  </div>
                  <div className="profile-info">
                    <h4 className="profile-name">{fullName}</h4>
                    <p className="profile-email">{email}</p>
                    <span className="profile-role-badge">
                      {isAdmin ? '👑 Admin' : '🎓 Student'}
                    </span>
                  </div>
                </div>
                
                <div className="profile-divider"></div>
                
                <div className="profile-details">
                  <div className="profile-detail-item">
                    <svg className="detail-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                    </svg>
                    <div>
                      <span className="detail-label">Username</span>
                      <span className="detail-value">{username}</span>
                    </div>
                  </div>
                  
                  <div className="profile-detail-item">
                    <svg className="detail-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                    </svg>
                    <div>
                      <span className="detail-label">Email</span>
                      <span className="detail-value">{email}</span>
                    </div>
                  </div>
                  
                  <div className="profile-detail-item">
                    <svg className="detail-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 13.255A23.931 23.931 0 0112 15c-3.183 0-6.22-.62-9-1.745M16 6V4a2 2 0 00-2-2h-4a2 2 0 00-2 2v2m4 6h.01M5 20h14a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                    </svg>
                    <div>
                      <span className="detail-label">Role</span>
                      <span className="detail-value">{isAdmin ? 'Administrator' : 'Student'}</span>
                    </div>
                  </div>
                </div>
                
                <div className="profile-divider"></div>
                
                <button className="profile-logout-btn" onClick={handleLogout}>
                  <svg className="logout-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" />
                  </svg>
                  Logout
                </button>
              </div>
            )}
          </div>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
