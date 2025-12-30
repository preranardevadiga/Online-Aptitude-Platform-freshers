import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { adminService } from '../services/api';

function AddQuestions() {
  const { testId } = useParams();
  const [questions, setQuestions] = useState([]);
  const [questionData, setQuestionData] = useState({
    testId: testId,
    questionText: '',
    optionA: '',
    optionB: '',
    optionC: '',
    optionD: '',
    correctOption: 'A'
  });
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    loadQuestions();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [testId]);

  const loadQuestions = async () => {
    try {
      const response = await adminService.getQuestions(testId);
      setQuestions(response.data);
    } catch (err) {
      console.error('Error loading questions:', err);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');
    
    try {
      await adminService.addQuestion(questionData);
      setSuccess('Question added successfully!');
      setQuestionData({
        testId: testId,
        questionText: '',
        optionA: '',
        optionB: '',
        optionC: '',
        optionD: '',
        correctOption: 'A'
      });
      loadQuestions();
    } catch (err) {
      setError('Failed to add question');
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-box" style={{ maxWidth: '800px' }}>
        <h2>Add Questions</h2>
        {error && <div className="error">{error}</div>}
        {success && <div className="success">{success}</div>}
        
        <div style={{ marginBottom: '20px', background: '#f0f0f0', padding: '10px', borderRadius: '5px' }}>
          <strong>Total Questions: {questions.length}</strong>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Question Text</label>
            <textarea
              rows="3"
              value={questionData.questionText}
              onChange={(e) => setQuestionData({ ...questionData, questionText: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Option A</label>
            <input
              type="text"
              value={questionData.optionA}
              onChange={(e) => setQuestionData({ ...questionData, optionA: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Option B</label>
            <input
              type="text"
              value={questionData.optionB}
              onChange={(e) => setQuestionData({ ...questionData, optionB: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Option C</label>
            <input
              type="text"
              value={questionData.optionC}
              onChange={(e) => setQuestionData({ ...questionData, optionC: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Option D</label>
            <input
              type="text"
              value={questionData.optionD}
              onChange={(e) => setQuestionData({ ...questionData, optionD: e.target.value })}
              required
            />
          </div>
          <div className="form-group">
            <label>Correct Option</label>
            <select
              value={questionData.correctOption}
              onChange={(e) => setQuestionData({ ...questionData, correctOption: e.target.value })}
            >
              <option value="A">A</option>
              <option value="B">B</option>
              <option value="C">C</option>
              <option value="D">D</option>
            </select>
          </div>
          <button type="submit" className="btn btn-success">Add Question</button>
          <button type="button" className="btn btn-secondary" onClick={() => navigate('/admin/dashboard')}>
            Back to Dashboard
          </button>
        </form>
      </div>
    </div>
  );
}

export default AddQuestions;
