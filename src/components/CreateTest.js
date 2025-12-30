import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { adminService } from '../services/api';

function CreateTest() {
  const [testData, setTestData] = useState({
    title: '',
    description: '',
    timePerQuestion: 30
  });
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');
    
    try {
      const response = await adminService.createTest(testData);
      setSuccess('Test created successfully!');
      setTimeout(() => {
        navigate(`/admin/add-questions/${response.data.id}`);
      }, 1500);
    } catch (err) {
      setError('Failed to create test');
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-box" style={{ maxWidth: '600px' }}>
        <h2>Create New Test</h2>
        {error && <div className="error">{error}</div>}
        {success && <div className="success">{success}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Test Title</label>
            <input
              type="text"
              value={testData.title}
              onChange={(e) => setTestData({ ...testData, title: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Description</label>
            <textarea
              rows="4"
              value={testData.description}
              onChange={(e) => setTestData({ ...testData, description: e.target.value })}
            />
          </div>
          <div className="form-group">
            <label>Time Per Question (seconds)</label>
            <input
              type="number"
              min="5"
              value={testData.timePerQuestion}
              onChange={(e) => setTestData({ ...testData, timePerQuestion: parseInt(e.target.value) })}
              required
            />
          </div>
          <button type="submit" className="btn btn-primary">Create Test</button>
          <button type="button" className="btn btn-secondary" onClick={() => navigate('/admin/dashboard')}>
            Back to Dashboard
          </button>
        </form>
      </div>
    </div>
  );
}

export default CreateTest;
