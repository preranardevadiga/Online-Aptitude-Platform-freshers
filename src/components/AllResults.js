import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { adminService } from '../services/api';
import './Dashboard.css';

function AllResults() {
  const [results, setResults] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    loadResults();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const loadResults = async () => {
    try {
      const response = await adminService.getAllResults();
      setResults(response.data);
    } catch (err) {
      console.error('Error loading results:', err);
    }
  };

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <h1>All User Results</h1>
        <button className="btn btn-secondary" onClick={() => navigate('/admin/dashboard')}>
          Back to Dashboard
        </button>
      </div>
      
      <div className="container">
        <div className="results-table">
          <table>
            <thead>
              <tr>
                <th>Test Name</th>
                <th>User Name</th>
                <th>Total Questions</th>
                <th>Correct Answers</th>
                <th>Percentage</th>
                <th>Submitted At</th>
              </tr>
            </thead>
            <tbody>
              {results.map((result) => (
                <tr key={result.id}>
                  <td>{result.testName}</td>
                  <td>{result.userName}</td>
                  <td>{result.totalQuestions}</td>
                  <td>{result.correctAnswers}</td>
                  <td>{result.percentage.toFixed(2)}%</td>
                  <td>{new Date(result.submittedAt).toLocaleString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default AllResults;
