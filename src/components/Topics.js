import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { categoryService } from '../services/api';
import './Topics.css';

function Topics() {
  const [categories, setCategories] = useState([]);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    loadCategories();
  }, []);

  const loadCategories = async () => {
    try {
      const response = await categoryService.getAllCategories();
      setCategories(response.data);
    } catch (err) {
      console.error('Error loading categories:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleTopicClick = (categoryId) => {
    const token = localStorage.getItem('token');
    if (!token) {
      navigate('/auth-options');
      return;
    }
    navigate(`/category/${categoryId}/tests`);
  };

  const topicIcons = {
    'Quantitative Aptitude': '🔢',
    'Logical Reasoning': '🧩',
    'Verbal Ability': '📝',
    'Data Interpretation': '📊',
    'Puzzles': '🎯',
    'Number Series': '🔢'
  };

  if (loading) {
    return (
      <div className="topics-container">
        <div className="loading-spinner">Loading topics...</div>
      </div>
    );
  }

  return (
    <div className="topics-container">
      <div className="topics-header">
        <h1>Explore Topics</h1>
        <p>Choose a topic to start practicing</p>
      </div>

      {categories.length === 0 ? (
        <div className="no-topics">No topics available at the moment</div>
      ) : (
        <div className="topics-grid">
          {categories.map((category) => (
            <div 
              key={category.id} 
              className="topic-card"
              onClick={() => handleTopicClick(category.id)}
            >
              <span className="topic-icon">
                {topicIcons[category.name] || '📚'}
              </span>
              <h3>{category.name}</h3>
              <p>{category.description || 'Practice questions and tests'}</p>

            </div>
          ))}
        </div>
      )}

      <button className="back-to-home" onClick={() => navigate('/')}>
        ← Back to Home
      </button>
    </div>
  );
}

export default Topics;
