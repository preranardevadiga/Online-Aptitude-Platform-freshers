import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { userService } from '../services/api';
import './TestResult.css';

function TestResult() {
  const { resultId } = useParams();
  const [result, setResult] = useState(null);
  const [detailedResult, setDetailedResult] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    loadResult();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [resultId]);

  const loadResult = async () => {
    try {
      setLoading(true);
      // Load detailed result with question-by-question breakdown
      const detailedResponse = await userService.getDetailedResult(resultId);
      setDetailedResult(detailedResponse.data);
      
      // Format time taken
      if (detailedResponse.data.timeTakenSeconds) {
        const minutes = Math.floor(detailedResponse.data.timeTakenSeconds / 60);
        const seconds = detailedResponse.data.timeTakenSeconds % 60;
        detailedResponse.data.timeTakenFormatted = `${minutes}m ${seconds}s`;
      }
      
      setResult(detailedResponse.data);
    } catch (err) {
      console.error('Error loading result:', err);
      // Fallback to basic result if detailed result fails
      try {
        const response = await userService.getMyResults();
        const foundResult = response.data.find(r => r.id === parseInt(resultId));
        if (foundResult) {
          if (foundResult.timeTakenSeconds) {
            const minutes = Math.floor(foundResult.timeTakenSeconds / 60);
            const seconds = foundResult.timeTakenSeconds % 60;
            foundResult.timeTakenFormatted = `${minutes}m ${seconds}s`;
          }
          setResult(foundResult);
        }
      } catch (fallbackErr) {
        console.error('Error loading fallback result:', fallbackErr);
      }
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="result-container">
        <div className="loading-container">
          <div className="loading-spinner"></div>
          <p>Loading your results...</p>
        </div>
      </div>
    );
  }

  if (!result) {
    return (
      <div className="result-container">
        <div className="error-message">Result not found</div>
      </div>
    );
  }

  const isPassed = result.percentage >= 50;

  return (
    <div className="result-container">
      <div className="result-box">
        <div className={`result-header ${isPassed ? 'passed' : 'failed'}`}>
          <h1>{isPassed ? '🎉 Congratulations!' : '😔 Better Luck Next Time'}</h1>
          <p>{isPassed ? 'You passed the test!' : 'You did not pass this time.'}</p>
        </div>
        
        <div className="result-details">
          <h2>{result.testName}</h2>
          
          <div className="score-circle">
            <div className="percentage">{result.percentage.toFixed(2)}%</div>
          </div>
          
          <div className="result-stats">
            <div className="stat">
              <span className="stat-label">Total Questions</span>
              <span className="stat-value">{result.totalQuestions}</span>
            </div>
            <div className="stat">
              <span className="stat-label">Correct Answers</span>
              <span className="stat-value correct">{result.correctAnswers}</span>
            </div>
            <div className="stat">
              <span className="stat-label">Wrong Answers</span>
              <span className="stat-value wrong">
                {result.totalQuestions - result.correctAnswers}
              </span>
            </div>
            {result.timeTakenFormatted && (
              <div className="stat">
                <span className="stat-label">Time Taken</span>
                <span className="stat-value">{result.timeTakenFormatted}</span>
              </div>
            )}
            {result.submittedAt && (
              <div className="stat">
                <span className="stat-label">Completed On</span>
                <span className="stat-value">
                  {new Date(result.submittedAt).toLocaleString()}
                </span>
              </div>
            )}
          </div>
          
          {/* Detailed Question Results */}
          {detailedResult && detailedResult.questionResults && (
            <div className="questions-review">
              <h3 className="review-title">Question-by-Question Review</h3>
              {detailedResult.questionResults.map((questionResult, index) => (
                <div key={questionResult.questionId} className={`question-review-card ${questionResult.isCorrect ? 'correct' : 'incorrect'}`}>
                  <div className="question-review-header">
                    <span className="question-number">Question {index + 1}</span>
                    <span className={`result-badge ${questionResult.isCorrect ? 'badge-correct' : 'badge-incorrect'}`}>
                      {questionResult.isCorrect ? '✓ Correct' : '✗ Incorrect'}
                    </span>
                  </div>
                  
                  <div className="question-text">{questionResult.questionText}</div>
                  
                  <div className="options-review">
                    {['A', 'B', 'C', 'D'].map((option) => {
                      const optionValue = questionResult[`option${option}`];
                      const isUserAnswer = questionResult.userAnswer === option;
                      const isCorrectAnswer = questionResult.correctAnswer === option;
                      
                      return (
                        <div 
                          key={option}
                          className={`option-review ${isUserAnswer ? 'user-answer' : ''} ${isCorrectAnswer ? 'correct-answer' : ''}`}
                        >
                          <span className="option-label">{option}</span>
                          <span className="option-text">{optionValue}</span>
                          {isUserAnswer && !isCorrectAnswer && <span className="badge-your-answer">Your Answer</span>}
                          {isCorrectAnswer && <span className="badge-correct-answer">Correct Answer</span>}
                        </div>
                      );
                    })}
                  </div>
                  
                  {/* Explanation Section */}
                  {questionResult.explanation && (
                    <div className="explanation-section">
                      <h4 className="explanation-title">
                        <svg className="icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                        </svg>
                        Explanation
                      </h4>
                      <p className="explanation-text">{questionResult.explanation}</p>
                    </div>
                  )}
                  
                  {/* Step-by-Step Solution */}
                  {questionResult.steps && questionResult.steps.length > 0 && (
                    <div className="steps-section">
                      <h4 className="steps-title">
                        <svg className="icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2" />
                        </svg>
                        Step-by-Step Solution
                      </h4>
                      <ol className="steps-list">
                        {questionResult.steps.map((step, stepIndex) => (
                          <li key={stepIndex} className="step-item">{step}</li>
                        ))}
                      </ol>
                    </div>
                  )}
                </div>
              ))}
            </div>
          )}
          
          <div className="result-actions">
            <button 
              className="btn btn-primary"
              onClick={() => navigate('/user/dashboard')}
            >
              Back to Dashboard
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}

export default TestResult;
