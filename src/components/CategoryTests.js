import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { categoryService } from '../services/api';
import './CategoryTests.css';

function CategoryTests() {
  const [category, setCategory] = useState(null);
  const [tests, setTests] = useState([]);
  const [loading, setLoading] = useState(true);
  const { categoryId } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    loadCategoryTests();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [categoryId]);

  const loadCategoryTests = async () => {
    try {
      const response = await categoryService.getCategoryTests(categoryId);
      setCategory(response.data.category);
      setTests(response.data.tests);
    } catch (err) {
      console.error('Error loading tests:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleStartTest = (testId) => {
    navigate(`/user/test/${testId}`);
  };

  if (loading) {
    return (
      <div className="category-tests-container">
        <div className="loading-spinner">Loading tests...</div>
      </div>
    );
  }

  return (
    <div className="category-tests-container">
      <div className="category-header">
        <button className="back-btn" onClick={() => navigate('/topics')}>
          ← Back to Topics
        </button>
        <h1>{category?.name || 'Tests'}</h1>
        <p>{category?.description || 'Available tests in this category'}</p>
      </div>

      {tests.length === 0 ? (
        <div className="no-tests">
          <p>No tests available in this category yet</p>
        </div>
      ) : (
        <div className="tests-list">
          {tests.map((test) => (
            <div key={test.id} className="test-item">
              <div className="test-info">
                <h3>{test.title}</h3>
                <p>{test.description}</p>
                <div className="test-meta">
                  <span className="meta-item">
                    <span className="meta-icon">⏱️</span>
                    {test.timePerQuestion}s per question
                  </span>
                </div>
              </div>
              <button 
                className="start-test-btn"
                onClick={() => handleStartTest(test.id)}
              >
                Start Test
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default CategoryTests;
