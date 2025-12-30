import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { adminService } from '../services/api';
import './Dashboard.css';

function AdminDashboard() {
  const [tests, setTests] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    loadTests();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const loadTests = async () => {
    try {
      const response = await adminService.getAllTests();
      setTests(response.data);
    } catch (err) {
      console.error('Error loading tests:', err);
    }
  };

  const handleLogout = () => {
    localStorage.clear();
    navigate('/login');
  };

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <h1>Admin Dashboard</h1>
        <div>
          <button className="btn btn-success" onClick={() => navigate('/admin/create-test')}>
            Create New Test
          </button>
          <button className="btn btn-secondary" onClick={() => navigate('/admin/results')}>
            View All Results
          </button>
          <button className="btn btn-danger" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </div>
      
      <div className="container">
        <h2>All Tests</h2>
        {tests.length === 0 ? (
          <div className="empty-state">
            <h2>No Tests Created Yet</h2>
            <p>Click "Create New Test" button above to create your first test.</p>
          </div>
        ) : (
          <div className="tests-grid">
            {tests.map((test) => (
              <div key={test.id} className="test-card">
                <h3>{test.title}</h3>
                <p>{test.description}</p>
                <div className="test-info">
                  <span>Questions: {test.totalQuestions}</span>
                  <span>Time: {test.timePerQuestion}s per question</span>
                </div>
                <button 
                  className="btn btn-primary"
                  onClick={() => navigate(`/admin/add-questions/${test.id}`)}
                >
                  Manage Questions
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}

export default AdminDashboard;
